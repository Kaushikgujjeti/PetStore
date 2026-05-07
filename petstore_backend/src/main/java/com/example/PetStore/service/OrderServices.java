package com.example.PetStore.service;

import org.json.JSONObject;
import org.springframework.stereotype.Service;

import com.example.PetStore.entity.PaymentTransactionDetailsEntity;
import com.razorpay.Order;
import com.razorpay.RazorpayClient;

@Service
public class OrderServices {
   
   private static final String KEY="rzp_test_SXSe4A40my7P5";
   private static final String KEY_SECRET="GtSe0U3bhqZB9GMFWGhY6YIV";
   private static final String CURRENCY="INR";
   public PaymentTransactionDetailsEntity orderCreateTransaction(double amount)
   {
   try {
   JSONObject jsonObject=new JSONObject();
   jsonObject.put("amount", amount*100);
   jsonObject.put("currency", CURRENCY);
   RazorpayClient razorpayClient=new RazorpayClient(KEY, KEY_SECRET);

   Order order= razorpayClient.orders.create(jsonObject);
   return orderTransaction(order);
   } catch (Exception e) {
   // TODO Auto-generated catch block
   System.out.println(e.getMessage());
   }
   return null;
   }
   private PaymentTransactionDetailsEntity orderTransaction(Order order)
   {
   String orderid=order.get("id");
   String currency=order.get("currency");
   int amount=order.get("amount");
   PaymentTransactionDetailsEntity orderTransactionDetails=new

		   PaymentTransactionDetailsEntity(orderid, currency, amount,KEY);

   return orderTransactionDetails;
   }

}


