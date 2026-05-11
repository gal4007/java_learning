
import java.util.Objects;

class Point3d {
    private double x;
    private double y;
    private double z;

    public Point3d(double x, double y, double z) {
        this.x = x;
        this.y = y;
        this.z = z;
    }

    public Point3d(double x){
        this(x, x, x);
    }

    public Point3d(){
        this(0, 0, 0);
    }

    // Методы получения доступа к координатам
    public double getX() {
        return this.x;
    }

    public double getY() {
        return this.y;
    }

    public double getZ() {
        return this.z;
    }



    //методы для изменения координат
    public void setX(double value){
        this.x = value;
    }

    public void setY(double value){
        this.y = value;
    }

    public void setZ(double value){
        this.z = value;
    }

    //
    public boolean equals(Point3d other){
        return this.x == other.getX() && this.y == other.getY() && this.z == other.getZ();
    }


    //евклидово расстояние
    public  double getEuclideanDistanceTo(Point3d other){
        return Math.sqrt(Math.pow(this.x - other.x, 2) + Math.pow(this.y - other.y, 2) + Math.pow(this.z - other.z, 2));
    }

    //манхетен
    public double getManhattanDistanceTo(Point3d other) {
        return Math.abs(this.x - other.x) + Math.abs(this.y - other.y) + Math.abs(this.z - other.z);
    }

    public String toString() {
        return String.format("(%s,%s,%s)", x, y, z);
    }


    public boolean isPointOnLine(Point3d p1, Point3d p2) {
        if (p1.equals(p2)){
            return this.equals(p1);
        }

        double abX = p2.x - p1.x;
        double abY = p2.y - p1.y;
        double abZ = p2.z - p1.z;

        double amX = this.x - p1.x;
        double amY = this.y - p1.y;
        double amZ = this.z - p1.z;

        double crossX = amY * abZ - amZ * abY;
        double crossY = amZ * abX - amX * abZ;
        double crossZ = amX * abY - amY * abX;

        double sqDistance = crossX * crossX + crossY * crossY + crossZ * crossZ;

        return sqDistance < 1e-9;
    }

    public Point3d(Point3d other) {
        this(other.x, other.y, other.z);
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Point3d point3d = (Point3d) o;
        return Double.compare(x, point3d.x) == 0 && Double.compare(y, point3d.y) == 0 && Double.compare(z, point3d.z) == 0;
    }


    public static void main(String[] args) {
        Point3d p1 = new Point3d(0, 0, 0);
        Point3d p2 = new Point3d(2, 2, 2);
        Point3d target = new Point3d(1, 1, 1);
        Point3d wrongPoint = new Point3d(1, 0, 5);

        System.out.println(target.isPointOnLine(p1, p2));
        System.out.println(wrongPoint.isPointOnLine(p1, p2));
    }
}

