import { User } from '../types'
import { UserRole } from '../enums'

export const mockUsers: User[] = [
  { id: 1, fullName: 'Marwa Machach', email: 'marwa@example.com', role: UserRole.STUDENT, valid: true },
  { id: 2, fullName: 'Admin User',    email: 'admin@example.com', role: UserRole.ADMIN,   valid: true },
  { id: 3, fullName: 'Lib User',      email: 'lib@example.com',   role: UserRole.LIBRARIAN, valid: true },
]
