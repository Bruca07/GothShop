import { CommonModule } from '@angular/common';
import { Component, input } from '@angular/core';
import { Comment } from '../../model/entities';


@Component({
  selector: 'app-comment-preview',
  imports: [CommonModule],
  templateUrl: './comment-preview.html',
  styleUrl: './comment-preview.css',
})
export class CommentPreview {

comment = input.required<Comment>();

getStars(score: number): number[] {
  return Array(score).fill(0);
}

getEmptyStars(score: number): number[] {
  return Array(5 - score).fill(0);
}

}
