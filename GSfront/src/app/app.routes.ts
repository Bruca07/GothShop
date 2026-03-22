import { Routes } from '@angular/router';
import { Archive } from './archive/archive';
import { ArtistPicker } from './artist-picker/artist-picker';
import { HomePage } from './home-page/home-page';
import { RecentComment } from './recent-comment/recent-comment';
import { Login } from './login/login';
import { authGuard } from './guards/auth-guard';

export const routes: Routes = [
    { path: 'login', component: Login },          // pagina login pubblica
    { path: '', component: HomePage, canActivate: [authGuard] },
    { path: 'archive', component: Archive, canActivate: [authGuard] },
    { path: 'artist-picker', component: ArtistPicker, canActivate: [authGuard] },
    { path: 'commenti', component: RecentComment, canActivate: [authGuard] },
];