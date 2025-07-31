import dayjs from 'dayjs/esm';
import { IModelAI } from 'app/entities/model-ai/model-ai.model';

export interface IFraudDetection {
  id: number;
  model?: number | null;
  score?: number | null;
  detectionDate?: dayjs.Dayjs | null;
  riskLevel?: string | null;
  details?: string | null;
  modelAI?: Pick<IModelAI, 'id'> | null;
}

export type NewFraudDetection = Omit<IFraudDetection, 'id'> & { id: null };
