export interface IOrganization {
  id: number;
  name?: string | null;
  type?: string | null;
  address?: string | null;
  phoneNumber?: string | null;
}

export type NewOrganization = Omit<IOrganization, 'id'> & { id: null };
