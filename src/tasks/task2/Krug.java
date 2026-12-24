package tasks.task2;

import java.awt.Color;
import java.awt.Graphics;

import mvc.Point;
import mvc.Shape;

public class Krug extends Shape {
	private Point center = new Point();
	private int radius;
	private Color color;

	public Krug() {};

	public Krug(Point center, int radius, Color color) {
		this.center = center;
		this.radius = radius;
		this.color = color;
	}

	@Override
	public void draw(Graphics g) {
		g.setColor(color);
		g.drawOval(center.getX() - radius, center.getY() - radius, 2 * radius, 2 * radius);
	}

	public Point getCenter() {
		return center;
	}

	public void setCenter(Point center) {
		this.center = center;
	}

	public int getRadius() {
		return radius;
	}

	public void setRadius(int radius) {
		this.radius = radius;
	}

	public Color getColor() {
		return color;
	}

	public void setColor(Color color) {
		this.color = color;
	}

	@Override
	public String toString() {
		return "Krug [centar=(" + center.getX() + ", " + center.getY() + "), radius=" + radius + ", color=" + color + "]";
	}

}
