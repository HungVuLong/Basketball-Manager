import PaidIcon from '@mui/icons-material/Paid';
import { Button, MenuItem, Paper, Stack, Table, TableBody, TableCell, TableHead, TablePagination, TableRow, TextField, Typography } from '@mui/material';
import { useMutation, useQuery, useQueryClient } from '@tanstack/react-query';
import { useState } from 'react';
import { paymentApi, studentApi } from '../api/services';
import type { PaymentStatus } from '../api/types';
import { PageHeader } from '../components/PageHeader';

export function PaymentsPage() {
  const queryClient = useQueryClient();
  const [page, setPage] = useState(0);
  const [studentId, setStudentId] = useState('');
  const [amount, setAmount] = useState(0);
  const [paymentDate, setPaymentDate] = useState(new Date().toISOString().slice(0, 10));
  const [status, setStatus] = useState<PaymentStatus>('PAID');
  const payments = useQuery({ queryKey: ['payments', page], queryFn: () => paymentApi.list({ page, size: 10 }) });
  const students = useQuery({ queryKey: ['payment-students'], queryFn: () => studentApi.list({ page: 0, size: 100 }) });
  const outstanding = useQuery({ queryKey: ['payments-outstanding'], queryFn: paymentApi.outstanding });
  const create = useMutation({
    mutationFn: () => paymentApi.create({ studentId: Number(studentId), amount, paymentDate, status }),
    onSuccess: () => {
      queryClient.invalidateQueries({ queryKey: ['payments'] });
      queryClient.invalidateQueries({ queryKey: ['payments-outstanding'] });
    }
  });

  return (
    <>
      <PageHeader title="Payments" />
      <Paper sx={{ p: 2, mb: 2 }}>
        <Stack direction={{ xs: 'column', lg: 'row' }} spacing={2} alignItems={{ lg: 'center' }}>
          <TextField select label="Student" value={studentId} onChange={(e) => setStudentId(e.target.value)} sx={{ minWidth: 240 }} required>
            {students.data?.content.map((item) => <MenuItem value={item.id} key={item.id}>{item.fullName}</MenuItem>)}
          </TextField>
          <TextField label="Amount" type="number" value={amount} onChange={(e) => setAmount(Number(e.target.value))} />
          <TextField label="Date" type="date" value={paymentDate} onChange={(e) => setPaymentDate(e.target.value)} InputLabelProps={{ shrink: true }} />
          <TextField select label="Status" value={status} onChange={(e) => setStatus(e.target.value as PaymentStatus)} sx={{ minWidth: 150 }}>
            {['PAID', 'PENDING', 'OVERDUE'].map((item) => <MenuItem value={item} key={item}>{item}</MenuItem>)}
          </TextField>
          <Button startIcon={<PaidIcon />} disabled={!studentId || amount <= 0 || create.isPending} onClick={() => create.mutate()}>Record</Button>
          <Typography color="text.secondary">Pending {outstanding.data?.totalPending ?? 0} | Overdue {outstanding.data?.totalOverdue ?? 0}</Typography>
        </Stack>
      </Paper>
      <Paper>
        <Table>
          <TableHead><TableRow><TableCell>Date</TableCell><TableCell>Student</TableCell><TableCell>Amount</TableCell><TableCell>Status</TableCell></TableRow></TableHead>
          <TableBody>{payments.data?.content.map((item) => (
            <TableRow key={item.id} hover><TableCell>{item.paymentDate}</TableCell><TableCell>{item.studentName}</TableCell><TableCell>{item.amount}</TableCell><TableCell>{item.status}</TableCell></TableRow>
          ))}</TableBody>
        </Table>
        <TablePagination component="div" count={payments.data?.totalElements ?? 0} page={page} rowsPerPage={10} rowsPerPageOptions={[10]} onPageChange={(_, next) => setPage(next)} />
      </Paper>
    </>
  );
}
