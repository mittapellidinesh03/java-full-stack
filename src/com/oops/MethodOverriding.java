package com.oops;

import java.io.IOException;

class Shape  {
   double Area() throws Exception {
		return 0;
	};
}

	class Circle extends Shape  {
		int r = 5;

		@Override
		double Area() throws IOException{ // child Exception (if child overridden method throws exception,
						// then parents class method must throws same Exception or parent Exception
			double CircleArea = 3.14 * r * r;
			System.out.println("Area of Circle:" + CircleArea);
			return CircleArea;
		}

	}

	class Rectangle extends Shape {
		int l = 6;
		int b = 8;

		@Override
		double Area() {
			double RectangleArea = l * b;
			System.out.println("Area of Rectangle:" + RectangleArea);
			return RectangleArea;
		}
	}

	class Triangle extends Shape {
		@Override
		double Area() {
			int b = 5;
			int h = 4;
			double TriangleArea = (b * h) / (2);
			System.out.println("Area of Triangle:" + TriangleArea);
			return TriangleArea;
		}
	}

	class Square extends Shape {
		@Override
		double Area() {
			int s = 4;
			double SquareArea = s * s;
			System.out.println("Area of Square:" + SquareArea);
			return SquareArea;
		}
	}

public class MethodOverriding {

	public static void main(String[] args) throws Exception {
		Circle c = new Circle();
		Shape sh = new Circle();
		sh.Area();// upcasting(Dynamic method dispatching)
		Rectangle r1= (Rectangle)new Shape();//down casting
		r1.Area(); //classcastException
		Rectangle r = new Rectangle();
		Triangle t = new Triangle();
		Square s = new Square();
		c.Area();
		r.Area();
		t.Area();
		s.Area();
	}
}