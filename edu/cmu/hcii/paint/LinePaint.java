package edu.cmu.hcii.paint;

import java.awt.*;

public class LinePaint extends PaintObject {

    private Point start;
    private Point end;

    public double getStartX() {
        return start.getX();
    }

    public double getStartY() {
        return start.getY();
    }

    public double getEndX() {
        return end.getX();
    }

    public double getEndY() {
        return end.getY();
    }

    public void define(Point[] points) {
        if (points == null || points.length == 0)
            return;
        start = points[0];
        end = points[points.length - 1];
    }

    public Rectangle getBoundingBox() {
        int minX = Math.min(start.x, end.x) - thickness / 2;
        int minY = Math.min(start.y, end.y) - thickness / 2;
        int maxX = Math.max(start.x, end.x) + thickness / 2;
        int maxY = Math.max(start.y, end.y) + thickness / 2;
        return new Rectangle(minX, minY, maxX - minX, maxY - minY);
    }

    public void paint(Graphics2D g) {
        Stroke oldStroke = g.getStroke();
        g.setStroke(new BasicStroke(thickness));
        g.setColor(color);
        g.drawLine(start.x, start.y, end.x, end.y);
        g.setStroke(oldStroke);
    }
}
