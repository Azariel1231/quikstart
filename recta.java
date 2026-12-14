package org.firstinspires.ftc.teamcode;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.teamcode.pedro.Constants;
import org.firstinspires.ftc.teamcode.pedro.linea;
///aqui se importa la clase java en este caso linea y en el otro esta Paths

@Autonomous(name = "Autonomo Pedro", group = "Pedro")
public class recta extends OpMode {

    private final PoseFactory poseFactory = PoseFactory.degrees();
    private Follower follower;
    private linea paths;//esta linea se cambia para nuevo codigo
    private final Pose startPose = poseFactory.of(56, 10.6, 90);

    @Override
    public void init() {
        paths = new linea();//esta linea se cambia para nuevo codigo
        follower = Constants.createFollower(hardwareMap);
        follower.setPose(startPose);
        follower.update();
    }

    @Override
    public void start() {
        follower.follow(paths.fullRoutine());
        ///de aqui se tiene que transformar en fullroutine del otro codigo pideselo a la IA porque es detallado
        //    public Path path1() {
        //        return Paths.line(start, point1).tangent();
        //    }
        //
        //    public Path fullRoutine() {
        //        return path1();
        //    }
        ///o añade esta linea en el otro codigo pero cada return añadele otro diferente como este codigo
        //
        // private Path withHeading(Path p, double startDeg, double endDeg) {
        //        double startRad = Math.toRadians(startDeg);
        //        double endRad = Math.toRadians(endDeg);
        //
        //        if (Math.abs(startDeg - endDeg) < 1e-6) {
        //            return p.heading(Interpolator.constant(startRad));
        //        }
        //        return p.heading(Interpolator.linear(startRad, endRad));
        //    }
        //    public Path path1() {
        //        return withHeading(line(start, point1), 90, 90);
        //    }
        //
        //    public Path penStroke() {
        //        Path p = curve(
        //                point1,
        //                penStrokeThrough1,
        //                penStrokeThrough2,
        //                penStrokeThrough3,
        //                penStrokeThrough4,
        //                penStrokeThrough5,
        //                penStrokeThrough6,
        //                penStrokeThrough7,
        //                penStroke
        //        );
        //        return withHeading(p, 90, -162.5741);
        //    }
        //
        //    public Path penStroke_2() {
        //        Path p = curve(
        //                penStroke,
        //                penStroke_2Through1,
        //                penStroke_2Through2,
        //                penStroke_2Through3,
        //                penStroke_2Through4,
        //                penStroke_2Through5,
        //                penStroke_2Through6,
        //                penStroke_2Through7,
        //                penStroke_2
        //        );
        //        return withHeading(p, -162.5741, -77.2524);
        //    }
        //
        //    public Path path4() {
        //        return withHeading(line(penStroke_2, point4), -77.2524, 90.3151);
        //    }
        //
        //    public Path path1_2() {
        //        return withHeading(line(path1Start, path1End), 90, 180);
        //    }
        //
        ///    public Path fullRoutine() {
        ///        return path(path1(), penStroke(), penStroke_2(), path4(), path1_2());
        ///    }
    }

    @Override
    public void loop() {



        follower.update();
        telemetry.addData("X", follower.pose().x());
        telemetry.addData("Y", follower.pose().y());
        telemetry.update();
    }
}