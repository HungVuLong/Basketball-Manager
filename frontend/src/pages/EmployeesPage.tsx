import DeleteIcon from '@mui/icons-material/Delete';
import EditIcon from '@mui/icons-material/Edit';
import { IconButton, MenuItem, Paper, Table, TableBody, TableCell, TableHead, TablePagination, TableRow, TextField, Tooltip } from '@mui/material';
import { useMutation, useQuery, useQueryClient } from '@tanstack/react-query';
import { useState } from 'react';
import { employeeApi } from '../api/services';
import type { Employee, Role } from '../api/types';
import { DataToolbar } from '../components/DataToolbar';
import { FormDialog } from '../components/FormDialog';
import { PageHeader } from '../components/PageHeader';

const emptyEmployee = { employeeCode: '', fullName: '', role: 'COACH' as Role, phone: '', email: '', hireDate: '', salary: 0 };

export function EmployeesPage() {
  const queryClient = useQueryClient();
  const [page, setPage] = useState(0);
  const [search, setSearch] = useState('');
  const [form, setForm] = useState<Omit<Employee, 'id'>>(emptyEmployee);
  const [editingId, setEditingId] = useState<number | null>(null);
  const [open, setOpen] = useState(false);
  const query = useQuery({ queryKey: ['employees', page, search], queryFn: () => employeeApi.list({ page, size: 10, search }) });
  const save = useMutation({ mutationFn: () => editingId ? employeeApi.update(editingId, form) : employeeApi.create(form), onSuccess: () => { queryClient.invalidateQueries({ queryKey: ['employees'] }); setOpen(false); } });
  const remove = useMutation({ mutationFn: employeeApi.delete, onSuccess: () => queryClient.invalidateQueries({ queryKey: ['employees'] }) });

  const edit = (employee: Employee) => { setEditingId(employee.id); setForm({ ...employee }); setOpen(true); };

  return (
    <>
      <PageHeader title="Employees" actionLabel="New employee" onAction={() => { setEditingId(null); setForm(emptyEmployee); setOpen(true); }} />
      <DataToolbar search={search} onSearch={setSearch} />
      <Paper>
        <Table>
          <TableHead><TableRow><TableCell>Code</TableCell><TableCell>Name</TableCell><TableCell>Role</TableCell><TableCell>Email</TableCell><TableCell>Salary</TableCell><TableCell align="right">Actions</TableCell></TableRow></TableHead>
          <TableBody>{query.data?.content.map((employee) => (
            <TableRow key={employee.id} hover>
              <TableCell>{employee.employeeCode}</TableCell><TableCell>{employee.fullName}</TableCell><TableCell>{employee.role}</TableCell><TableCell>{employee.email}</TableCell><TableCell>{employee.salary}</TableCell>
              <TableCell align="right"><Tooltip title="Edit"><IconButton onClick={() => edit(employee)}><EditIcon /></IconButton></Tooltip><Tooltip title="Delete"><IconButton color="error" onClick={() => remove.mutate(employee.id)}><DeleteIcon /></IconButton></Tooltip></TableCell>
            </TableRow>
          ))}</TableBody>
        </Table>
        <TablePagination component="div" count={query.data?.totalElements ?? 0} page={page} rowsPerPage={10} rowsPerPageOptions={[10]} onPageChange={(_, next) => setPage(next)} />
      </Paper>
      <FormDialog open={open} title={editingId ? 'Edit employee' : 'New employee'} onClose={() => setOpen(false)} onSubmit={() => save.mutate()}>
        <TextField label="Code" value={form.employeeCode} onChange={(e) => setForm({ ...form, employeeCode: e.target.value })} required />
        <TextField label="Full name" value={form.fullName} onChange={(e) => setForm({ ...form, fullName: e.target.value })} required />
        <TextField select label="Role" value={form.role} onChange={(e) => setForm({ ...form, role: e.target.value as Role })}>{['ADMIN', 'COACH', 'STAFF', 'ACCOUNTANT'].map((item) => <MenuItem value={item} key={item}>{item}</MenuItem>)}</TextField>
        <TextField label="Phone" value={form.phone} onChange={(e) => setForm({ ...form, phone: e.target.value })} />
        <TextField label="Email" type="email" value={form.email} onChange={(e) => setForm({ ...form, email: e.target.value })} required />
        <TextField label="Hire date" type="date" value={form.hireDate} onChange={(e) => setForm({ ...form, hireDate: e.target.value })} InputLabelProps={{ shrink: true }} required />
        <TextField label="Salary" type="number" value={form.salary} onChange={(e) => setForm({ ...form, salary: Number(e.target.value) })} required />
      </FormDialog>
    </>
  );
}
