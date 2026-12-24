package org.firstinspires.ftc.teamcode.Mechanisms;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class MotorTest {
    private DcMotor motor; // Test Motor
    private double ticksPerRev;

    public void init(HardwareMap hwm) {
        motor = hwm.get(DcMotor.class, "motor");
        motor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        ticksPerRev = motor.getMotorType().getTicksPerRev();
        motor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
    }

    public void setMotorSpeed(double speed) {
        motor.setPower(speed);  //Range from -1.0 to 1.0
    }

    public double getMotorRevs() {
        return motor.getCurrentPosition() / ticksPerRev * 5; // multiply by gear ratio
    }

    public void zeroPowerBehavior(DcMotor.ZeroPowerBehavior zeroPowerBehavior) {
        motor.setZeroPowerBehavior(zeroPowerBehavior);
    }
}
