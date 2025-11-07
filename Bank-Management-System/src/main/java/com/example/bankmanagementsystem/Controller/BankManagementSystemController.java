package com.example.bankmanagementsystem.Controller;
import com.example.bankmanagementsystem.Api.ApiResponse;
import com.example.bankmanagementsystem.Model.Customers;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/bank-management-system")
public class BankManagementSystemController {

    ArrayList<Customers> customers =new ArrayList<>();

    @GetMapping("/get")
    public ArrayList<Customers> getCustomers(){
        return customers;
    }

    @PostMapping("/add")
    public ApiResponse addCustomer(@RequestBody Customers customer){
        customers.add(customer);
        return new ApiResponse("Customer added successfully");
    }

    @PutMapping("/update/{index}")
    public ApiResponse updateCustomer(@PathVariable int index ,@RequestBody Customers customer){
        customers.set(index, customer);
        return new ApiResponse("Customer data updated successfully");
    }

    @DeleteMapping("/delete/{index}")
    public ApiResponse deleteCustomer(@PathVariable int index){
        customers.remove(index);
        return new ApiResponse("Customer deleted successfully");
    }

    @PutMapping("/deposit/{customerIndex}/{amount}")
    public ApiResponse deposit(@PathVariable int customerIndex,@PathVariable double amount){
        customers.get(customerIndex).setBalance(customers.get(customerIndex).getBalance()+amount);
        return new ApiResponse("The deposit was successful, Current balance: "+ customers.get(customerIndex).getBalance());
    }

    @PutMapping("/withdraw/{customerIndex}/{amount}")
    public ApiResponse withdraw(@PathVariable int customerIndex,@PathVariable double amount){
        if(amount>customers.get(customerIndex).getBalance()){
            return new ApiResponse("Insufficient balance");
        }else{
            customers.get(customerIndex).setBalance(customers.get(customerIndex).getBalance()-amount);
            return new ApiResponse("The withdraw was successful, Current balance: "+customers.get(customerIndex).getBalance());
        }
    }

}
