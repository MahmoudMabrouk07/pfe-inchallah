import { IGate, NewGate } from './gate.model';

export const sampleWithRequiredData: IGate = {
  id: 24213,
  condition: 'aw upside-down',
  actionSiVrai: 'astonishing garage grass',
  actionSiFaux: 'whenever',
};

export const sampleWithPartialData: IGate = {
  id: 24508,
  condition: 'since',
  actionSiVrai: 'sardonic huzzah',
  actionSiFaux: 'scrap astride',
};

export const sampleWithFullData: IGate = {
  id: 18208,
  condition: 'scarification pfft',
  actionSiVrai: 'mutate planula',
  actionSiFaux: 'decide',
};

export const sampleWithNewData: NewGate = {
  condition: 'freight release nifty',
  actionSiVrai: 'exterior colon cluttered',
  actionSiFaux: 'mechanically mature',
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
