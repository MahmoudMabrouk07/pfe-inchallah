import { IClaimTemplate, NewClaimTemplate } from './claim-template.model';

export const sampleWithRequiredData: IClaimTemplate = {
  id: 4496,
  name: 'yowza',
  type: 'diversity meanwhile joint',
};

export const sampleWithPartialData: IClaimTemplate = {
  id: 15726,
  name: 'after unnecessarily',
  type: 'implode',
};

export const sampleWithFullData: IClaimTemplate = {
  id: 5154,
  name: 'afraid phooey instantly',
  type: 'hence behest lox',
};

export const sampleWithNewData: NewClaimTemplate = {
  name: 'ugh developmental out',
  type: 'painfully grizzled',
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
