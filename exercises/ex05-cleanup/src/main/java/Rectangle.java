/**
 * A rectangle defined by its width and height, which can report its area, be scaled, and be compared to
 * another rectangle by size.
 */
public class Rectangle {
  private double width;
  private double height;


  /**
   * Creates a new rectangle object.
   *
   * @param width the width of the rectangle
   * @param height the height of the rectangle
   */
  public Rectangle(double width, double height) {
    this.width = width;
    this.height = height;
  }

  /**
   * Returns the area of this rectangle.
   *
   * @return the area of this rectangle (width times height)
   */
  public double area() {
    return width * height;
  }

  /**
   * Scales both dimensions of the rectangle.
   *
   * @param factor the scale factor
   */
  public void scale(double factor) {
    width = width * factor;
    height = height * factor;
  }

  /**
   * Returns whether this rectangle has a larger area than another.
   *
   * @param other the rectangle to compare against
   * @return true if this rectangle's area is greater than other's area
   */
  public boolean isLargerThan(Rectangle other) {
    return area() > other.area();
  }
}
