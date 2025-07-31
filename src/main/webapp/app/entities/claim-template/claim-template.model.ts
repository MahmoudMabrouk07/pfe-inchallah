export interface IClaimTemplate {
  id: number;
  name?: string | null;
  type?: string | null;
}

export type NewClaimTemplate = Omit<IClaimTemplate, 'id'> & { id: null };
