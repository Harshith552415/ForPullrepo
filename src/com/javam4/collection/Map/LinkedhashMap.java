package com.javam4.collection.Map;

import java.util.LinkedHashMap;

public class LinkedhashMap {
     public static void main(String[] args) {
		LinkedHashMap<Integer, String> l= new LinkedHashMap<Integer, String>() ;
		l.put(12, "Ferrari");
		l.put(13, "pagani");
		l.put(14, "Aventador");
		l.put(14, "Lamborgini Aventador");
		l.put(10, "Mustang");
		l.put(null, "BMW");
		
		System.out.println(l);
	}
}
