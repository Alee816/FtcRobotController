package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@TeleOp
@Disabled

public class TeamMemberPractice extends OpMode {
    @Override
    public void init() {

    }
    double squareInputWithSign(double input) {
        double output = input * input;
        if (input < 0) {
            output *= -1;
        }
        return output;
    }
    @Override
    public void loop() {
        double yAxis = gamepad1.left_stick_y;
        yAxis = squareInputWithSign(yAxis);
        telemetry.addData("Position", gamepad1.left_stick_y);
        telemetry.addData("Modified Position", yAxis);
    }
}
