import { TestBed } from '@angular/core/testing';

import { sampleWithNewData, sampleWithRequiredData } from '../field-template.test-samples';

import { FieldTemplateFormService } from './field-template-form.service';

describe('FieldTemplate Form Service', () => {
  let service: FieldTemplateFormService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(FieldTemplateFormService);
  });

  describe('Service methods', () => {
    describe('createFieldTemplateFormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createFieldTemplateFormGroup();

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            fieldName: expect.any(Object),
            fieldType: expect.any(Object),
            regexValidation: expect.any(Object),
            claimTemplate: expect.any(Object),
          }),
        );
      });

      it('passing IFieldTemplate should create a new form with FormGroup', () => {
        const formGroup = service.createFieldTemplateFormGroup(sampleWithRequiredData);

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            fieldName: expect.any(Object),
            fieldType: expect.any(Object),
            regexValidation: expect.any(Object),
            claimTemplate: expect.any(Object),
          }),
        );
      });
    });

    describe('getFieldTemplate', () => {
      it('should return NewFieldTemplate for default FieldTemplate initial value', () => {
        const formGroup = service.createFieldTemplateFormGroup(sampleWithNewData);

        const fieldTemplate = service.getFieldTemplate(formGroup) as any;

        expect(fieldTemplate).toMatchObject(sampleWithNewData);
      });

      it('should return NewFieldTemplate for empty FieldTemplate initial value', () => {
        const formGroup = service.createFieldTemplateFormGroup();

        const fieldTemplate = service.getFieldTemplate(formGroup) as any;

        expect(fieldTemplate).toMatchObject({});
      });

      it('should return IFieldTemplate', () => {
        const formGroup = service.createFieldTemplateFormGroup(sampleWithRequiredData);

        const fieldTemplate = service.getFieldTemplate(formGroup) as any;

        expect(fieldTemplate).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing IFieldTemplate should not enable id FormControl', () => {
        const formGroup = service.createFieldTemplateFormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewFieldTemplate should disable id FormControl', () => {
        const formGroup = service.createFieldTemplateFormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});
