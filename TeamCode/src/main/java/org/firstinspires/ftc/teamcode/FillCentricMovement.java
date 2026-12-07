package org.firstinspires.ftc.teamcode;

import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.IMU;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.AxesOrder;
import org.firstinspires.ftc.robotcore.external.navigation.AxesReference;
import org.firstinspires.ftc.robotcore.external.navigation.Orientation;
import org.firstinspires.ftc.robotcore.external.navigation.YawPitchRollAngles;

@TeleOp(name = "Fill Centric Movement")
public class FillCentricMovement extends LinearOpMode {

    @Override
    public void runOpMode() throws InterruptedException {

        FillCentricMovementController movementController = new FillCentricMovementController(
                hardwareMap,
                "leftTopMotor",
                "rightTopMotor",
                "leftBottomMotor",
                "rightBottomMotor"
        );

        IMU imu = hardwareMap.get(IMU.class, "imu");

        Orientation hubRotation = new Orientation(
                AxesReference.INTRINSIC,
                AxesOrder.ZYX,
                AngleUnit.DEGREES,
                -90,
                90,
                135,
                0
        );
        RevHubOrientationOnRobot orientationOnRobot = new RevHubOrientationOnRobot(hubRotation);
        imu.initialize(new IMU.Parameters(orientationOnRobot));

        imu.resetYaw();




        waitForStart();

        while (opModeIsActive()) {
            YawPitchRollAngles orientation = imu.getRobotYawPitchRollAngles();
            double heading = orientation.getYaw(AngleUnit.RADIANS);
            movementController.move(gamepad1.left_stick_y, gamepad1.right_stick_x, gamepad1.left_stick_x, heading);
        }
    }
}
