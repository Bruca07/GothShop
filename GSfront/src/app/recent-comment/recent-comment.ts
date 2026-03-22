import { Component, inject, signal } from '@angular/core';
import { CommentService } from '../comment-service';
import { CommonModule } from '@angular/common';
import { CommentPreview } from '../comment-preview/comment-preview';
import { Comment } from '../../model/entities';


@Component({
  selector: 'app-recent-comment',
  imports: [CommonModule,CommentPreview],
  templateUrl: './recent-comment.html',
  styleUrl: './recent-comment.css',
})
export class RecentComment {

  private commentService = inject(CommentService);

  // memorizzo i commenti recenti.
  comments = signal<Comment[]>([]);

  constructor() {

    // carico i commenti recenti dal service
    this.commentService.findRecent().subscribe(data=>this.comments.set(data));
  }



}
