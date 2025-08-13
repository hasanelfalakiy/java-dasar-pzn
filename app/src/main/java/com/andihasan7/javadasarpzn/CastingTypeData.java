package com.andihasan7.javadasarpzn;

public class CastingTypeData {
	
    public static void main(String[] args) {
    	
        byte bite = 10;
        short sort = bite; // casting otomatis (widening casting) dg keyword Byte tidak bisa
        int iniInt = sort;
        
        System.out.println(iniInt);
        
        // narrowing casting (casting manual)
        // int ke byte
        int iniInt2 = 1000; 
        byte iniByte2 = (byte) iniInt2; // hati-hati number overflow
        System.out.println(iniByte2);// -24 karena byte hanya muat 127
    }
}
