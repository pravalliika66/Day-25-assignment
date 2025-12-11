package com.codegnan.OopProgram;

	import java.util.*;

	class Vehicle {
	    double getSpeed() {
	        return 0.0;
	    }
	}

	class Motorcycle extends Vehicle {
	    double speed;

	    Motorcycle(double speed) {
	        this.speed = speed;
	    }

	    @Override
	    double getSpeed() {
	        return speed;
	    }
	}

	 class Main {
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        double s = sc.nextDouble();

	        Vehicle v = new Motorcycle(s); // Dynamic Method Dispatch

	        System.out.println(v.getSpeed());
	    }
	}


