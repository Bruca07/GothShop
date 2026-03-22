import { ComponentFixture, TestBed } from '@angular/core/testing';

import { ArtistPicker } from './artist-picker';

describe('ArtistPicker', () => {
  let component: ArtistPicker;
  let fixture: ComponentFixture<ArtistPicker>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [ArtistPicker]
    })
    .compileComponents();

    fixture = TestBed.createComponent(ArtistPicker);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
