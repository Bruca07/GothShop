import { Component, inject, signal } from '@angular/core';
import { Product } from '../../model/entities';
import { RecentProduct } from '../recent-product/recent-product';
import { FormNewProduct } from '../form-new-product/form-new-product';
import { Router, RouterLink } from '@angular/router';
import { AdminService } from '../admin-service';

@Component({
  selector: 'app-home-page',
  imports: [ RecentProduct,FormNewProduct,RouterLink ],
  templateUrl: './home-page.html',
  styleUrl: './home-page.css',
})
export class HomePage {
  
  adminService = inject(AdminService);

// Iniezione del Router per far funzionare il tasto Archivio
  private router = inject(Router);

// La home page funge da contenitore per i componenti RecentProduct e Archive
selectedProduct = signal<Product | undefined>(undefined);

  onProductSelected(product: Product) {
    this.selectedProduct.set(product);
  }
  goToArchive() {
    this.router.navigate(['/archive']);
  }
   logout() {
    this.adminService.doLogout();
  }
 
}
