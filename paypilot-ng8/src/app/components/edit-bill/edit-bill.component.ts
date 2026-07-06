import { Component, OnInit } from '@angular/core';

import { FormBuilder, FormGroup, Validators } from '@angular/forms';

import { ActivatedRoute, Router } from '@angular/router';

import { NavbarComponent } from '../navbar/navbar.component';
 
@Component({

  selector: 'app-edit-bill',
  templateUrl: './edit-bill.component.html',

  styleUrls: ['./edit-bill.component.css']

})

export class EditBillComponent implements OnInit {
 
  billForm!: FormGroup;
 
  billId!: number;
 
  constructor(

    private fb: FormBuilder,

    private route: ActivatedRoute,

    private router: Router

  ) {}
 
  ngOnInit(): void {
 
    this.billId = Number(this.route.snapshot.paramMap.get('id'));
 
    this.billForm = this.fb.group({
 
      billName: ['Electricity Bill', Validators.required],
 
      amount: [2500, Validators.required],
 
      dueDate: ['2026-07-15', Validators.required],
 
      category: ['Electricity', Validators.required]
 
    });
 
  }
 
  updateBill() {
 
    if (this.billForm.invalid) {
 
      this.billForm.markAllAsTouched();
 
      return;
 
    }
 
    console.log(this.billForm.value);
 
    alert("Bill Updated Successfully");
 
    this.router.navigate(['/bills']);
 
  }
 
}
 