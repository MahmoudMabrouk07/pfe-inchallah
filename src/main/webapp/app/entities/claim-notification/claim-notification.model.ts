import dayjs from 'dayjs/esm';
import { IClaim } from 'app/entities/claim/claim.model';
import { ICustomer } from 'app/entities/customer/customer.model';
import { IAgent } from 'app/entities/agent/agent.model';
import { IAdministrator } from 'app/entities/administrator/administrator.model';

export interface IClaimNotification {
  id: number;
  message?: string | null;
  sentDate?: dayjs.Dayjs | null;
  type?: string | null;
  claim?: Pick<IClaim, 'id'> | null;
  customer?: Pick<ICustomer, 'id'> | null;
  agent?: Pick<IAgent, 'id'> | null;
  administrator?: Pick<IAdministrator, 'id'> | null;
}

export type NewClaimNotification = Omit<IClaimNotification, 'id'> & { id: null };
