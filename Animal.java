package com.codegnan.OopProgram;


	import java.util.*;

	class Animal {
	    int getLifespan() {
	        return 0;
	    }
	}

	class Elephant extends Animal {
	    int lifespan;

	    Elephant(int lifespan) {
	        this.lifespan = lifespan;
	    }

	    @Override
	    int getLifespan() {
	        return lifespan;
	    }
	}

class Main {
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        int life = sc.nextInt();

	        Animal a = new Elephant(life); // Dynamic Method Dispatch

	        System.out.println(a.getLifespan());
	    }
	}


