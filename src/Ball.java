public class Ball {

    private double xCoord;
    private double yCoord;
    private double xVelocity;
    private double yVelocity;
    private final double radius;
    
    public Ball(double xCoord, double yCoord, double veloUpperBound, double veloLowerBound, double radius){
        this.xCoord = xCoord;
        this.yCoord = yCoord;
        this.xVelocity = Math.random() * (veloUpperBound - veloLowerBound) + veloLowerBound;
        this.yVelocity = Math.random() * (veloUpperBound - veloLowerBound) + veloLowerBound;
        this.radius = radius;
    }

    public void moveX(){
        this.xCoord += xVelocity;
    }

    public void moveY(){
        this.yCoord += yVelocity;
    }

    public void reverseX(){
        this.xVelocity = this.xVelocity * (-1);
    }

    public void reverseY(){
        this.yVelocity = this.yVelocity * (-1);
    }

    public double getX(){
        return this.xCoord;
    }

    public double getY(){
        return this.yCoord;
    }

    public void resetEnemy(double veloLowerBound, double veloUpperBound){
        this.xCoord = Math.random();
        this.yCoord = Math.random();
        this.xVelocity = Math.random() * (veloUpperBound - veloLowerBound) + veloLowerBound;
        this.yVelocity = Math.random() * (veloUpperBound - veloLowerBound) + veloLowerBound;
    }

    public void resetPlayer(){
        this.xCoord = 0.5;
        this.yCoord = 0.5;
    }
}
