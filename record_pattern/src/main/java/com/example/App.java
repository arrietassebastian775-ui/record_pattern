package com.example;

public class App {
	//Metodo que recibe un objeto como parametro y muestra los detalles de dicho objeto
	//utilizando la sentencia if y pattern con el metodo instanceof
	//y ademas destructure del tipo record que es uno de los record pattern
	static void imprimedetailes(Object obj) {
		
		// En java 21 con record pattern, especificamente con ndestructure
		if (obj instanceof Book(String titulo, String autor)) {
			System.out.println("titulo del libro: " + titulo);
			System.out.println("autor del libro: " + autor);
		}
	}
	
    public static void main(String[] args) {
    
    		//Crear un objeto de tipo record Book
    	
    	//Book libro = new Book("java es bueno", "yo mismo");
    	
    	Book libro = Book.builder()
    			.title("java es bueno")
    			.author("yo mismo")
    			.build();  
    	imprimedetailes(libro);
    	
    	
    	/*
    	 * Record patterns can also be nested, allowing you to destructure 
    	 * complex object graphs in a single step:
		 */
    	
    	
    	Library library = Library.builder()
    			.name("biblioteca de mostoles")
    			.bestseller(
    					Book.builder()
    					.title("java programing")
    					.author("john doe")
    					.build()
    					
    			).build();
    	
    	
    	if (library instanceof Library(String nombre, Book(var titulo, var autor))) {
    		System.out.println("En la biblioteca: " + nombre + ", el bestseller: " + 
    		titulo + ", por el autor: " + autor);
			
		}
    	
    	
    	}
}
