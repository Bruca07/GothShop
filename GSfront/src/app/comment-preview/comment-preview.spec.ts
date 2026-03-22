import { ComponentFixture, TestBed } from '@angular/core/testing';

import { CommentPreview } from './comment-preview';

describe('CommentPreview', () => {
  let component: CommentPreview;
  let fixture: ComponentFixture<CommentPreview>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [CommentPreview]
    })
    .compileComponents();

    fixture = TestBed.createComponent(CommentPreview);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
