import { ComponentFixture, TestBed } from '@angular/core/testing';
import { provideRouter, withComponentInputBinding } from '@angular/router';
import { RouterTestingHarness } from '@angular/router/testing';
import { of } from 'rxjs';

import { ClaimTemplateDetailComponent } from './claim-template-detail.component';

describe('ClaimTemplate Management Detail Component', () => {
  let comp: ClaimTemplateDetailComponent;
  let fixture: ComponentFixture<ClaimTemplateDetailComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [ClaimTemplateDetailComponent],
      providers: [
        provideRouter(
          [
            {
              path: '**',
              loadComponent: () => import('./claim-template-detail.component').then(m => m.ClaimTemplateDetailComponent),
              resolve: { claimTemplate: () => of({ id: 27213 }) },
            },
          ],
          withComponentInputBinding(),
        ),
      ],
    })
      .overrideTemplate(ClaimTemplateDetailComponent, '')
      .compileComponents();
  });

  beforeEach(() => {
    fixture = TestBed.createComponent(ClaimTemplateDetailComponent);
    comp = fixture.componentInstance;
  });

  describe('OnInit', () => {
    it('should load claimTemplate on init', async () => {
      const harness = await RouterTestingHarness.create();
      const instance = await harness.navigateByUrl('/', ClaimTemplateDetailComponent);

      // THEN
      expect(instance.claimTemplate()).toEqual(expect.objectContaining({ id: 27213 }));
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
