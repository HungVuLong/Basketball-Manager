import { api } from './http';
import type { Attendance, Employee, Page, Payment, Student, StudentStatus, TrainingClass, User } from './types';

export const authApi = {
  login: async (payload: { username: string; password: string }) =>
    (await api.post<{ token: string; user: User }>('/api/auth/login', payload)).data,
  me: async () => (await api.get<User>('/api/auth/me')).data
};

export const studentApi = {
  list: async (params: { page: number; size: number; search?: string; status?: StudentStatus | '' }) =>
    (await api.get<Page<Student>>('/api/students', { params })).data,
  create: async (payload: Omit<Student, 'id'>) => (await api.post<Student>('/api/students', payload)).data,
  update: async (id: number, payload: Omit<Student, 'id'>) => (await api.put<Student>(`/api/students/${id}`, payload)).data,
  delete: async (id: number) => api.delete(`/api/students/${id}`)
};

export const employeeApi = {
  list: async (params: { page: number; size: number; search?: string }) =>
    (await api.get<Page<Employee>>('/api/employees', { params })).data,
  create: async (payload: Omit<Employee, 'id'>) => (await api.post<Employee>('/api/employees', payload)).data,
  update: async (id: number, payload: Omit<Employee, 'id'>) => (await api.put<Employee>(`/api/employees/${id}`, payload)).data,
  delete: async (id: number) => api.delete(`/api/employees/${id}`)
};

export const classApi = {
  list: async (params: { page: number; size: number; search?: string }) =>
    (await api.get<Page<TrainingClass>>('/api/classes', { params })).data,
  create: async (payload: { classCode: string; className: string; coachId?: number; maxStudents: number; level: string }) =>
    (await api.post<TrainingClass>('/api/classes', payload)).data,
  update: async (id: number, payload: { classCode: string; className: string; coachId?: number; maxStudents: number; level: string }) =>
    (await api.put<TrainingClass>(`/api/classes/${id}`, payload)).data,
  delete: async (id: number) => api.delete(`/api/classes/${id}`)
};

export const attendanceApi = {
  mark: async (payload: { studentId: number; classId: number; attendanceDate: string; status: string }) =>
    (await api.post<Attendance>('/api/attendance', payload)).data,
  classHistory: async (id: number) => (await api.get<Attendance[]>(`/api/attendance/class/${id}`)).data,
  studentHistory: async (id: number) => (await api.get<Attendance[]>(`/api/attendance/student/${id}`)).data
};

export const paymentApi = {
  list: async (params: { page: number; size: number }) => (await api.get<Page<Payment>>('/api/payments', { params })).data,
  create: async (payload: { studentId: number; amount: number; paymentDate: string; status: string }) =>
    (await api.post<Payment>('/api/payments', payload)).data,
  studentHistory: async (id: number) => (await api.get<Payment[]>(`/api/payments/student/${id}`)).data,
  outstanding: async () => (await api.get<{ totalPending: number; totalOverdue: number }>('/api/payments/outstanding')).data
};
