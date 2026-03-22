import { CommonModule } from '@angular/common';
import { Component, inject, signal } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Product,Comment } from '../../model/entities';
import { CommentService } from '../comment-service';
import { ProductService } from '../product-service';

@Component({
  selector: 'app-form-new-comment',
  imports: [FormsModule,CommonModule],
  templateUrl: './form-new-comment.html',
  styleUrl: './form-new-comment.css',
})
export class FormNewComment {

  private commentService = inject(CommentService);
  private productService = inject(ProductService);

  // Segnali per i dati del form
  author = signal('');
  description = signal('');
  score = signal(5);
  selectedProduct = signal<Product | null>(null);

  // Lista prodotti per il picker
  products = signal<Product[]>([]);

  constructor() {
    // Carichiamo tutti i prodotti dal servizio per associarli al commento
    this.productService.findAll().subscribe(data => this.products.set(data));
  }

  // Funzione per creare un nuovo commento
  addComment() {
    if (!this.author() || !this.description() || !this.selectedProduct()) {
      alert('Compila tutti i campi!');
      return;
    }

    const newComment: Comment = {
      id: 0, // l'ID lo gestisce il backend
      author: this.author(),
      description:this.description(),
      date: new Date(),
      score: this.score(),
      product: this.selectedProduct()!
    };

    this.commentService.save(newComment).subscribe({
      next: (comm) => {
        alert(`Commento di "${comm.author}" inviato con successo!`);
        // Reset form
        this.author.set('');
        this.description.set('');
        this.score.set(5);
        this.selectedProduct.set(null);
      },
      error: (err) => {
        console.error(err);
        alert('Errore durante l\'invio del commento.');
      }
    });

    
  
}
}
