import { IUser } from 'app/entities/user/user.model';
import { IOrganization } from 'app/entities/organization/organization.model';

export interface IAgent {
  id: number;
  firstName?: string | null;
  lastName?: string | null;
  email?: string | null;
  password?: string | null;
  phoneNumber?: string | null;
  role?: string | null;
  user?: Pick<IUser, 'id' | 'login'> | null;
  organization?: Pick<IOrganization, 'id'> | null;
}

export type NewAgent = Omit<IAgent, 'id'> & { id: null };
