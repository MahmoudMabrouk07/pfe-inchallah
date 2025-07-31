import { ComponentFixture, TestBed } from '@angular/core/testing';
import { provideRouter, withComponentInputBinding } from '@angular/router';
import { RouterTestingHarness } from '@angular/router/testing';
import { of } from 'rxjs';

import { NotificationChannelTemplateDetailComponent } from './notification-channel-template-detail.component';

describe('NotificationChannelTemplate Management Detail Component', () => {
  let comp: NotificationChannelTemplateDetailComponent;
  let fixture: ComponentFixture<NotificationChannelTemplateDetailComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [NotificationChannelTemplateDetailComponent],
      providers: [
        provideRouter(
          [
            {
              path: '**',
              loadComponent: () =>
                import('./notification-channel-template-detail.component').then(m => m.NotificationChannelTemplateDetailComponent),
              resolve: { notificationChannelTemplate: () => of({ id: 25957 }) },
            },
          ],
          withComponentInputBinding(),
        ),
      ],
    })
      .overrideTemplate(NotificationChannelTemplateDetailComponent, '')
      .compileComponents();
  });

  beforeEach(() => {
    fixture = TestBed.createComponent(NotificationChannelTemplateDetailComponent);
    comp = fixture.componentInstance;
  });

  describe('OnInit', () => {
    it('should load notificationChannelTemplate on init', async () => {
      const harness = await RouterTestingHarness.create();
      const instance = await harness.navigateByUrl('/', NotificationChannelTemplateDetailComponent);

      // THEN
      expect(instance.notificationChannelTemplate()).toEqual(expect.objectContaining({ id: 25957 }));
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
