package com.andihasan7.javadasarpzn;

public class IfStatment {
	public static void main(String[] args) {
    
    	int nilai = 70;
        int absen = 90;
        
        if (nilai >= 75 && absen >= 75) {
        	System.out.println("Selamat Anda lulus!");
        } else {
        	System.out.println("Silakan coba lagi tahun depan!");
        }
        
        if (nilai >= 80 && absen >= 80) {
        	System.out.println("Nilai Anda A");
        } else if (nilai >= 70 && absen >= 70) {
        	System.out.println("Nilai Anda B");
        } else if (nilai >= 60 && absen >= 60) {
        	System.out.println("Nilai Anda C");
        } else if (nilai >= 50 && absen >= 50) {
        	System.out.println("Nilai Anda D");
        } else {
        	System.out.println("Nilai Anda E");
        }
		
        
	}
}
