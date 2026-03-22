import { ComponentFixture, TestBed } from '@angular/core/testing';

import { FormNewComment } from './form-new-comment';

describe('FormNewComment', () => {
  let component: FormNewComment;
  let fixture: ComponentFixture<FormNewComment>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [FormNewComment]
    })
    .compileComponents();

    fixture = TestBed.createComponent(FormNewComment);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
