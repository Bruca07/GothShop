import { Component, inject, input, signal } from '@angular/core';
import { Product } from '../../model/entities';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { CommentPreview } from "../comment-preview/comment-preview";
import { CommentService } from '../comment-service'; 
import { Comment } from '../../model/entities'; 

@Component({
  selector: 'app-product-preview',
  imports: [CommonModule, FormsModule,CommentPreview],
  templateUrl: './product-preview.html',
  styleUrl: './product-preview.css',
 
})
export class ProductPreview {
// componente figlio di:(recent-product, archive)
  // devo caricare il prodotto,il prodotto mi arriva dal padre
  // il componente figlio gestisce la PRESENTAZIONE. mostra i dati che il padre
  //gli passa non si preoccupa di come ARRIVANO.
  product = input.required<Product>();

  showStatus = input.required<boolean>();
  private commentService = inject(CommentService);


     commentsOpen = signal(false);
     comments = signal<Comment[]>([]);
      loadingComments = signal(false);
      detailsOpen = signal(false);   

    toggleComments() {
      if (!this.commentsOpen() && this.comments().length === 0) {
        this.loadingComments.set(true);
        this.commentService.findByProduct(this.product().id).subscribe({
          next: (data) => {
            this.comments.set(data);
            this.loadingComments.set(false);
          },
          error: () => this.loadingComments.set(false)
        });
      }
      this.commentsOpen.set(!this.commentsOpen());
    }

    openDetails() {                     
    this.detailsOpen.set(true);
  }

   closeDetails() {                 
    this.detailsOpen.set(false);
  }

  getSizes(): string[] {               
    return this.product().size.split(',');
  }


  


  
}
