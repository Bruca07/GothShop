import { CommonModule } from '@angular/common';
import { Component, inject, OnInit, output, signal } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { ArtistService } from '../artist-service';
import { Artist } from '../../model/entities';

@Component({
  selector: 'app-artist-picker',
  imports: [CommonModule,FormsModule],
  templateUrl: './artist-picker.html',
  styleUrl: './artist-picker.css',
})
export class ArtistPicker implements OnInit {
private artistService = inject(ArtistService);

artists = signal<Artist[]>([]); 
  artistSelected = output<Artist>();
  
  ngOnInit() {
    this.artistService.findAll().subscribe({
      next: (data) => this.artists.set(data),
      error: (err) => console.error('Errore nel caricamento artisti', err)
    });
  }

  onSelectionChange(event: Event) {
    const id = Number((event.target as HTMLSelectElement).value);
    const artist = this.artists().find(a => a.id === id);
    if (artist) this.artistSelected.emit(artist);
  }
}
