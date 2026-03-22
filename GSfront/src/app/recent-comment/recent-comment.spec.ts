import { ComponentFixture, TestBed } from '@angular/core/testing';

import { RecentComment } from './recent-comment';

describe('RecentComment', () => {
  let component: RecentComment;
  let fixture: ComponentFixture<RecentComment>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [RecentComment]
    })
    .compileComponents();

    fixture = TestBed.createComponent(RecentComment);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
