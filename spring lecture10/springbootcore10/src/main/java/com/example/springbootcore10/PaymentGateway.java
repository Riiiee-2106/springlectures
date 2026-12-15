package com.example.springbootcore10;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class PaymentGateway {

    private String type;
    private int retryCount;




    private PaymentProperties paymentProperties;


    //    we can do this is instance variable as well
//    public PaymentGateway(@Value("${paymentGateway.type:paytm}")String type,@Value("${paymentGateway.retry-count}") int retryCount){
//        this.type = type;
//        this.retryCount = retryCount;
//    }


//    public String getType() {
//        return type;
//    }
//
//    public int getRetryCount() {
//        return retryCount;
//    }
//
//    public void setType(String type) {
//        this.type = type;
//    }
//
//    public void setRetryCount(int retryCount) {
//        this.retryCount = retryCount;
//    }
//}


    public PaymentGateway(PaymentProperties paymentProperties) {
        this.paymentProperties = paymentProperties;
    }

    public String getType() {
        return paymentProperties.getType();
    }

    public int getRetryCount() {
        return paymentProperties.getRetryCount();
    }

    public boolean isEnabled(){
        return paymentProperties.enabled();
    }

    public int getTimeOut(){
        return paymentProperties.getTimeout();
    }


    //("/print") for web based application
    //but we are making console based application
    public void print(){
        System.out.println(getType());
        System.out.println(getRetryCount());
        System.out.println(isEnabled());
        System.out.println(getTimeOut());
    }



}




