import { DashboardOverview } from '../types'

export const mockDashboard: DashboardOverview = {
  users:        { total: 3, students: 1, admins: 1, librarians: 1 },
  books:        { total: 10, available: 8, borrowed: 2 },
  rooms:        { total: 5 },
  reservations: { total: 4, active: 3 },
  adminRequests:{ total: 6, pending: 2, validated: 3, refused: 1 },
}
