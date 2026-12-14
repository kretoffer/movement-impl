package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.handlers.Actions;
import org.firstinspires.ftc.teamcode.types.MovementParams;

@TeleOp(name = "MAIN TELEOP", group = "MAIN")
public class MainTeleOp extends LinearOpMode {
    private Actions actions;
    private void initialize() {
        this.actions = new Actions(hardwareMap);
    }

    private void manualMove() {
        float forward = -(float) Math.pow(Actions.withDeathzone(gamepad1.left_stick_y, 0.1f), 3);
        float strafe = (float) Math.pow(Actions.withDeathzone(gamepad1.left_stick_x, 0.1f), 3);
        float turn = (float) Math.pow(Actions.withDeathzone(gamepad1.right_stick_x, 0.1f), 3);
        actions.moveByParams(new MovementParams(forward, strafe, turn));
    }


    @Override
    public void runOpMode() throws InterruptedException {
        initialize();

        waitForStart();

        actions.setup();

        while (opModeIsActive()) {
            if (gamepad1.crossWasPressed()) {
                actions.switchFieldCentricMovementMode();
            }
            telemetry.addData("Movement mode: ", actions.getFieldCentricMovementMode() ? "Field centric" : "Robot centric");
            telemetry.update();
            manualMove();
        }

        actions.brake();
    }
}
