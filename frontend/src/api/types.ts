export type Role = 'ADMIN' | 'COACH' | 'STAFF' | 'ACCOUNTANT';
export type StudentStatus = 'ACTIVE' | 'INACTIVE' | 'SUSPENDED';
export type ClassLevel = 'BEGINNER' | 'INTERMEDIATE' | 'ADVANCED';
export type AttendanceStatus = 'PRESENT' | 'ABSENT' | 'LATE';
export type PaymentStatus = 'PAID' | 'PENDING' | 'OVERDUE';

export type Page<T> = {
  content: T[];
  totalElements: number;
  totalPages: number;
  number: number;
  size: number;
};

export type User = { id: number; username: string; email: string; role: Role; createdAt: string };
export type Student = {
  id: number; code: string; fullName: string; dateOfBirth: string; gender: string; phone?: string;
  address?: string; height?: number; weight?: number; joinDate: string; status: StudentStatus;
};
export type Employee = {
  id: number; employeeCode: string; fullName: string; role: Role; phone?: string; email: string;
  hireDate: string; salary: number;
};
export type TrainingClass = {
  id: number; classCode: string; className: string; coach?: Employee; maxStudents: number;
  level: ClassLevel; enrolledStudents: number;
};
export type Attendance = {
  id: number; studentId: number; studentName: string; classId: number; className: string;
  attendanceDate: string; status: AttendanceStatus;
};
export type Payment = {
  id: number; studentId: number; studentName: string; amount: number; paymentDate: string; status: PaymentStatus;
};
