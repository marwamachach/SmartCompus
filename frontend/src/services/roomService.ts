import apiClient from '../api/axiosClient'
import { Room } from '../types'

export const roomService = {
  getAll: (params?: { minCapacity?: number }): Promise<Room[]> =>
    apiClient.get('/rooms', { params }).then((r) => r.data),

  getById: (id: number): Promise<Room> =>
    apiClient.get(`/rooms/${id}`).then((r) => r.data),

  create: (data: {
    userId: number
    name: string
    capacity: number
    available: boolean
  }): Promise<Room> => apiClient.post('/rooms', data).then((r) => r.data),

  update: (
    id: number,
    data: { userId: number; name?: string; capacity?: number; available?: boolean }
  ): Promise<Room> => apiClient.patch(`/rooms/${id}`, data).then((r) => r.data),

  delete: (id: number, userId: number): Promise<void> =>
    apiClient.delete(`/rooms/${id}`, { params: { userId } }).then(() => undefined),
}
