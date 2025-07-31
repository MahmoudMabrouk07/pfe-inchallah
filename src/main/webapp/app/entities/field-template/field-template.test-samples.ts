import { IFieldTemplate, NewFieldTemplate } from './field-template.model';

export const sampleWithRequiredData: IFieldTemplate = {
  id: 29802,
  fieldName: 'ceramic each voluntarily',
  fieldType: 'happy',
};

export const sampleWithPartialData: IFieldTemplate = {
  id: 22878,
  fieldName: 'gleefully',
  fieldType: 'pause',
};

export const sampleWithFullData: IFieldTemplate = {
  id: 27488,
  fieldName: 'fully bewail',
  fieldType: 'unkempt',
  regexValidation: 'tenant',
};

export const sampleWithNewData: NewFieldTemplate = {
  fieldName: 'midst after',
  fieldType: 'entomb',
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
