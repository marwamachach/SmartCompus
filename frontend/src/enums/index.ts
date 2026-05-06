// Must match the backend enums exactly

export enum UserRole {
  STUDENT = 'STUDENT',
  ADMIN = 'ADMIN',
  LIBRARIAN = 'LIBRARIAN',
}

export enum RequestType {
  ATTESTATION_SCOLARITE = 'ATTESTATION_SCOLARITE',
  CERTIFICAT_PRESENCE = 'CERTIFICAT_PRESENCE',
  RELEVE_NOTES = 'RELEVE_NOTES',
  AUTRE = 'AUTRE',
}

export enum RequestStatus {
  EN_ATTENTE = 'EN_ATTENTE',
  VALIDEE = 'VALIDEE',
  REFUSEE = 'REFUSEE',
}

export enum ReservationStatus {
  ACTIVE = 'ACTIVE',
  CANCELLED = 'CANCELLED',
}
