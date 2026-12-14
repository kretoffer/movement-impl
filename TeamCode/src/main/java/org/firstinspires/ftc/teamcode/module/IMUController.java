package org.firstinspires.ftc.teamcode.module;

import com.acmerobotics.dashboard.config.Config;
import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.IMU;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.YawPitchRollAngles;

public class IMUController {

    @Config
    public static class IMUConfig {
        public static RevHubOrientationOnRobot.LogoFacingDirection
                logoFacingDirection = RevHubOrientationOnRobot.LogoFacingDirection.RIGHT;
        public static RevHubOrientationOnRobot.UsbFacingDirection
                usbFacingDirection = RevHubOrientationOnRobot.UsbFacingDirection.UP;
    }
    private final IMU imu;
    private double heading;

    public IMUController(HardwareMap hMap) {
        imu = hMap.get(IMU.class, "imu");

        imu.initialize(new IMU.Parameters(new RevHubOrientationOnRobot(
                IMUConfig.logoFacingDirection,
                IMUConfig.usbFacingDirection
        )));
    }

    public void update() {
        YawPitchRollAngles orientation = imu.getRobotYawPitchRollAngles();
        heading = orientation.getYaw(AngleUnit.RADIANS);
    }

    public double getHeading() {
        return heading;
    }

    public void setup() {
        imu.resetYaw();
        update();
    }
}
