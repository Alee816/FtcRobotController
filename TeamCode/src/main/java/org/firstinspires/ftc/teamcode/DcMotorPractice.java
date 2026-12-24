package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.teamcode.Mechanisms.MotorTest;

@TeleOp
public class DcMotorPractice extends OpMode {
    MotorTest motorTest = new MotorTest();
    boolean gpaOn;
    boolean gpbOn;

    @Override
    public void init() {
        motorTest.init(hardwareMap);
    }

    @Override
    public void loop() {
        gpaOn = gamepad1.a;
        gpbOn = gamepad1.b;
        double speed = -gamepad1.left_stick_y;

        if (speed != 0) {
            motorTest.setMotorSpeed(speed / 4);
        }
        else {
            motorTest.setMotorSpeed(0);
        }

        if (gpaOn) {
            motorTest.zeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        }
        else if (gpbOn) {
            motorTest.zeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
        }

        telemetry.addData("RPM", motorTest.getMotorRevs());
    }
}
