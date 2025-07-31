import dayjs from 'dayjs/esm';

import { IClaimHistory, NewClaimHistory } from './claim-history.model';

export const sampleWithRequiredData: IClaimHistory = {
  id: 14114,
  modificationDate: dayjs('2025-07-31T08:07'),
  newStatus: 'RESOLVED',
};

export const sampleWithPartialData: IClaimHistory = {
  id: 6493,
  modificationDate: dayjs('2025-07-31T02:29'),
  newStatus: 'COMPLETED',
  comment: 'as iridescence mediocre',
};

export const sampleWithFullData: IClaimHistory = {
  id: 28647,
  modificationDate: dayjs('2025-07-31T07:36'),
  oldStatus: 'REJECTED',
  newStatus: 'RESOLVED',
  comment: 'anaesthetise pish',
};

export const sampleWithNewData: NewClaimHistory = {
  modificationDate: dayjs('2025-07-31T07:16'),
  newStatus: 'NEW',
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
