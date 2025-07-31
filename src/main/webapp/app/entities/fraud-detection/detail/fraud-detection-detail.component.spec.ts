import { ComponentFixture, TestBed } from '@angular/core/testing';
import { provideRouter, withComponentInputBinding } from '@angular/router';
import { RouterTestingHarness } from '@angular/router/testing';
import { of } from 'rxjs';

import { FraudDetectionDetailComponent } from './fraud-detection-detail.component';

describe('FraudDetection Management Detail Component', () => {
  let comp: FraudDetectionDetailComponent;
  let fixture: ComponentFixture<FraudDetectionDetailComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [FraudDetectionDetailComponent],
      providers: [
        provideRouter(
          [
            {
              path: '**',
              loadComponent: () => import('./fraud-detection-detail.component').then(m => m.FraudDetectionDetailComponent),
              resolve: { fraudDetection: () => of({ id: 14195 }) },
            },
          ],
          withComponentInputBinding(),
        ),
      ],
    })
      .overrideTemplate(FraudDetectionDetailComponent, '')
      .compileComponents();
  });

  beforeEach(() => {
    fixture = TestBed.createComponent(FraudDetectionDetailComponent);
    comp = fixture.componentInstance;
  });

  describe('OnInit', () => {
    it('should load fraudDetection on init', async () => {
      const harness = await RouterTestingHarness.create();
      const instance = await harness.navigateByUrl('/', FraudDetectionDetailComponent);

      // THEN
      expect(instance.fraudDetection()).toEqual(expect.objectContaining({ id: 14195 }));
    });
  });

  describe('PreviousState', () => {
    it('should navigate to previous state', () => {
      jest.spyOn(window.history, 'back');
      comp.previousState();
      expect(window.history.back).toHaveBeenCalled();
    });
  });
});
