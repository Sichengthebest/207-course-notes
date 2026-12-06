public class Rectangle {
    private double width;
    private double height;

    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    /**
     * returns the area of this rectangle
     * @return area
     */
    public double area() {
        return width * height;
    }

    /**
     * scales both dimensions of the rectangle
     * @param factor the scale factor
     */
    public void scale(double factor) {
        width = width * factor;
        height = height * factor;
    }

    public boolean isLargerThan(Rectangle other) {
        return area() > other.area();
    }
}
