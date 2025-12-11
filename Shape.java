package com.codegnan.OopProgram;

	import java.util.*;

	class Shape {
	    void calculateVolume() {
	        System.out.println("Calculating volume of Shape.");
	    }

		double getArea() {
			// TODO Auto-generated method stub
			return 0;
		}
	}

	class Cube extends Shape {
	    double side;

	    Cube(double side) {
	        this.side = side;
	    }

	    @Override
	    void calculateVolume() {
	        double volume = side * side * side;
	        System.out.printf("Volume of Cube: %.2f\n", volume);
	    }
	}

	class Cuboid extends Shape {
	    double length, width, height;

	    Cuboid(double length, double width, double height) {
	        this.length = length;
	        this.width = width;
	        this.height = height;
	    }

	    @Override
	    void calculateVolume() {
	        double volume = length * width * height;
	        System.out.printf("Volume of Cuboid: %.2f\n", volume);
	    }
	}

	class Main {
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        // Input for Cube
	        System.out.println("Side of the cube:");
	        double side = sc.nextDouble();

	        Shape s = new Shape();
	        s.calculateVolume();  // Base class message

	        Cube cube = new Cube(side);
	        cube.calculateVolume();

	        // Input for Cuboid
	        System.out.println("Length of the cuboid:");
	        double length = sc.nextDouble();

	        System.out.println("Width of the cuboid:");
	        double width = sc.nextDouble();

	        System.out.println("Height of the cuboid:");
	        double height = sc.nextDouble();

	        Cuboid cuboid = new Cuboid(length, width, height);
	        cuboid.calculateVolume();
	    }
	}


