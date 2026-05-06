import apiClient from '../api/axiosClient'
import { DashboardOverview } from '../types'

export const dashboardService = {
  getOverview: (): Promise<DashboardOverview> =>
    apiClient.get('/dashboard/overview').then((r) => r.data),
}
