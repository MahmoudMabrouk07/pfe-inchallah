import dayjs from 'dayjs/esm';

import { IFraudDetection, NewFraudDetection } from './fraud-detection.model';

export const sampleWithRequiredData: IFraudDetection = {
  id: 15630,
  score: 23849.28,
  detectionDate: dayjs('2025-07-31T15:32'),
  riskLevel: 'oof among',
  details: 'that narrate',
};

export const sampleWithPartialData: IFraudDetection = {
  id: 12625,
  model: 6600,
  score: 18349.51,
  detectionDate: dayjs('2025-07-31T17:17'),
  riskLevel: 'rust',
  details: 'hover inquisitively',
};

export const sampleWithFullData: IFraudDetection = {
  id: 6798,
  model: 10986,
  score: 8786.3,
  detectionDate: dayjs('2025-07-31T17:29'),
  riskLevel: 'red bah',
  details: 'labourer forgery',
};

export const sampleWithNewData: NewFraudDetection = {
  score: 27056.7,
  detectionDate: dayjs('2025-07-31T18:15'),
  riskLevel: 'backburn phooey floodlight',
  details: 'heavily',
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
