import { Book } from '../types'

export const mockBooks: Book[] = [
  { id: 1, title: 'Java Basics', author: 'John Smith', available: true,  borrowedByUserId: null, expectedReturnDate: null },
  { id: 2, title: 'Spring Boot Introduction', author: 'Jane Doe', available: false, borrowedByUserId: 1, expectedReturnDate: '2026-05-20' },
]
