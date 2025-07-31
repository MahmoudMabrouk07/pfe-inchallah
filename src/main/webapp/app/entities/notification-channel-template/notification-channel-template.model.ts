import { INotificationChannel } from 'app/entities/notification-channel/notification-channel.model';
import { ITemplateNotification } from 'app/entities/template-notification/template-notification.model';
import { IClaimNotification } from 'app/entities/claim-notification/claim-notification.model';

export interface INotificationChannelTemplate {
  id: number;
  notificationId?: number | null;
  channelNotificationId?: number | null;
  notificationChannel?: Pick<INotificationChannel, 'id'> | null;
  templateNotification?: Pick<ITemplateNotification, 'id'> | null;
  claimNotification?: Pick<IClaimNotification, 'id'> | null;
}

export type NewNotificationChannelTemplate = Omit<INotificationChannelTemplate, 'id'> & { id: null };
