package org.firstinspires.ftc.teamcode;

public class RobotServoAngle {
    double angle;
    double x;

    double y;

    public RobotServoAngle(double angle) {
        //constructor
        this.angle = angle;
    }
    public double getDirection() {
        //finds the direction the servo is pointing in, good for angles over 180 on both sides, and finds the raw angle
        double angle = this.angle;
        while (angle > 180) {
            angle -= 360;
        }
        while (angle < -180) {
            angle += 360;
        }
        return angle;
    }
    public void turnRobot(double angleChange) {
        this.angle += angleChange;
    }

    public void setAngle(double angle) {
        this.angle = angle;
    }

    public double getAngle() {
        return this.angle;
    }

    public void changeX(double changeAmount) {
        x += changeAmount;
    }

    public void setX(double x) {
        this.x = x;
    }

    public double getX() {
        return this.x;
    }

    public void changeY(double changeAmount) {
        y += changeAmount;
    }

    public void setY(double y) {
        this.y = y;
    }

    public double getY() {
        return this.y;
    }
}

