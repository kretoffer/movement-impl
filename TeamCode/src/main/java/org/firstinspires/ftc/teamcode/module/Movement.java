package org.firstinspires.ftc.teamcode.module;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.teamcode.types.MovementParams;

public class Movement {
    private final DcMotor leftTopMotor;
    private final DcMotor rightTopMotor;
    private final DcMotor leftBottomMotor;
    private final DcMotor rightBottomMotor;

    public Movement(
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

        leftTopMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        rightTopMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        leftBottomMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        rightBottomMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
    }

    public void moveByParams(MovementParams params) {
        double theta = params.getMoveVector().getTheta();
        double power = params.getMoveVector().getAbs();
        double turn = params.getTurnAbs();

        double forward = power * Math.cos(theta);
        double strafe = power * Math.sin(theta);

        double lt = forward + strafe + turn;
        double rt = forward - strafe - turn;
        double lb = forward - strafe + turn;
        double rb = forward + strafe - turn;

        double max = Math.max(1.0, Math.max(
                Math.max(Math.abs(lt), Math.abs(rt)),
                Math.max(Math.abs(lb), Math.abs(rb))));

        leftTopMotor.setPower(lt / max);
        rightTopMotor.setPower(rt / max);
        leftBottomMotor.setPower(lb / max);
        rightBottomMotor.setPower(rb / max);
    }

    public void brake() {
        leftTopMotor.setPower(0);
        rightTopMotor.setPower(0);
        leftBottomMotor.setPower(0);
        rightBottomMotor.setPower(0);
    }
}