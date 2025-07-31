import { ComponentFixture, TestBed } from '@angular/core/testing';
import { provideRouter, withComponentInputBinding } from '@angular/router';
import { RouterTestingHarness } from '@angular/router/testing';
import { of } from 'rxjs';

import { TemplateNotificationDetailComponent } from './template-notification-detail.component';

describe('TemplateNotification Management Detail Component', () => {
  let comp: TemplateNotificationDetailComponent;
  let fixture: ComponentFixture<TemplateNotificationDetailComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [TemplateNotificationDetailComponent],
      providers: [
        provideRouter(
          [
            {
              path: '**',
              loadComponent: () => import('./template-notification-detail.component').then(m => m.TemplateNotificationDetailComponent),
              resolve: { templateNotification: () => of({ id: 6795 }) },
            },
          ],
          withComponentInputBinding(),
        ),
      ],
    })
      .overrideTemplate(TemplateNotificationDetailComponent, '')
      .compileComponents();
  });

  beforeEach(() => {
    fixture = TestBed.createComponent(TemplateNotificationDetailComponent);
    comp = fixture.componentInstance;
  });

  describe('OnInit', () => {
    it('should load templateNotification on init', async () => {
      const harness = await RouterTestingHarness.create();
      const instance = await harness.navigateByUrl('/', TemplateNotificationDetailComponent);

      // THEN
      expect(instance.templateNotification()).toEqual(expect.objectContaining({ id: 6795 }));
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
