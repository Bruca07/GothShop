import { Component, inject, signal } from '@angular/core';
import { ProductService } from '../product-service';
import { Product } from '../../model/entities';
import { ProductPreview } from '../product-preview/product-preview';
import { CommonModule } from '@angular/common';
import { FormNewProduct } from "../form-new-product/form-new-product";

@Component({
  selector: 'app-recent-product',
  imports: [CommonModule, ProductPreview, FormNewProduct],
  templateUrl: './recent-product.html',
  styleUrl: './recent-product.css',
})
export class RecentProduct {
// componente padre di product preview. il padre deve fare fetch perchè gestisce i dati
//prende i dati da Backend, li memorizza e li filtra se serve.
//Per ottenere quei dati, si serve del service (ProductService) che fa la chiamata al backend

private productService = inject(ProductService);

// memorizzo i prodotti recenti
  products = signal<Product[]>([]);

  constructor() {

    // carico i prodotti recenti dal service:
    this.productService.findRecent().subscribe(data=>this.products.set(data));
  }

}
