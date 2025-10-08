package com.SPSW.sample.ex_02_RA_Concepts;

public class APITesting_Lab03_RA_NP {
    //No design pattern
    //Method Type 1(No argument and no return type)
    public void step1() {
        System.out.println("Step 1");
    }

    public void step2() {
        System.out.println("Step 3");
    }

    //Method Type 2( argument with no return type)
    public void step3(String param1) {
        System.out.println("Step 3");
    }

    public static void main(String[] args) {
        APITesting_Lab03_RA_NP NBP = new APITesting_Lab03_RA_NP();
        NBP.step1();
        NBP.step2();
        NBP.step3("Suresh");
    }
}
