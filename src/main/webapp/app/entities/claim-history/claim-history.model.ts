import dayjs from 'dayjs/esm';
import { ClaimStatus } from 'app/entities/enumerations/claim-status.model';

export interface IClaimHistory {
  id: number;
  modificationDate?: dayjs.Dayjs | null;
  oldStatus?: keyof typeof ClaimStatus | null;
  newStatus?: keyof typeof ClaimStatus | null;
  comment?: string | null;
}

export type NewClaimHistory = Omit<IClaimHistory, 'id'> & { id: null };
