import apiClient from '../api/axiosClient'
import { Reservation } from '../types'

export const reservationService = {
  getAll: (params?: {
    userId?: number
    roomId?: number
    date?: string
  }): Promise<Reservation[]> =>
    apiClient.get('/reservations', { params }).then((r) => r.data),

  create: (data: {
    userId: number
    roomId: number
    startTime: string
    endTime: string
  }): Promise<{ message: string; reservation: Reservation }> =>
    apiClient.post('/reservations', data).then((r) => r.data),

  cancel: (id: number, userId: number): Promise<void> =>
    apiClient
      .delete(`/reservations/${id}`, { params: { userId } })
      .then(() => undefined),
}
