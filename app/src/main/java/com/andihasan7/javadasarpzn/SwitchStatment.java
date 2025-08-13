package com.andihasan7.javadasarpzn;

public class SwitchStatment {
	public static void main(String[] args) {
    
    	var nilai = "B";
        
        switch (nilai) {
        	
            case "A":
            	System.out.println("Wow Anda lulus dengan sangat baik");
                break;
            case "B":
            case "C":
                System.out.println("Anda lulus cukup baik");
                break;
            case "D":
            	System.out.println("Anda tidak lulus");
                break;
            default:
            	System.out.println("Mungkin Anda salah jurusan");    
        }
		
        
	}
}
