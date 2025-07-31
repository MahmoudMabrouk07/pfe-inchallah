import { TestBed } from '@angular/core/testing';

import { sampleWithNewData, sampleWithRequiredData } from '../gate.test-samples';

import { GateFormService } from './gate-form.service';

describe('Gate Form Service', () => {
  let service: GateFormService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(GateFormService);
  });

  describe('Service methods', () => {
    describe('createGateFormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createGateFormGroup();

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            condition: expect.any(Object),
            actionSiVrai: expect.any(Object),
            actionSiFaux: expect.any(Object),
            workflowInstance: expect.any(Object),
          }),
        );
      });

      it('passing IGate should create a new form with FormGroup', () => {
        const formGroup = service.createGateFormGroup(sampleWithRequiredData);

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            condition: expect.any(Object),
            actionSiVrai: expect.any(Object),
            actionSiFaux: expect.any(Object),
            workflowInstance: expect.any(Object),
          }),
        );
      });
    });

    describe('getGate', () => {
      it('should return NewGate for default Gate initial value', () => {
        const formGroup = service.createGateFormGroup(sampleWithNewData);

        const gate = service.getGate(formGroup) as any;

        expect(gate).toMatchObject(sampleWithNewData);
      });

      it('should return NewGate for empty Gate initial value', () => {
        const formGroup = service.createGateFormGroup();

        const gate = service.getGate(formGroup) as any;

        expect(gate).toMatchObject({});
      });

      it('should return IGate', () => {
        const formGroup = service.createGateFormGroup(sampleWithRequiredData);

        const gate = service.getGate(formGroup) as any;

        expect(gate).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing IGate should not enable id FormControl', () => {
        const formGroup = service.createGateFormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewGate should disable id FormControl', () => {
        const formGroup = service.createGateFormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});
