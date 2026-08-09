package com.javam4.collection.Map;

import java.util.LinkedHashMap;

public class ProductDriver {

	public static void main(String[] args) {
		LinkedHashMap<Integer, Product> l= new LinkedHashMap<Integer, Product>() ;
                 l.put(12, new Product("Ferrari", 200000));
                 l.put(13, new Product("Bugatti", 900000)); 
                 l.put(14, new Product("Mustang", 100000));
                 l.put(18, new Product("Mustang", 100000));
                 l.put(100, new Product("Koeinsessg", 800000));
                 l.put(17, new Product("corvette", 19000));
                 
                 
	}

}
