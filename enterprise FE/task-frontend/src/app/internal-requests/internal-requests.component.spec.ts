import { ComponentFixture, TestBed } from '@angular/core/testing';

import { InternalRequestsComponent } from './internal-requests.component';

describe('InternalRequestsComponent', () => {
  let component: InternalRequestsComponent;
  let fixture: ComponentFixture<InternalRequestsComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ InternalRequestsComponent ]
    })
    .compileComponents();

    fixture = TestBed.createComponent(InternalRequestsComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
