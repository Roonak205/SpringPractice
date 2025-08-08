package com.techkmr.SpringDemo;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
//  Paytm obj = new Paytm();
//   System.out.println(obj.ProcessPayment(paymentDetailsLog));
//      
//  PhonePay obj1 = new PhonePay();
//    	System.out.println(obj1.ProcessPayment(200));
//    
    	   
//    		 PaymentGateway obj = new Paytm();
//    		    System.out.println(obj.ProcessPayment(100));
//    		       
//    		    PaymentGateway obj1 = new PhonePay();
//    		     	System.out.println(obj1.ProcessPayment(200));
//    		       
    
    	ApplicationContext context = new ClassPathXmlApplicationContext("./spring.xml ");
        PaymentGateway myPaytm = (PaymentGateway)context.getBean("paytm");
    	System.out.println(myPaytm.ProcessPayment(900));
    }
    
  
}
