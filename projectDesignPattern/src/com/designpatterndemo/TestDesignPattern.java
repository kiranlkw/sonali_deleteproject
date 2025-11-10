package com.designpatterndemo;

//DesignPattern: Provide the solution of any problem or System architecture.
/*
Types of Design Patterns
1.	Creational Patterns: These patterns deal with object creation
mechanisms. 
	Examples: Singleton, Factory Method, Abstract Factory, Builder, Prototype.
	
2.	Structural Patterns: These patterns focus on how to compose classes and objects to 
 form larger structures. 
	Examples: Adapter, Decorator, Proxy, Composite, Flyweight, Facade.
	
3.	Behavioral Patterns: These patterns deal with object collaboration and responsibility
assignment.

o	Examples: Observer, Strategy, Command, Chain of Responsibility, State, Mediator.

*/

/*
Singleton Design Pattern
The Singleton Design Pattern ensures that a class has only one instance and provides a
global point of access to that instance. It is used when you need to control access to 
shared resources, like database connections or configuration settings.
*/


class SingletonDemo
{
	private static SingletonDemo obj=null;
	
	int x=10;
	private SingletonDemo() {
		
		
	}
	
	public static SingletonDemo getInstance()
	{
		if(obj==null)
		{
			obj=new SingletonDemo();
		}
		
		return obj;
	}
}


public class TestDesignPattern {

	public static void main(String[] args) {
		
	
		SingletonDemo ob1= SingletonDemo.getInstance();
		SingletonDemo ob2= SingletonDemo.getInstance();
		ob1.x=20;
		
		System.out.println(ob1);
		System.out.println(ob2);
		
		System.out.println(ob1.x);
		System.out.println(ob2.x);
		
	}

}
