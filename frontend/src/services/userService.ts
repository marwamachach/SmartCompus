import apiClient from '../api/axiosClient'
import { User } from '../types'
import { UserRole } from '../enums'

export const userService = {
  getAll: (): Promise<User[]> =>
    apiClient.get('/users').then((r) => r.data),

  getById: (id: number): Promise<User> =>
    apiClient.get(`/users/${id}`).then((r) => r.data),

  create: (data: {
    fullName: string
    email: string
    role: UserRole
    valid: boolean
  }): Promise<User> => apiClient.post('/users', data).then((r) => r.data),
}
