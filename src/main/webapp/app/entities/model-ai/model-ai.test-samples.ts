import { IModelAI, NewModelAI } from './model-ai.model';

export const sampleWithRequiredData: IModelAI = {
  id: 20593,
  fraudScore: 24096.14,
  classification: 'including',
};

export const sampleWithPartialData: IModelAI = {
  id: 2174,
  fraudScore: 25342.38,
  classification: 'helpfully gerbil',
};

export const sampleWithFullData: IModelAI = {
  id: 26803,
  fraudScore: 17161.14,
  classification: 'elliptical',
};

export const sampleWithNewData: NewModelAI = {
  fraudScore: 3017.33,
  classification: 'upon for',
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
