import CheckCircleIcon from '@mui/icons-material/CheckCircle';
import { Button, MenuItem, Paper, Stack, Table, TableBody, TableCell, TableHead, TableRow, TextField } from '@mui/material';
import { useMutation, useQuery, useQueryClient } from '@tanstack/react-query';
import { useState } from 'react';
import { attendanceApi, classApi, studentApi } from '../api/services';
import type { AttendanceStatus } from '../api/types';
import { PageHeader } from '../components/PageHeader';

export function AttendancePage() {
  const queryClient = useQueryClient();
  const [classId, setClassId] = useState('');
  const [studentId, setStudentId] = useState('');
  const [attendanceDate, setAttendanceDate] = useState(new Date().toISOString().slice(0, 10));
  const [status, setStatus] = useState<AttendanceStatus>('PRESENT');
  const classes = useQuery({ queryKey: ['attendance-classes'], queryFn: () => classApi.list({ page: 0, size: 100 }) });
  const students = useQuery({ queryKey: ['attendance-students'], queryFn: () => studentApi.list({ page: 0, size: 100 }) });
  const history = useQuery({ queryKey: ['attendance-history', classId], queryFn: () => attendanceApi.classHistory(Number(classId)), enabled: Boolean(classId) });
  const mark = useMutation({
    mutationFn: () => attendanceApi.mark({ classId: Number(classId), studentId: Number(studentId), attendanceDate, status }),
    onSuccess: () => queryClient.invalidateQueries({ queryKey: ['attendance-history', classId] })
  });

  return (
    <>
      <PageHeader title="Attendance" />
      <Paper sx={{ p: 2, mb: 2 }}>
        <Stack direction={{ xs: 'column', lg: 'row' }} spacing={2}>
          <TextField select label="Class" value={classId} onChange={(e) => setClassId(e.target.value)} sx={{ minWidth: 220 }} required>
            {classes.data?.content.map((item) => <MenuItem value={item.id} key={item.id}>{item.className}</MenuItem>)}
          </TextField>
          <TextField select label="Student" value={studentId} onChange={(e) => setStudentId(e.target.value)} sx={{ minWidth: 220 }} required>
            {students.data?.content.map((item) => <MenuItem value={item.id} key={item.id}>{item.fullName}</MenuItem>)}
          </TextField>
          <TextField label="Date" type="date" value={attendanceDate} onChange={(e) => setAttendanceDate(e.target.value)} InputLabelProps={{ shrink: true }} />
          <TextField select label="Status" value={status} onChange={(e) => setStatus(e.target.value as AttendanceStatus)} sx={{ minWidth: 160 }}>
            {['PRESENT', 'ABSENT', 'LATE'].map((item) => <MenuItem value={item} key={item}>{item}</MenuItem>)}
          </TextField>
          <Button startIcon={<CheckCircleIcon />} disabled={!classId || !studentId || mark.isPending} onClick={() => mark.mutate()}>Mark</Button>
        </Stack>
      </Paper>
      <Paper>
        <Table>
          <TableHead><TableRow><TableCell>Date</TableCell><TableCell>Student</TableCell><TableCell>Class</TableCell><TableCell>Status</TableCell></TableRow></TableHead>
          <TableBody>{history.data?.map((item) => (
            <TableRow key={item.id} hover><TableCell>{item.attendanceDate}</TableCell><TableCell>{item.studentName}</TableCell><TableCell>{item.className}</TableCell><TableCell>{item.status}</TableCell></TableRow>
          ))}</TableBody>
        </Table>
      </Paper>
    </>
  );
}
