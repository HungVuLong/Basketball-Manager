import DeleteIcon from '@mui/icons-material/Delete';
import EditIcon from '@mui/icons-material/Edit';
import { IconButton, MenuItem, Paper, Table, TableBody, TableCell, TableHead, TablePagination, TableRow, TextField, Tooltip } from '@mui/material';
import { useMutation, useQuery, useQueryClient } from '@tanstack/react-query';
import { useState } from 'react';
import type { Student, StudentStatus } from '../api/types';
import { studentApi } from '../api/services';
import { DataToolbar } from '../components/DataToolbar';
import { FormDialog } from '../components/FormDialog';
import { PageHeader } from '../components/PageHeader';

const emptyStudent = { code: '', fullName: '', dateOfBirth: '', gender: '', phone: '', address: '', height: 0, weight: 0, joinDate: '', status: 'ACTIVE' as StudentStatus };

export function StudentsPage() {
  const queryClient = useQueryClient();
  const [page, setPage] = useState(0);
  const [search, setSearch] = useState('');
  const [status, setStatus] = useState<StudentStatus | ''>('');
  const [form, setForm] = useState<Omit<Student, 'id'>>(emptyStudent);
  const [editingId, setEditingId] = useState<number | null>(null);
  const [open, setOpen] = useState(false);
  const query = useQuery({ queryKey: ['students', page, search, status], queryFn: () => studentApi.list({ page, size: 10, search, status }) });
  const save = useMutation({
    mutationFn: () => editingId ? studentApi.update(editingId, form) : studentApi.create(form),
    onSuccess: () => { queryClient.invalidateQueries({ queryKey: ['students'] }); setOpen(false); }
  });
  const remove = useMutation({ mutationFn: studentApi.delete, onSuccess: () => queryClient.invalidateQueries({ queryKey: ['students'] }) });

  const edit = (student: Student) => {
    setEditingId(student.id);
    setForm({ ...student });
    setOpen(true);
  };

  return (
    <>
      <PageHeader title="Students" actionLabel="New student" onAction={() => { setEditingId(null); setForm(emptyStudent); setOpen(true); }} />
      <DataToolbar search={search} onSearch={setSearch} status={status} statuses={['ACTIVE', 'INACTIVE', 'SUSPENDED']} onStatus={(value) => setStatus(value as StudentStatus | '')} />
      <Paper>
        <Table>
          <TableHead><TableRow><TableCell>Code</TableCell><TableCell>Name</TableCell><TableCell>Phone</TableCell><TableCell>Status</TableCell><TableCell>Join Date</TableCell><TableCell align="right">Actions</TableCell></TableRow></TableHead>
          <TableBody>
            {query.data?.content.map((student) => (
              <TableRow key={student.id} hover>
                <TableCell>{student.code}</TableCell><TableCell>{student.fullName}</TableCell><TableCell>{student.phone}</TableCell><TableCell>{student.status}</TableCell><TableCell>{student.joinDate}</TableCell>
                <TableCell align="right">
                  <Tooltip title="Edit"><IconButton onClick={() => edit(student)}><EditIcon /></IconButton></Tooltip>
                  <Tooltip title="Delete"><IconButton color="error" onClick={() => remove.mutate(student.id)}><DeleteIcon /></IconButton></Tooltip>
                </TableCell>
              </TableRow>
            ))}
          </TableBody>
        </Table>
        <TablePagination component="div" count={query.data?.totalElements ?? 0} page={page} rowsPerPage={10} rowsPerPageOptions={[10]} onPageChange={(_, next) => setPage(next)} />
      </Paper>
      <FormDialog open={open} title={editingId ? 'Edit student' : 'New student'} onClose={() => setOpen(false)} onSubmit={() => save.mutate()}>
        <TextField label="Code" value={form.code} onChange={(e) => setForm({ ...form, code: e.target.value })} required />
        <TextField label="Full name" value={form.fullName} onChange={(e) => setForm({ ...form, fullName: e.target.value })} required />
        <TextField label="Date of birth" type="date" value={form.dateOfBirth} onChange={(e) => setForm({ ...form, dateOfBirth: e.target.value })} InputLabelProps={{ shrink: true }} required />
        <TextField label="Gender" value={form.gender} onChange={(e) => setForm({ ...form, gender: e.target.value })} required />
        <TextField label="Phone" value={form.phone} onChange={(e) => setForm({ ...form, phone: e.target.value })} />
        <TextField label="Address" value={form.address} onChange={(e) => setForm({ ...form, address: e.target.value })} multiline minRows={2} />
        <TextField label="Height" type="number" value={form.height} onChange={(e) => setForm({ ...form, height: Number(e.target.value) })} />
        <TextField label="Weight" type="number" value={form.weight} onChange={(e) => setForm({ ...form, weight: Number(e.target.value) })} />
        <TextField label="Join date" type="date" value={form.joinDate} onChange={(e) => setForm({ ...form, joinDate: e.target.value })} InputLabelProps={{ shrink: true }} required />
        <TextField select label="Status" value={form.status} onChange={(e) => setForm({ ...form, status: e.target.value as StudentStatus })}>
          {['ACTIVE', 'INACTIVE', 'SUSPENDED'].map((item) => <MenuItem value={item} key={item}>{item}</MenuItem>)}
        </TextField>
      </FormDialog>
    </>
  );
}
