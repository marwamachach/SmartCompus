import { UserRole, RequestType, RequestStatus, ReservationStatus } from '../enums'

export interface User {
  id: number
  fullName: string        // not "name" — matches contract
  email: string
  role: UserRole
  valid: boolean
}

export interface Book {
  id: number
  title: string
  author: string
  available: boolean
  borrowedByUserId: number | null
  expectedReturnDate: string | null  // ISO date e.g. "2026-05-20"
}

export interface Room {
  id: number
  name: string
  capacity: number
  available: boolean
}

export interface Reservation {
  id: number
  userId: number
  roomId: number
  roomName: string
  startTime: string       // ISO datetime e.g. "2026-05-10T10:00:00"
  endTime: string
  status: ReservationStatus
}

export interface AdminRequest {
  id: number
  userId: number
  studentName: string
  type: RequestType
  status: RequestStatus
  submissionDate: string  // ISO date e.g. "2026-05-05"
  refusalReason: string | null
}

export interface DashboardOverview {
  users: { total: number; students: number; admins: number; librarians: number }
  books: { total: number; available: number; borrowed: number }
  rooms: { total: number }
  reservations: { total: number; active: number }
  adminRequests: { total: number; pending: number; validated: number; refused: number }
}
