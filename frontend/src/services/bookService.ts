import apiClient from '../api/axiosClient'
import { Book } from '../types'

export const bookService = {
  getAll: (params?: { search?: string; available?: boolean }): Promise<Book[]> =>
    apiClient.get('/books', { params }).then((r) => r.data),

  getById: (id: number): Promise<Book> =>
    apiClient.get(`/books/${id}`).then((r) => r.data),

  create: (data: { userId: number; title: string; author: string }): Promise<Book> =>
    apiClient.post('/books', data).then((r) => r.data),

  update: (
    id: number,
    data: { userId: number; title?: string; author?: string }
  ): Promise<Book> => apiClient.patch(`/books/${id}`, data).then((r) => r.data),

  delete: (id: number, userId: number): Promise<void> =>
    apiClient.delete(`/books/${id}`, { params: { userId } }).then(() => undefined),

  borrow: (
    id: number,
    userId: number
  ): Promise<{ message: string; book: Book }> =>
    apiClient.post(`/books/${id}/borrow`, { userId }).then((r) => r.data),

  return: (
    id: number,
    userId: number
  ): Promise<{ message: string; book: Book }> =>
    apiClient.post(`/books/${id}/return`, { userId }).then((r) => r.data),
}
