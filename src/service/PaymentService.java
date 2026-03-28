package service;

import models.*;
import enumaration.PaymentMode;

import java.util.Scanner;
import java.util.stream.Stream;

public class PaymentService implements IPaymentService{

    public void processPayment(Payment payment) {
        System.out.println("\nProcessing Payment......");
        printMsgWithProgressBar(30,50);
        System.out.println("\nPayment Done: ₹"+payment.getAmount());
        System.out.println("*---- Payment Successful ----*\n");
    }


    private void printMsgWithProgressBar(int length, long timeInterval)
    {
        char incomplete = '░';
        char complete = '█';
        StringBuilder builder = new StringBuilder();
        Stream.generate(() -> incomplete).limit(length).forEach(builder::append);
        for(int i = 0; i < length; i++)
        {
            builder.replace(i,i+1,String.valueOf(complete));
            String progressBar = "\r"+builder;
            System.out.print(progressBar);
            try
            {
                Thread.sleep(timeInterval);
            }
            catch (InterruptedException e)
            {
                System.out.println(e);
            }
        }
    }

}