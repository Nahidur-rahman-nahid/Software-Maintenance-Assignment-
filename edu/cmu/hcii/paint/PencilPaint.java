package edu.cmu.hcii.paint;

import java.awt.*;

public class PencilPaint extends PaintObject {

    Point[] points;

    public PencilPaint() {

    }

    public double getStartX() {
        return points[0].getX();
    }

    public double getStartY() {
        return points[0].getY();
    }

    public double getEndX() {
        return points[points.length - 1].getX();
    }

    public double getEndY() {
        return points[points.length - 1].getY();
    }

    public void define(Point[] points) {

        this.points = points;

    }

    public Rectangle getBoundingBox() {

        int minX = Integer.MAX_VALUE, minY = Integer.MAX_VALUE;
        int maxX = Integer.MIN_VALUE, maxY = Integer.MIN_VALUE;

        for (int pointIndex = points.length - 1; pointIndex >= 0; pointIndex--) {
            int x = (int) points[pointIndex].getX();
            int y = (int) points[pointIndex].getY();

            int left = x - thickness / 2;
            int right = x + thickness / 2;
            int top = y - thickness / 2;
            int bottom = y + thickness / 2;

            if (left < minX)
                minX = left;
            if (right > maxX)
                maxX = right;
            if (top < minY)
                minY = top;
            if (bottom > maxY)
                maxY = bottom;
        }

        return new Rectangle(minX, minY, maxX - minX, maxY - minY);

    }

    public void paint(Graphics2D g) {

        Stroke oldStroke = g.getStroke();
        g.setStroke(new BasicStroke(thickness));
        g.setColor(color);

        for (int pointIndex = points.length - 1; pointIndex >= 1; pointIndex--) {

            Point one = points[pointIndex];
            Point two = points[pointIndex - 1];
            g.drawLine((int) one.getX(), (int) one.getY(), (int) two.getX(), (int) two.getY());

        }

        g.setStroke(oldStroke);

    }

}
