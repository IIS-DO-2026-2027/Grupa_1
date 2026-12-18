package prototype;

import java.awt.Color;

import mvc.Point;

public class TestPrototype {

	public static void main(String[] args) {
		
		//1. način prototype - shallow copy
		Point startPoint = new Point(10, 10, Color.BLACK);
		Point endPoint = new Point(20, 20, Color.BLACK);
		
		LineShallow line = new LineShallow(startPoint, endPoint, Color.black);
		
		LineShallow lineClone = line.clone();
		
		System.out.println(line);
		System.out.println(lineClone);
		
		line.getStartPoint().setX(987);
		System.out.println(line); // x-->987
		System.out.println(lineClone); // x-->987
		
		
		//2. način prototype - deep copy
		Point p1 = new Point(1, 1, Color.BLACK);
		Point p2 = new Point(2, 2, Color.BLACK);
		
		LineDeep line2 = new LineDeep(p1, p2, Color.BLACK);
		LineDeep lineCopy2 = line2.clone();
		
		System.out.println(line2);
		System.out.println(lineCopy2);
		
		line2.getStartPoint().setX(9);
		System.out.println(line2);
		System.out.println(lineCopy2);
		

	}

}
