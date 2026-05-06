import apiClient from '../api/axiosClient'
import { AdminRequest } from '../types'
import { RequestType } from '../enums'

export const adminRequestService = {
  getAll: (params?: {
    userId?: number
    status?: string
    type?: string
  }): Promise<AdminRequest[]> =>
    apiClient.get('/admin-requests', { params }).then((r) => r.data),

  getByUser: (userId: number): Promise<AdminRequest[]> =>
    apiClient.get(`/admin-requests/user/${userId}`).then((r) => r.data),

  create: (data: {
    userId: number
    type: RequestType
  }): Promise<{ message: string; request: AdminRequest }> =>
    apiClient.post('/admin-requests', data).then((r) => r.data),

  validate: (
    id: number,
    userId: number
  ): Promise<{ message: string; request: AdminRequest }> =>
    apiClient
      .patch(`/admin-requests/${id}/validate`, { userId })
      .then((r) => r.data),

  refuse: (
    id: number,
    userId: number,
    refusalReason: string
  ): Promise<{ message: string; request: AdminRequest }> =>
    apiClient
      .patch(`/admin-requests/${id}/refuse`, { userId, refusalReason })
      .then((r) => r.data),
}
