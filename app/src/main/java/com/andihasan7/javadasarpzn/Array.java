package com.andihasan7.javadasarpzn;

public class Array {
	public static void main(String[] args) {
    
    	String[] arrayString; // deklarasi array
        arrayString = new String[3]; // tentukan jumlah array
        
        // cara langsung 
        String[] stringArray = new String[3];
        
        arrayString[0] = "Andi";
        arrayString[1] = "Hasan";
        arrayString[2] = "Ashari";
        
		System.out.println(arrayString[0]);
        System.out.println(arrayString[1]);
        System.out.println(arrayString[2]);
        
        // inisialisasi array langsung tanpa menentukan panjang/jumlah array
        int[] intArray = new int[] {
        	1, 0, 5, 8, 9
        };
        
        // mengubah data 
        intArray[1] = 100;
        
        System.out.println(intArray[1]);
        System.out.println(intArray.length);
        
        // yg ini lebih simple
        long[] longArray = {
        	1, 0, 5, 8, 9
        };
        
        // array didalam array
        String[][] members = {
        	{"andi", "hasan"},
            {"joko", "susanto"},
            {"eko", "kurniawan"}
        };
        // meengakses
        System.out.println(members[0][1]);
        System.out.println(members[2][0]);
        
        
	}
}
