package com.bobashop;

import com.bobashop.enums.SnackType;

public class Main {
    public static void main(String[] args) {

for(SnackType snackType : SnackType.values()){
    System.out.println(snackType.getDisplayName());
}



    }
}