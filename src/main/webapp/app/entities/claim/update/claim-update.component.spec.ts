import { ComponentFixture, TestBed } from '@angular/core/testing';
import { HttpResponse, provideHttpClient } from '@angular/common/http';
import { FormBuilder } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';
import { Subject, from, of } from 'rxjs';

import { IClaimTemplate } from 'app/entities/claim-template/claim-template.model';
import { ClaimTemplateService } from 'app/entities/claim-template/service/claim-template.service';
import { ICustomer } from 'app/entities/customer/customer.model';
import { CustomerService } from 'app/entities/customer/service/customer.service';
import { IAgent } from 'app/entities/agent/agent.model';
import { AgentService } from 'app/entities/agent/service/agent.service';
import { IAdministrator } from 'app/entities/administrator/administrator.model';
import { AdministratorService } from 'app/entities/administrator/service/administrator.service';
import { IModelAI } from 'app/entities/model-ai/model-ai.model';
import { ModelAIService } from 'app/entities/model-ai/service/model-ai.service';
import { IClaim } from '../claim.model';
import { ClaimService } from '../service/claim.service';
import { ClaimFormService } from './claim-form.service';

import { ClaimUpdateComponent } from './claim-update.component';

describe('Claim Management Update Component', () => {
  let comp: ClaimUpdateComponent;
  let fixture: ComponentFixture<ClaimUpdateComponent>;
  let activatedRoute: ActivatedRoute;
  let claimFormService: ClaimFormService;
  let claimService: ClaimService;
  let claimTemplateService: ClaimTemplateService;
  let customerService: CustomerService;
  let agentService: AgentService;
  let administratorService: AdministratorService;
  let modelAIService: ModelAIService;

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [ClaimUpdateComponent],
      providers: [
        provideHttpClient(),
        FormBuilder,
        {
          provide: ActivatedRoute,
          useValue: {
            params: from([{}]),
          },
        },
      ],
    })
      .overrideTemplate(ClaimUpdateComponent, '')
      .compileComponents();

    fixture = TestBed.createComponent(ClaimUpdateComponent);
    activatedRoute = TestBed.inject(ActivatedRoute);
    claimFormService = TestBed.inject(ClaimFormService);
    claimService = TestBed.inject(ClaimService);
    claimTemplateService = TestBed.inject(ClaimTemplateService);
    customerService = TestBed.inject(CustomerService);
    agentService = TestBed.inject(AgentService);
    administratorService = TestBed.inject(AdministratorService);
    modelAIService = TestBed.inject(ModelAIService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('should call claimTemplate query and add missing value', () => {
      const claim: IClaim = { id: 9987 };
      const claimTemplate: IClaimTemplate = { id: 27213 };
      claim.claimTemplate = claimTemplate;

      const claimTemplateCollection: IClaimTemplate[] = [{ id: 27213 }];
      jest.spyOn(claimTemplateService, 'query').mockReturnValue(of(new HttpResponse({ body: claimTemplateCollection })));
      const expectedCollection: IClaimTemplate[] = [claimTemplate, ...claimTemplateCollection];
      jest.spyOn(claimTemplateService, 'addClaimTemplateToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ claim });
      comp.ngOnInit();

      expect(claimTemplateService.query).toHaveBeenCalled();
      expect(claimTemplateService.addClaimTemplateToCollectionIfMissing).toHaveBeenCalledWith(claimTemplateCollection, claimTemplate);
      expect(comp.claimTemplatesCollection).toEqual(expectedCollection);
    });

    it('should call Customer query and add missing value', () => {
      const claim: IClaim = { id: 9987 };
      const customer: ICustomer = { id: 26915 };
      claim.customer = customer;

      const customerCollection: ICustomer[] = [{ id: 26915 }];
      jest.spyOn(customerService, 'query').mockReturnValue(of(new HttpResponse({ body: customerCollection })));
      const additionalCustomers = [customer];
      const expectedCollection: ICustomer[] = [...additionalCustomers, ...customerCollection];
      jest.spyOn(customerService, 'addCustomerToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ claim });
      comp.ngOnInit();

      expect(customerService.query).toHaveBeenCalled();
      expect(customerService.addCustomerToCollectionIfMissing).toHaveBeenCalledWith(
        customerCollection,
        ...additionalCustomers.map(expect.objectContaining),
      );
      expect(comp.customersSharedCollection).toEqual(expectedCollection);
    });

    it('should call Agent query and add missing value', () => {
      const claim: IClaim = { id: 9987 };
      const agent: IAgent = { id: 25235 };
      claim.agent = agent;

      const agentCollection: IAgent[] = [{ id: 25235 }];
      jest.spyOn(agentService, 'query').mockReturnValue(of(new HttpResponse({ body: agentCollection })));
      const additionalAgents = [agent];
      const expectedCollection: IAgent[] = [...additionalAgents, ...agentCollection];
      jest.spyOn(agentService, 'addAgentToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ claim });
      comp.ngOnInit();

      expect(agentService.query).toHaveBeenCalled();
      expect(agentService.addAgentToCollectionIfMissing).toHaveBeenCalledWith(
        agentCollection,
        ...additionalAgents.map(expect.objectContaining),
      );
      expect(comp.agentsSharedCollection).toEqual(expectedCollection);
    });

    it('should call Administrator query and add missing value', () => {
      const claim: IClaim = { id: 9987 };
      const administrator: IAdministrator = { id: 5636 };
      claim.administrator = administrator;

      const administratorCollection: IAdministrator[] = [{ id: 5636 }];
      jest.spyOn(administratorService, 'query').mockReturnValue(of(new HttpResponse({ body: administratorCollection })));
      const additionalAdministrators = [administrator];
      const expectedCollection: IAdministrator[] = [...additionalAdministrators, ...administratorCollection];
      jest.spyOn(administratorService, 'addAdministratorToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ claim });
      comp.ngOnInit();

      expect(administratorService.query).toHaveBeenCalled();
      expect(administratorService.addAdministratorToCollectionIfMissing).toHaveBeenCalledWith(
        administratorCollection,
        ...additionalAdministrators.map(expect.objectContaining),
      );
      expect(comp.administratorsSharedCollection).toEqual(expectedCollection);
    });

    it('should call ModelAI query and add missing value', () => {
      const claim: IClaim = { id: 9987 };
      const modelAI: IModelAI = { id: 6418 };
      claim.modelAI = modelAI;

      const modelAICollection: IModelAI[] = [{ id: 6418 }];
      jest.spyOn(modelAIService, 'query').mockReturnValue(of(new HttpResponse({ body: modelAICollection })));
      const additionalModelAIS = [modelAI];
      const expectedCollection: IModelAI[] = [...additionalModelAIS, ...modelAICollection];
      jest.spyOn(modelAIService, 'addModelAIToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ claim });
      comp.ngOnInit();

      expect(modelAIService.query).toHaveBeenCalled();
      expect(modelAIService.addModelAIToCollectionIfMissing).toHaveBeenCalledWith(
        modelAICollection,
        ...additionalModelAIS.map(expect.objectContaining),
      );
      expect(comp.modelAISSharedCollection).toEqual(expectedCollection);
    });

    it('should update editForm', () => {
      const claim: IClaim = { id: 9987 };
      const claimTemplate: IClaimTemplate = { id: 27213 };
      claim.claimTemplate = claimTemplate;
      const customer: ICustomer = { id: 26915 };
      claim.customer = customer;
      const agent: IAgent = { id: 25235 };
      claim.agent = agent;
      const administrator: IAdministrator = { id: 5636 };
      claim.administrator = administrator;
      const modelAI: IModelAI = { id: 6418 };
      claim.modelAI = modelAI;

      activatedRoute.data = of({ claim });
      comp.ngOnInit();

      expect(comp.claimTemplatesCollection).toContainEqual(claimTemplate);
      expect(comp.customersSharedCollection).toContainEqual(customer);
      expect(comp.agentsSharedCollection).toContainEqual(agent);
      expect(comp.administratorsSharedCollection).toContainEqual(administrator);
      expect(comp.modelAISSharedCollection).toContainEqual(modelAI);
      expect(comp.claim).toEqual(claim);
    });
  });

  describe('save', () => {
    it('should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IClaim>>();
      const claim = { id: 19124 };
      jest.spyOn(claimFormService, 'getClaim').mockReturnValue(claim);
      jest.spyOn(claimService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ claim });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: claim }));
      saveSubject.complete();

      // THEN
      expect(claimFormService.getClaim).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(claimService.update).toHaveBeenCalledWith(expect.objectContaining(claim));
      expect(comp.isSaving).toEqual(false);
    });

    it('should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IClaim>>();
      const claim = { id: 19124 };
      jest.spyOn(claimFormService, 'getClaim').mockReturnValue({ id: null });
      jest.spyOn(claimService, 'create').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ claim: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: claim }));
      saveSubject.complete();

      // THEN
      expect(claimFormService.getClaim).toHaveBeenCalled();
      expect(claimService.create).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IClaim>>();
      const claim = { id: 19124 };
      jest.spyOn(claimService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ claim });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(claimService.update).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).not.toHaveBeenCalled();
    });
  });

  describe('Compare relationships', () => {
    describe('compareClaimTemplate', () => {
      it('should forward to claimTemplateService', () => {
        const entity = { id: 27213 };
        const entity2 = { id: 12390 };
        jest.spyOn(claimTemplateService, 'compareClaimTemplate');
        comp.compareClaimTemplate(entity, entity2);
        expect(claimTemplateService.compareClaimTemplate).toHaveBeenCalledWith(entity, entity2);
      });
    });

    describe('compareCustomer', () => {
      it('should forward to customerService', () => {
        const entity = { id: 26915 };
        const entity2 = { id: 21032 };
        jest.spyOn(customerService, 'compareCustomer');
        comp.compareCustomer(entity, entity2);
        expect(customerService.compareCustomer).toHaveBeenCalledWith(entity, entity2);
      });
    });

    describe('compareAgent', () => {
      it('should forward to agentService', () => {
        const entity = { id: 25235 };
        const entity2 = { id: 18913 };
        jest.spyOn(agentService, 'compareAgent');
        comp.compareAgent(entity, entity2);
        expect(agentService.compareAgent).toHaveBeenCalledWith(entity, entity2);
      });
    });

    describe('compareAdministrator', () => {
      it('should forward to administratorService', () => {
        const entity = { id: 5636 };
        const entity2 = { id: 5842 };
        jest.spyOn(administratorService, 'compareAdministrator');
        comp.compareAdministrator(entity, entity2);
        expect(administratorService.compareAdministrator).toHaveBeenCalledWith(entity, entity2);
      });
    });

    describe('compareModelAI', () => {
      it('should forward to modelAIService', () => {
        const entity = { id: 6418 };
        const entity2 = { id: 2494 };
        jest.spyOn(modelAIService, 'compareModelAI');
        comp.compareModelAI(entity, entity2);
        expect(modelAIService.compareModelAI).toHaveBeenCalledWith(entity, entity2);
      });
    });
  });
});
