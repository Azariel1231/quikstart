package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.teamcode.pedro.April.AprilTagVision;
import org.firstinspires.ftc.vision.apriltag.AprilTagDetection;

@Autonomous
public class webcam extends OpMode {
    private final AprilTagVision aprilCam = new AprilTagVision();

    @Override
    public void init() {
        aprilCam.init(hardwareMap, telemetry);
    }

    @Override
    public void loop() {
        aprilCam.update();

        AprilTagDetection id20 = aprilCam.getTagBySpecificId(20);
        aprilCam.displayDetectionTelemetry(id20);

        AprilTagDetection id586 = aprilCam.getTagBySpecificId(586);
        aprilCam.displayDetectionTelemetry(id586);

        AprilTagDetection id234 = aprilCam.getTagBySpecificId(234);
        aprilCam.displayDetectionTelemetry(id234);
    }

    @Override
    public void stop() {
        aprilCam.stop();
    }
}