import { IClaimTemplate } from 'app/entities/claim-template/claim-template.model';

export interface IFieldTemplate {
  id: number;
  fieldName?: string | null;
  fieldType?: string | null;
  regexValidation?: string | null;
  claimTemplate?: Pick<IClaimTemplate, 'id'> | null;
}

export type NewFieldTemplate = Omit<IFieldTemplate, 'id'> & { id: null };
