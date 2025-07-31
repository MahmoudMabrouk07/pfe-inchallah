import { TestBed } from '@angular/core/testing';

import { sampleWithNewData, sampleWithRequiredData } from '../model-ai.test-samples';

import { ModelAIFormService } from './model-ai-form.service';

describe('ModelAI Form Service', () => {
  let service: ModelAIFormService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(ModelAIFormService);
  });

  describe('Service methods', () => {
    describe('createModelAIFormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createModelAIFormGroup();

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            fraudScore: expect.any(Object),
            classification: expect.any(Object),
          }),
        );
      });

      it('passing IModelAI should create a new form with FormGroup', () => {
        const formGroup = service.createModelAIFormGroup(sampleWithRequiredData);

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            fraudScore: expect.any(Object),
            classification: expect.any(Object),
          }),
        );
      });
    });

    describe('getModelAI', () => {
      it('should return NewModelAI for default ModelAI initial value', () => {
        const formGroup = service.createModelAIFormGroup(sampleWithNewData);

        const modelAI = service.getModelAI(formGroup) as any;

        expect(modelAI).toMatchObject(sampleWithNewData);
      });

      it('should return NewModelAI for empty ModelAI initial value', () => {
        const formGroup = service.createModelAIFormGroup();

        const modelAI = service.getModelAI(formGroup) as any;

        expect(modelAI).toMatchObject({});
      });

      it('should return IModelAI', () => {
        const formGroup = service.createModelAIFormGroup(sampleWithRequiredData);

        const modelAI = service.getModelAI(formGroup) as any;

        expect(modelAI).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing IModelAI should not enable id FormControl', () => {
        const formGroup = service.createModelAIFormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewModelAI should disable id FormControl', () => {
        const formGroup = service.createModelAIFormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});
