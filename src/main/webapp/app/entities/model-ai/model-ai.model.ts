export interface IModelAI {
  id: number;
  fraudScore?: number | null;
  classification?: string | null;
}

export type NewModelAI = Omit<IModelAI, 'id'> & { id: null };
