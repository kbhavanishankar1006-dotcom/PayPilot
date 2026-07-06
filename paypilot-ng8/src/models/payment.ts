export interface Payment {
 
    paymentId?: number;
 
    billId: number;
 
    billName: string;
 
    amount: number;
 
    paymentDate: string;
 
    paymentMethod: string;
 
    status: string;
 
    transactionId?: string;
 
}
 