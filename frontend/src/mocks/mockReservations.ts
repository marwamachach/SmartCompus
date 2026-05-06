import { Reservation } from '../types'
import { ReservationStatus } from '../enums'

export const mockReservations: Reservation[] = [
  {
    id: 1,
    userId: 1,
    roomId: 2,
    roomName: 'Room B',
    startTime: '2026-05-10T10:00:00',
    endTime: '2026-05-10T12:00:00',
    status: ReservationStatus.ACTIVE,
  },
]
