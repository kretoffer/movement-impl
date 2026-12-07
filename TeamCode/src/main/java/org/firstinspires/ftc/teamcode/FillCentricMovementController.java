package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.hardware.HardwareMap;

public class FillCentricMovementController extends MovementController{
    FillCentricMovementController(HardwareMap hardwareMap, String leftTopMotorName, String rightTopMotorName, String leftBottomMotorName, String rightBottomMotorName) {
        super(hardwareMap, leftTopMotorName, rightTopMotorName, leftBottomMotorName, rightBottomMotorName);
    }

    public void move(float left_stick_y, float right_stick_x, float left_stick_x, double headingRad) {
        float fieldSpeed = -left_stick_y;
        float fieldStrafe = left_stick_x;
        float turn = right_stick_x;

        double cos = Math.cos(headingRad);
        double sin = Math.sin(headingRad);

        double robotSpeed  = fieldSpeed  * cos - fieldStrafe * sin;
        double robotStrafe = fieldSpeed  * sin + fieldStrafe * cos;

        leftTopMotor.setPower(robotSpeed + turn + robotStrafe);
        rightTopMotor.setPower(robotSpeed - turn - robotStrafe);
        leftBottomMotor.setPower(robotSpeed + turn - robotStrafe);
        rightBottomMotor.setPower(robotSpeed - turn + robotStrafe);
    }
}
