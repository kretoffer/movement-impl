package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@TeleOp(name = "Robot Centric Movement")
public class RobotCentricMovement extends LinearOpMode {

    @Override
    public void runOpMode() throws InterruptedException {

        MovementController movementController = new RobotCentricMovementController(
                hardwareMap,
                "leftTopMotor",
                "rightTopMotor",
                "leftBottomMotor",
                "rightBottomMotor"
        );

        waitForStart();

        while (opModeIsActive()) {
            movementController.move(gamepad1.left_stick_y, gamepad1.right_stick_x, gamepad1.left_stick_x);
        }
    }
}
