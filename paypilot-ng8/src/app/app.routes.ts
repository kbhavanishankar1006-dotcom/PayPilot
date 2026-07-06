import { Routes } from '@angular/router';
import { BillListComponent } from './components/bill-list/bill-list.component';
import { AddBillComponent } from './components/add-bill/add-bill.component';
import { SchedulePaymentComponent } from './components/schedule-payment/schedule-payment.component';
import { EditBillComponent } from './components/edit-bill/edit-bill.component';
import { TrackPaymentComponent } from './components/track-payment/track-payment.component';
import { PaymentHistoryComponent } from './components/payment-history/payment-history.component';
import { ProfileComponent } from './components/profile/profile.component';
import { PageNotFoundComponent } from './components/page-not-found/page-not-found.component';
import { LoginComponent } from './components/login/login.component';
import { RegisterComponent } from './components/register/register.component';
import { DashboardComponent } from './components/dashboard/dashboard.component';
import { AuthGuard } from './guards/auth-guard';

export const routes: Routes = [
  {
    path: '',
    redirectTo: 'login',
    pathMatch: 'full'
  },
  {
    path: 'login',
    component: LoginComponent
  },
  {
    path: 'register',
    component: RegisterComponent
  },
  {
    path: 'dashboard',
    component: DashboardComponent,
    canActivate: [AuthGuard]
  },
  {
    path: 'bills',
    component: BillListComponent,
    canActivate: [AuthGuard]
  },
  {
    path: 'addBill',
    component: AddBillComponent,
    canActivate: [AuthGuard]
  },
  {
    path: 'editBill/:id',
    component: EditBillComponent,
    canActivate: [AuthGuard]
  },
  {
    path: 'schedule',
    component: SchedulePaymentComponent,
    canActivate: [AuthGuard]
  },
  {
    path: 'track',
    component: TrackPaymentComponent,
    canActivate: [AuthGuard]
  },
  {
    path: 'history',
    component: PaymentHistoryComponent,
    canActivate: [AuthGuard]
  },
  {
    path: 'profile',
    component: ProfileComponent,
    canActivate: [AuthGuard]
  },
  {
    path: '**',
    component: PageNotFoundComponent
  }
];
