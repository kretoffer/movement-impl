package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.hardware.HardwareMap;

public class RobotCentricMovementController extends MovementController{
    public RobotCentricMovementController(HardwareMap hardwareMap, String leftTopMotorName, String rightTopMotorName, String leftBottomMotorName, String rightBottomMotorName) {
        super(hardwareMap, leftTopMotorName, rightTopMotorName, leftBottomMotorName, rightBottomMotorName);
    }

    @Override
    public void move(float left_stick_y, float right_stick_x, float left_stick_x) {
        float speed = -left_stick_y;
        float turn = right_stick_x;
        float strafe = left_stick_x;

        leftTopMotor.setPower(speed+turn+strafe);
        rightTopMotor.setPower(speed-turn-strafe);
        leftBottomMotor.setPower(speed+turn-strafe);
        rightBottomMotor.setPower(speed-turn+strafe);
    }
}
