import { ComponentFixture, TestBed } from '@angular/core/testing';

import { FormNewProduct } from './form-new-product';

describe('FormNewProduct', () => {
  let component: FormNewProduct;
  let fixture: ComponentFixture<FormNewProduct>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [FormNewProduct]
    })
    .compileComponents();

    fixture = TestBed.createComponent(FormNewProduct);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
