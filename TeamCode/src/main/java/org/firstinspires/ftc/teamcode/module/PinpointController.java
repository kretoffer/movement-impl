package org.firstinspires.ftc.teamcode.module;

import com.acmerobotics.dashboard.config.Config;
import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Pose2D;

public class PinpointController {
    @Config
    public static class PinpointConfig {
        public static float xOffset = 0;
        public static float yOffset = 0;
    }
    GoBildaPinpointDriver pinpoint;

    public PinpointController(HardwareMap hardwareMap) {
        pinpoint = hardwareMap.get(GoBildaPinpointDriver.class, "pinpoint");
        pinpoint.setOffsets(PinpointConfig.xOffset, PinpointConfig.yOffset, DistanceUnit.MM);
    }

    public void setup() {
        pinpoint.resetPosAndIMU();
        update();
    }

    public void update() {
        pinpoint.update();
    }

    public Pose2D getPose() {
        return pinpoint.getPosition();
    }

    public void log(Telemetry telemetry) {
        Pose2D pos = pinpoint.getPosition();
        telemetry.addData("X (mm) ", pos.getX(DistanceUnit.MM));
        telemetry.addData("Y (mm) ", pos.getY(DistanceUnit.MM));
        telemetry.addData("Angle ", pos.getHeading(AngleUnit.DEGREES));
    }
}
