package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;

public abstract class MovementController {
    protected final DcMotor leftTopMotor;
    protected final DcMotor rightTopMotor;
    protected final DcMotor leftBottomMotor;
    protected final DcMotor rightBottomMotor;

    MovementController(
            HardwareMap hardwareMap,
            String leftTopMotorName,
            String rightTopMotorName,
            String leftBottomMotorName,
            String rightBottomMotorName
        ) {
        leftTopMotor = hardwareMap.get(DcMotor.class, leftTopMotorName);
        rightTopMotor = hardwareMap.get(DcMotor.class, rightTopMotorName);
        leftBottomMotor = hardwareMap.get(DcMotor.class, leftBottomMotorName);
        rightBottomMotor = hardwareMap.get(DcMotor.class, rightBottomMotorName);

        leftTopMotor.setDirection(DcMotor.Direction.FORWARD);
        rightTopMotor.setDirection(DcMotor.Direction.REVERSE);
        leftBottomMotor.setDirection(DcMotor.Direction.FORWARD);
        rightBottomMotor.setDirection(DcMotor.Direction.REVERSE);
    }

    public void move(float left_stick_y, float right_stick_x, float left_stick_x) {}
}
