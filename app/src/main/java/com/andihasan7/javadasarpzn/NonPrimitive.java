package com.andihasan7.javadasarpzn;

public class NonPrimitive {
	public static void main(String[] args) {
    
    	Integer iniInteger = 100;
        Long iniLong = 100000L;
        
        Byte iniByte = null;
        
        System.out.println(iniByte);
        
        iniByte = 100;
        
        System.out.println(iniByte);
        
        int iniInteger1 = 100;
        
        Integer iniInteger2 = iniInteger1;
        
        System.out.println(iniInteger2);
        
        // casting tipe data non compatible dari object/non primitif ke primitif
        // Integer/int ke short & byte
        short iniShort = iniInteger2.shortValue();
        byte iniByte1 = iniInteger2.byteValue();
        System.out.println("");
        System.out.println(iniShort);
        System.out.println(iniByte1);
        
	}
}
