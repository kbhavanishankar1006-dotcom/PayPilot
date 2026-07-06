import { Component } from '@angular/core';

import { NavbarComponent } from '../navbar/navbar.component';
 
@Component({

  selector: 'app-bill-list',
  templateUrl: './bill-list.component.html',

  styleUrls: ['./bill-list.component.css']

})

export class BillListComponent {
 
  bills = [

    {

      id: 1,

      billName: 'Electricity',

      amount: 2500,

      dueDate: '2026-07-10',

      status: 'Pending'

    },

    {

      id: 2,

      billName: 'Water',

      amount: 800,

      dueDate: '2026-07-15',

      status: 'Paid'

    },

    {

      id: 3,

      billName: 'Internet',

      amount: 1200,

      dueDate: '2026-07-20',

      status: 'Pending'

    }

  ];
 
  editBill(id: number) {

    alert('Edit Bill ID : ' + id);

  }
 
  deleteBill(id: number) {
 
    if(confirm('Are you sure you want to delete this bill?')){
 
      this.bills = this.bills.filter(b => b.id !== id);
 
    }
 
  }
 
}
 