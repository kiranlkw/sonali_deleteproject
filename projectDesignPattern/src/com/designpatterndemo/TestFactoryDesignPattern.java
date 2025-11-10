package com.designpatterndemo;



interface Product
{
	public void displayProduct();
}

class Product_A implements Product
{

	@Override
	public void displayProduct() {
		System.out.println("Product from Class A");
		
	}
	
}

class Product_B implements Product
{

	@Override
	public void displayProduct() {
		System.out.println("Product from Class B");
		
	}
	
}


class ProductFactory
{
	public static Product createProduct(String type)
	{
		if(type.equals("A"))
			return new Product_A();
		else if(type.equals("B"))
			return new Product_B();
		return null;
	}
}


public class TestFactoryDesignPattern {

	public static void main(String[] args) {
		
		   Product ob1=    ProductFactory.createProduct("A");
		   ob1.displayProduct();
		   
		   Product ob2=    ProductFactory.createProduct("B");
		   ob2.displayProduct();
	}

}
