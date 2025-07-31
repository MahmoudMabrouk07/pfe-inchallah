export interface ITemplateNotification {
  id: number;
  name?: string | null;
  type?: string | null;
}

export type NewTemplateNotification = Omit<ITemplateNotification, 'id'> & { id: null };
