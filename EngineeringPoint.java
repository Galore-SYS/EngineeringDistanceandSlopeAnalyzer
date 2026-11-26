public class EngineeringPoint {

    private double x;
    private double y;

    public EngineeringPoint(double X, double Y){
        this.x=X;
        this.y=Y;
    }

    void setX(double x){
        this.x = x;
    }

    void setY(double y){
        this.y = y;
    }

    double getX(){
        return this.x;
    }
    double getY(){
        return this.y;
    }

    public double calculateDistance(EngineeringPoint point) {
        double deltaX = point.getX() - this.x;
        double deltaY = point.getY() - this.y;
        return Math.sqrt(Math.pow(deltaX, 2)+ Math.pow(deltaY, 2));
    }
    
    public double calculateSlope(EngineeringPoint point){
        double deltaX = point.getX() - this.x;
        if(deltaX==0){
            throw new ArithmeticException("Undefined");
        }
        double deltaY = point.getY() - this.y;
        return deltaX/deltaY;
    }
}
