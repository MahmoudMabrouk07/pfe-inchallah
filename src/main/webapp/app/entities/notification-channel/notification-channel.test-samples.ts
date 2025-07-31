import { INotificationChannel, NewNotificationChannel } from './notification-channel.model';

export const sampleWithRequiredData: INotificationChannel = {
  id: 645,
  notificationType: 'from overcharge consistency',
  configuration: 'over',
};

export const sampleWithPartialData: INotificationChannel = {
  id: 963,
  notificationType: 'nicely coolly failing',
  configuration: 'up afraid',
};

export const sampleWithFullData: INotificationChannel = {
  id: 13231,
  notificationType: 'scope circa',
  configuration: 'chilly',
};

export const sampleWithNewData: NewNotificationChannel = {
  notificationType: 'even during',
  configuration: 'pharmacopoeia sentimental that',
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
