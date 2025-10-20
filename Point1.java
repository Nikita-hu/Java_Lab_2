import java.io.UnsupportedEncodingException;
class Point1 {
    private int x;
    private int y;
    
    public Point1(int x, int y) {
        this.x = x;
        this.y = y;
    }
    
    // Геттеры
    public int getX() {
        return x;
    }
    
    public int getY() {
        return y;
    }
    
    // Сеттеры
    public void setX(int x) {
        this.x = x;
    }
    
    public void setY(int y) {
        this.y = y;
    }
    
    @Override
    public String toString() {
        return "{" + x + " ; " + y + "}";
    }
}

class Line {
    private Point1 start;
    private Point1 end;
    public Line(Point1 start, Point1 end) {
        this.start = start;
        this.end = end;
    }
    
    @Override
    public String toString() {
        return "Линия от " + start + " до " + end;
    }
    
    // Геттеры
    public Point1 getStart() {
        return start;
    }
    
    public Point1 getEnd() {
        return end;
    }
    
    // Сеттеры
    public void setStart(Point1 start) {
        this.start = start;
    }
    
    public void setEnd(Point1 end) {
        this.end = end;
    }
}