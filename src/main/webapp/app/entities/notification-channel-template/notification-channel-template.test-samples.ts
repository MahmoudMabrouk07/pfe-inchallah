import { INotificationChannelTemplate, NewNotificationChannelTemplate } from './notification-channel-template.model';

export const sampleWithRequiredData: INotificationChannelTemplate = {
  id: 28151,
};

export const sampleWithPartialData: INotificationChannelTemplate = {
  id: 24378,
  channelNotificationId: 343,
};

export const sampleWithFullData: INotificationChannelTemplate = {
  id: 19855,
  notificationId: 19752,
  channelNotificationId: 5187,
};

export const sampleWithNewData: NewNotificationChannelTemplate = {
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
