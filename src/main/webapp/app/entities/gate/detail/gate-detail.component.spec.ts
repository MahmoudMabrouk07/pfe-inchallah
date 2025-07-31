import { ComponentFixture, TestBed } from '@angular/core/testing';
import { provideRouter, withComponentInputBinding } from '@angular/router';
import { RouterTestingHarness } from '@angular/router/testing';
import { of } from 'rxjs';

import { GateDetailComponent } from './gate-detail.component';

describe('Gate Management Detail Component', () => {
  let comp: GateDetailComponent;
  let fixture: ComponentFixture<GateDetailComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [GateDetailComponent],
      providers: [
        provideRouter(
          [
            {
              path: '**',
              loadComponent: () => import('./gate-detail.component').then(m => m.GateDetailComponent),
              resolve: { gate: () => of({ id: 30952 }) },
            },
          ],
          withComponentInputBinding(),
        ),
      ],
    })
      .overrideTemplate(GateDetailComponent, '')
      .compileComponents();
  });

  beforeEach(() => {
    fixture = TestBed.createComponent(GateDetailComponent);
    comp = fixture.componentInstance;
  });

  describe('OnInit', () => {
    it('should load gate on init', async () => {
      const harness = await RouterTestingHarness.create();
      const instance = await harness.navigateByUrl('/', GateDetailComponent);

      // THEN
      expect(instance.gate()).toEqual(expect.objectContaining({ id: 30952 }));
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
