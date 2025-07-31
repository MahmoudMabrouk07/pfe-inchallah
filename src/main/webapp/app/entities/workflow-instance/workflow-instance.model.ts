import dayjs from 'dayjs/esm';
import { IClaim } from 'app/entities/claim/claim.model';

export interface IWorkflowInstance {
  id: number;
  currentStep?: string | null;
  startDate?: dayjs.Dayjs | null;
  endDate?: dayjs.Dayjs | null;
  description?: string | null;
  claim?: Pick<IClaim, 'id'> | null;
}

export type NewWorkflowInstance = Omit<IWorkflowInstance, 'id'> & { id: null };
