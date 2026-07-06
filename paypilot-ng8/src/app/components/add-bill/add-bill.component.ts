import { Component } from '@angular/core';

import { FormBuilder, FormGroup, Validators } from '@angular/forms';

import { NavbarComponent } from '../navbar/navbar.component';
 
@Component({

  selector: 'app-add-bill',
  templateUrl: './add-bill.component.html',

  styleUrls: ['./add-bill.component.css']

})

export class AddBillComponent {
 
  billForm: FormGroup;
 
  constructor(private fb: FormBuilder) {
 
    this.billForm = this.fb.group({
 
      billName: ['', Validators.required],
 
      amount: ['', [Validators.required, Validators.min(1)]],
 
      dueDate: ['', Validators.required],
 
      category: ['', Validators.required]
 
    });
 
  }
 
  addBill() {
 
    if (this.billForm.invalid) {
 
      this.billForm.markAllAsTouched();
 
      return;
 
    }
 
    console.log(this.billForm.value);
 
    alert("Bill Added Successfully!");
 
    this.billForm.reset();
 
  }
 
}
 