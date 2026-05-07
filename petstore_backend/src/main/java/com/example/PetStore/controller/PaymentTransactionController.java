
package com.example.PetStore.controller;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.example.PetStore.entity.PaymentTransactionDetailsEntity;
import com.example.PetStore.service.OrderServices;


@RestController

public class PaymentTransactionController {



	

	@Autowired

	private OrderServices orderServices;

	

	@CrossOrigin(origins = "*")

	@GetMapping("/getTransaction/{amount}")

	public PaymentTransactionDetailsEntity getTransaction(@PathVariable(name="amount") double amount)

	{

		PaymentTransactionDetailsEntity transactionDetails = orderServices.orderCreateTransaction(amount);

		

		if(transactionDetails != null)
		{
			return transactionDetails;
		}
		else
		{
			return null;
		}

	}

	

}