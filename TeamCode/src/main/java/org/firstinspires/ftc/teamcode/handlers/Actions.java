package org.firstinspires.ftc.teamcode.handlers;

import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.teamcode.module.IMUController;
import org.firstinspires.ftc.teamcode.module.Movement;
import org.firstinspires.ftc.teamcode.types.MovementParams;

public class Actions {
    private final Movement movement;
    private final IMUController imu;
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
        imu = new IMUController(hMap);
    }

    public void setup() {
        imu.setup();
    }

    public void moveByParams(MovementParams params) {
        if (fieldCentricMovementMode) {
            imu.update();
            params.getMoveVector().rotate(imu.getHeading());
        }
        movement.moveByParams(params);
    }

    public static float withDeathzone(float axis, float threshold) {
        return Math.abs(axis) < threshold ? 0 : axis;
    }

    public void brake() {
        movement.brake();
    }

}
