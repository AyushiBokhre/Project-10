import { ComponentFixture, TestBed } from '@angular/core/testing';

import { TimetalelistComponent } from './timetalelist.component';

describe('TimetalelistComponent', () => {
  let component: TimetalelistComponent;
  let fixture: ComponentFixture<TimetalelistComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ TimetalelistComponent ]
    })
    .compileComponents();

    fixture = TestBed.createComponent(TimetalelistComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
