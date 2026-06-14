import DeleteIcon from '@mui/icons-material/Delete';
import EditIcon from '@mui/icons-material/Edit';
import { IconButton, MenuItem, Paper, Table, TableBody, TableCell, TableHead, TablePagination, TableRow, TextField, Tooltip } from '@mui/material';
import { useMutation, useQuery, useQueryClient } from '@tanstack/react-query';
import { useState } from 'react';
import { classApi, employeeApi } from '../api/services';
import type { ClassLevel, TrainingClass } from '../api/types';
import { DataToolbar } from '../components/DataToolbar';
import { FormDialog } from '../components/FormDialog';
import { PageHeader } from '../components/PageHeader';

type ClassForm = { classCode: string; className: string; coachId?: number; maxStudents: number; level: ClassLevel };
const emptyClass: ClassForm = { classCode: '', className: '', coachId: undefined, maxStudents: 12, level: 'BEGINNER' };

export function ClassesPage() {
  const queryClient = useQueryClient();
  const [page, setPage] = useState(0);
  const [search, setSearch] = useState('');
  const [form, setForm] = useState<ClassForm>(emptyClass);
  const [editingId, setEditingId] = useState<number | null>(null);
  const [open, setOpen] = useState(false);
  const query = useQuery({ queryKey: ['classes', page, search], queryFn: () => classApi.list({ page, size: 10, search }) });
  const coaches = useQuery({ queryKey: ['coach-options'], queryFn: () => employeeApi.list({ page: 0, size: 100 }) });
  const save = useMutation({ mutationFn: () => editingId ? classApi.update(editingId, form) : classApi.create(form), onSuccess: () => { queryClient.invalidateQueries({ queryKey: ['classes'] }); setOpen(false); } });
  const remove = useMutation({ mutationFn: classApi.delete, onSuccess: () => queryClient.invalidateQueries({ queryKey: ['classes'] }) });
  const coachOptions = coaches.data?.content.filter((employee) => employee.role === 'COACH') ?? [];

  const edit = (item: TrainingClass) => {
    setEditingId(item.id);
    setForm({ classCode: item.classCode, className: item.className, coachId: item.coach?.id, maxStudents: item.maxStudents, level: item.level });
    setOpen(true);
  };

  return (
    <>
      <PageHeader title="Classes" actionLabel="New class" onAction={() => { setEditingId(null); setForm(emptyClass); setOpen(true); }} />
      <DataToolbar search={search} onSearch={setSearch} />
      <Paper>
        <Table>
          <TableHead><TableRow><TableCell>Code</TableCell><TableCell>Name</TableCell><TableCell>Coach</TableCell><TableCell>Level</TableCell><TableCell>Capacity</TableCell><TableCell align="right">Actions</TableCell></TableRow></TableHead>
          <TableBody>{query.data?.content.map((item) => (
            <TableRow key={item.id} hover>
              <TableCell>{item.classCode}</TableCell><TableCell>{item.className}</TableCell><TableCell>{item.coach?.fullName ?? '-'}</TableCell><TableCell>{item.level}</TableCell><TableCell>{item.enrolledStudents}/{item.maxStudents}</TableCell>
              <TableCell align="right"><Tooltip title="Edit"><IconButton onClick={() => edit(item)}><EditIcon /></IconButton></Tooltip><Tooltip title="Delete"><IconButton color="error" onClick={() => remove.mutate(item.id)}><DeleteIcon /></IconButton></Tooltip></TableCell>
            </TableRow>
          ))}</TableBody>
        </Table>
        <TablePagination component="div" count={query.data?.totalElements ?? 0} page={page} rowsPerPage={10} rowsPerPageOptions={[10]} onPageChange={(_, next) => setPage(next)} />
      </Paper>
      <FormDialog open={open} title={editingId ? 'Edit class' : 'New class'} onClose={() => setOpen(false)} onSubmit={() => save.mutate()}>
        <TextField label="Code" value={form.classCode} onChange={(e) => setForm({ ...form, classCode: e.target.value })} required />
        <TextField label="Name" value={form.className} onChange={(e) => setForm({ ...form, className: e.target.value })} required />
        <TextField select label="Coach" value={form.coachId ?? ''} onChange={(e) => setForm({ ...form, coachId: e.target.value ? Number(e.target.value) : undefined })}>
          <MenuItem value="">Unassigned</MenuItem>
          {coachOptions.map((coach) => <MenuItem value={coach.id} key={coach.id}>{coach.fullName}</MenuItem>)}
        </TextField>
        <TextField label="Max students" type="number" value={form.maxStudents} onChange={(e) => setForm({ ...form, maxStudents: Number(e.target.value) })} required />
        <TextField select label="Level" value={form.level} onChange={(e) => setForm({ ...form, level: e.target.value as ClassLevel })}>{['BEGINNER', 'INTERMEDIATE', 'ADVANCED'].map((item) => <MenuItem value={item} key={item}>{item}</MenuItem>)}</TextField>
      </FormDialog>
    </>
  );
}
