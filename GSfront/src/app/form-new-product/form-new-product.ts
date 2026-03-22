import { CommonModule } from '@angular/common';
import { Component, inject, signal } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Artist, Product } from '../../model/entities';
import { ArtistService } from '../artist-service';
import { ProductService } from '../product-service';

@Component({
  selector: 'app-form-new-product',
  imports: [FormsModule,CommonModule],
  templateUrl: './form-new-product.html',
  styleUrl: './form-new-product.css',
})
export class FormNewProduct {

  private productService = inject(ProductService);
  private artistService = inject(ArtistService);

  // Segnali per i dati del form
  name = signal('');
  img = signal('');
  cost = signal('');
  inStock = signal(true);
  selectedArtist = signal<Artist | null>(null);
  material = signal('');   
size = signal('');       

  // Lista artisti per il picker
  artists = signal<Artist[]>([]);

  constructor() {
    // Carichiamo tutti gli artisti dal servizio
    this.artistService.findAll().subscribe(data => this.artists.set(data));
  }

  // Funzione per creare un nuovo prodotto
  saveProduct() {
    if (!this.name() || !this.cost() || !this.selectedArtist()) {
      alert('Compila tutti i campi!');
      return;
    }

    const newProduct: Product = {
      id: 0, // l'ID lo gestisce il backend
      name: this.name(),
      img: this.img(),
      date: new Date(),
      cost: this.cost(),
      inStock: this.inStock(),
      artist: this.selectedArtist()!,
      available: true, // riguarda l'archivio
      material: this.material(),
      size: this.size()

    };

    this.productService.save(newProduct).subscribe({
      next: (prod) => {
        alert(`Prodotto "${prod.name}" creato con successo!`);
        // Reset form
        this.name.set('');
        this.img.set('');
        this.cost.set('');
        this.inStock.set(true);
        this.selectedArtist.set(null);
      },
      error: (err) => {
        console.error(err);
        alert('Errore durante la creazione del prodotto.');
      }
    });
}
}
