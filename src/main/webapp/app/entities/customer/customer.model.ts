import { IUser } from 'app/entities/user/user.model';
import { IOrganization } from 'app/entities/organization/organization.model';

export interface ICustomer {
  id: number;
  firstName?: string | null;
  lastName?: string | null;
  email?: string | null;
  password?: string | null;
  phoneNumber?: string | null;
  user?: Pick<IUser, 'id' | 'login'> | null;
  organization?: Pick<IOrganization, 'id'> | null;
}

export type NewCustomer = Omit<ICustomer, 'id'> & { id: null };
