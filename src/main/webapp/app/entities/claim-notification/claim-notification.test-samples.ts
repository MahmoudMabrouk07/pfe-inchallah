import dayjs from 'dayjs/esm';

import { IClaimNotification, NewClaimNotification } from './claim-notification.model';

export const sampleWithRequiredData: IClaimNotification = {
  id: 3799,
  message: 'worldly official',
  sentDate: dayjs('2025-07-30T23:17'),
  type: 'how apropos now',
};

export const sampleWithPartialData: IClaimNotification = {
  id: 13185,
  message: 'why when via',
  sentDate: dayjs('2025-07-31T16:36'),
  type: 'yum',
};

export const sampleWithFullData: IClaimNotification = {
  id: 29582,
  message: 'sting',
  sentDate: dayjs('2025-07-30T23:44'),
  type: 'cheerful jive',
};

export const sampleWithNewData: NewClaimNotification = {
  message: 'chunder round',
  sentDate: dayjs('2025-07-31T04:12'),
  type: 'royal babyish',
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
