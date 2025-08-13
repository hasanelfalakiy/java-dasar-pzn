package com.andihasan7.javadasarpzn;

public class Variable {
	public static void main(String[] args) {
    
    	// tidak langsung diinisialisasi, jadi default value-nya null
        // jika number default value-nya 0
        String name;
        
        name = "Andi Hasan Ashari";
        
        int age = 28;
        String address = "Ngawi";
        
		System.out.println(name);
        System.out.println(age);
        System.out.println(address);
        
        // misal ingin mengganti nilai variabel name
        name = "Minato Namikaze";
        
        System.out.println(name);
        
        // deklarasi variabel dengan keyword var
        // harus diinisialisasi langsung 
        // var firstName = "Andi";
        
        // System.out.println(firstName);
        
	}
}
