import dayjs from 'dayjs/esm';
import { IClaimTemplate } from 'app/entities/claim-template/claim-template.model';
import { ICustomer } from 'app/entities/customer/customer.model';
import { IAgent } from 'app/entities/agent/agent.model';
import { IAdministrator } from 'app/entities/administrator/administrator.model';
import { IModelAI } from 'app/entities/model-ai/model-ai.model';
import { ClaimPriority } from 'app/entities/enumerations/claim-priority.model';
import { ClaimStatus } from 'app/entities/enumerations/claim-status.model';

export interface IClaim {
  id: number;
  title?: string | null;
  description?: string | null;
  priority?: keyof typeof ClaimPriority | null;
  status?: keyof typeof ClaimStatus | null;
  type?: string | null;
  submissionDate?: dayjs.Dayjs | null;
  resolutionDate?: dayjs.Dayjs | null;
  fraudConfirmed?: boolean | null;
  claimTemplate?: Pick<IClaimTemplate, 'id'> | null;
  customer?: Pick<ICustomer, 'id'> | null;
  agent?: Pick<IAgent, 'id'> | null;
  administrator?: Pick<IAdministrator, 'id'> | null;
  modelAI?: Pick<IModelAI, 'id'> | null;
}

export type NewClaim = Omit<IClaim, 'id'> & { id: null };
