package com.codegnan.OopProgram;

	import java.util.*;

	class Shape1 {
	    double getArea() {
	        return 0.0;
	    }
	}

	class Circle extends Shape {
	    double radius;

	    Circle(double radius) {
	        this.radius = radius;
	    }

	    @Override
	    double getArea() {
	        return Math.PI * radius * radius;
	    }
	}

	 class Main {
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        double r = sc.nextDouble();

	        Shape s = new Circle(r); // Dynamic Method Dispatch

	        double area = s.getArea();
	        System.out.printf("Area of Circle: %.2f", area);
	    }
	}


