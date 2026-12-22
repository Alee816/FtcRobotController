package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@TeleOp
@Disabled

public class VariablePractice extends OpMode {
    @Override
    public void init() {
        int teamNumber = 23014;
        int motorAngle = 90;
        double motorSpeed = 0.75;
        boolean clawClosed = true;
        String name = "Your Name Here";

        telemetry.addData("Team Number", teamNumber);
        telemetry.addData("Motor Angle", motorAngle);
        telemetry.addData("Motor Speed", motorSpeed);
        telemetry.addData("Claw State", clawClosed);
        telemetry.addData("Name", name);
    }

    @Override
    public void loop() {

    }
}
