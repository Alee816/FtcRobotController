package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@TeleOp

public class UseRobotServoAngleOpMode extends OpMode {

    RobotServoAngle robotServoAngle = new RobotServoAngle(0);

    @Override
    public void init() {
        robotServoAngle.setAngle(0);
        robotServoAngle.setX(0);
        robotServoAngle.setY(0);
    }

    @Override
    public void loop() {
        if (gamepad1.a) {
            robotServoAngle.turnRobot(0.1);
        }
        else if (gamepad1.b) {
            robotServoAngle.turnRobot(-0.1);
        }

        if (gamepad1.dpad_left) {
            robotServoAngle.changeX(0.1);
        }
        else if (gamepad1.dpad_right) {
            robotServoAngle.changeX(-0.1);
        }

        if (gamepad1.dpad_down) {
            robotServoAngle.changeY(0.1);
        }
        else if (gamepad1.dpad_up) {
            robotServoAngle.changeY(-0.1);
        }

        telemetry.addData("Direction Of Servo", robotServoAngle.getDirection());
        telemetry.addData("Angle", robotServoAngle.getAngle());
        telemetry.addData("X Position", robotServoAngle.getX());
        telemetry.addData("Y Position", robotServoAngle.getY());
    }
}
