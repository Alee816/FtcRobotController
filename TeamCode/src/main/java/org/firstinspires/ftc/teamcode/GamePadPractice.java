package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@TeleOp
@Disabled

public class GamePadPractice extends OpMode {
    @Override
    public void init() {

    }
    @Override
    public void loop() {
        double speedForward = -gamepad1.left_stick_y / 2;
        telemetry.addData("X", gamepad1.left_stick_x);
        telemetry.addData("Y", speedForward);
        telemetry.addData("X2", gamepad1.right_stick_x);
        telemetry.addData("Y2", gamepad1.right_stick_y);
        telemetry.addData("A Button", gamepad1.a);
        telemetry.addData("B Button", gamepad1.b);
        telemetry.addData("Difference", gamepad1.left_stick_x - gamepad1.right_stick_x);
    }
}
