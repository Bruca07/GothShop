import { Component, inject, OnInit, signal } from '@angular/core';
import { ProductPreview } from '../product-preview/product-preview';
import { ProductService } from '../product-service';
import { Product } from '../../model/entities';
import { FormsModule } from '@angular/forms';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-archive',
  imports: [FormsModule, ProductPreview, CommonModule],
  templateUrl: './archive.html',
  styleUrl: './archive.css',
})
export class Archive implements OnInit {

  // iniettiamo il service per caricare i prodotti facendo fetch
  private productService = inject(ProductService);

  // memorizziamo i dati usando i signals
  products = signal<Product[]>([]);
  
  // signal per prodotti nell'archivio
  notAvailable = signal<Product[]>([]);

  available = signal<Product[]>([]);


  constructor() {}

  // metodo per il click sul pulsante
  loadArchive() {
    this.productService.findAll().subscribe({
      next: (products) => {
        this.products.set(products); // tutti i prodotti
        const notAvailable = products.filter(p => !p.available); // solo non disponibili
        this.notAvailable.set(notAvailable);
        console.log("Prodotti non disponibili:", notAvailable);

        const available = products.filter(p => p.available); // solo disponibili
        this.available.set(available);
        console.log("Prodotti disponibili:", available);


      },
      error: (err) => console.log(err)
    });
  }

  ngOnInit(): void {
    this.loadArchive();
  }
}
 