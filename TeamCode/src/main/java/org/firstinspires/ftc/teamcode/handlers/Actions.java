package org.firstinspires.ftc.teamcode.handlers;

import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.teamcode.module.Movement;
import org.firstinspires.ftc.teamcode.module.PinpointController;
import org.firstinspires.ftc.teamcode.types.MovementParams;

public class Actions {
    private final Movement movement;
    private final PinpointController pinpoint;
    private boolean fieldCentricMovementMode = false;

    public boolean getFieldCentricMovementMode() {
        return fieldCentricMovementMode;
    }

    public void switchFieldCentricMovementMode() {
        fieldCentricMovementMode = !fieldCentricMovementMode;
    }

    public Actions(HardwareMap hMap) {
        this.movement = new Movement(
                hMap,
                "leftTopMotor",
                "rightTopMotor",
                "leftBottomMotor",
                "rightBottomMotor"
        );
        pinpoint = new PinpointController(hMap);
    }

    public void setup() {
        pinpoint.setup();
    }

    public void update() {
        pinpoint.update();
    }

    public void moveByParams(MovementParams params) {
        if (fieldCentricMovementMode) {
            params.getMoveVector().rotate(pinpoint.getPose().getHeading(AngleUnit.RADIANS));
        }
        movement.moveByParams(params);
    }

    public static float withDeathzone(float axis, float threshold) {
        return Math.abs(axis) < threshold ? 0 : axis;
    }

    public void brake() {
        movement.brake();
    }

    public void log(Telemetry telemetry) {
        pinpoint.log(telemetry);
    }

}
