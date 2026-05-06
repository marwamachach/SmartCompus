import { AdminRequest } from '../types'
import { RequestType, RequestStatus } from '../enums'

export const mockAdminRequests: AdminRequest[] = [
  {
    id: 1,
    userId: 1,
    studentName: 'Marwa Machach',
    type: RequestType.ATTESTATION_SCOLARITE,
    status: RequestStatus.EN_ATTENTE,
    submissionDate: '2026-05-05',
    refusalReason: null,
  },
]
