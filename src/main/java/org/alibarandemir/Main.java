package org.alibarandemir;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        double kdv=0.18;
        Scanner input = new Scanner(System.in);
        double amount= input.nextDouble();
        double kdvTutar=amount+amount*kdv;

        System.out.println("kdvli tutar: "+kdvTutar);


    }
}