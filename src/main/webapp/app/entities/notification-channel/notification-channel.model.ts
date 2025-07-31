import { ITemplateNotification } from 'app/entities/template-notification/template-notification.model';

export interface INotificationChannel {
  id: number;
  notificationType?: string | null;
  configuration?: string | null;
  templateNotification?: Pick<ITemplateNotification, 'id'> | null;
}

export type NewNotificationChannel = Omit<INotificationChannel, 'id'> & { id: null };
