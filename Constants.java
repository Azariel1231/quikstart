package org.firstinspires.ftc.teamcode.pedro;

import com.pedropathing.algorithm.Foresight;
import com.pedropathing.algorithm.ForesightConfig;
import com.pedropathing.controllers.Controller;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Matrix;
import com.pedropathing.math.Vector2D;
import com.pedropathing.revhub.drivetrains.Mecanum;
import com.pedropathing.revhub.drivetrains.MecanumConfig;
import com.pedropathing.revhub.localizers.PinpointConfig;
import com.pedropathing.revhub.localizers.PinpointLocalizer;
import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;

//el codigo mas importante del autonomo
public class Constants {
    public static MecanumConfig drivetrainConfig = new MecanumConfig(c -> {
        c.frontLeftName.set("motor-i");
        c.frontRightName.set("motor-D");
        c.backLeftName.set("motor-iA");
        c.backRightName.set("motor-DA");
        c.frontLeftDirection.set(DcMotorSimple.Direction.FORWARD);
        c.frontRightDirection.set(DcMotorSimple.Direction.REVERSE);
        c.backLeftDirection.set(DcMotorSimple.Direction.FORWARD);
        c.backRightDirection.set(DcMotorSimple.Direction.REVERSE);
    });

    public static PinpointConfig localizerConfig = new PinpointConfig(c -> {
        c.name.set("odometro"); // Cambia esto al nombre exacto en tu Robot Configuration
        // Borra "..." y usa GoBildaOdometryPods.<TU_POD>
        c.podType.set(GoBildaPinpointDriver.GoBildaOdometryPods.goBILDA_4_BAR_POD); // Ejemplo: elige el tuyo con Ctrl + Espacio
        c.xPodOffset.set(0.0);
        c.yPodOffset.set(0.0);
        // Borra "..." y usa EncoderDirection.FORWARD o EncoderDirection.REVERSE
        c.xPodDirection.set(GoBildaPinpointDriver.EncoderDirection.FORWARD);
        c.yPodDirection.set(GoBildaPinpointDriver.EncoderDirection.FORWARD);
        c.globalDistanceUnit.set(DistanceUnit.INCH);
        c.offsetUnits.set(DistanceUnit.INCH);
    });
    public static ForesightConfig algorithmConfig = new ForesightConfig(c -> {
        c.translationalConstraint.set(0.8);
        c.headingConstraint.set(0.8);
        c.headingDeviationTolerance.set(0.05);
        c.brakeAtEnd.set(true);

        c.naturalForwardDeceleration.set(40.0);
        c.naturalStrafeDeceleration.set(40.0);

        // Velocidades máximas alcanzables iniciales (unidades/s, > 0)
        c.maxAchievableForwardVelocity.set(50.0);
        c.maxAchievableStrafeVelocity.set(50.0);

        // Controladores requeridos
        c.forwardTranslational.set(Controller.proportional(0.1));
        c.strafeTranslational.set(Controller.proportional(0.1));
        c.headingFeedback.set(Controller.proportional(0.1));
        c.brake.set(Controller.proportional(0.1));
        c.coast.set(Controller.zero);

        // Coeficientes de frenado (ajusta según el constructor de Matrix y Vector2D en tu versión)
        c.linearBrakeCoefficients.set(Matrix.zero(2));
        c.quadraticBrakeCoefficients.set(Matrix.zero(2));
        c.headingBrakeCoefficients.set(Vector2D.zero());
    });
    public static Follower createFollower(HardwareMap hardwareMap) {
        Mecanum drivetrain = new Mecanum(hardwareMap, drivetrainConfig);
        PinpointLocalizer localizer = new PinpointLocalizer(hardwareMap, localizerConfig);

        // Escribe "new Foresight" y presiona Ctrl + Espacio para confirmar el nombre exacto de la clase (ej. Foresight o ForesightAlgorithm)
        return new Follower(localizer, drivetrain, new Foresight(algorithmConfig));
    }
}