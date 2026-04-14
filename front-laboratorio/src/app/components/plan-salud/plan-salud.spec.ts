import { ComponentFixture, TestBed } from '@angular/core/testing';

import { PlanSalud } from './plan-salud';

describe('PlanSalud', () => {
  let component: PlanSalud;
  let fixture: ComponentFixture<PlanSalud>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [PlanSalud],
    }).compileComponents();

    fixture = TestBed.createComponent(PlanSalud);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
