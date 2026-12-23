package org.firstinspires.ftc.teamcode.pedro;

import static com.pedropathing.api.Paths.curve;
import static com.pedropathing.api.Paths.line;
import static com.pedropathing.api.Paths.path;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
///aqui se importa la clase java en este caso linea y en el otro esta Paths
import com.pedropathing.paths.interpolator.Interpolator;

public class Paths {

    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(56, 10.6, 90);
    private final Pose point1 = poseFactory.of(56, 22, 90);
    private final Pose penStroke = poseFactory.of(99.05, 37.2864, -162.5741);
    private final Pose penStrokeThrough1 = poseFactory.of(55.5565, 30.2857, 0);
    private final Pose penStrokeThrough2 = poseFactory.of(56.5189, 37.2864, 0);
    private final Pose penStrokeThrough3 = poseFactory.of(64.6525, 38.1993, 0);
    private final Pose penStrokeThrough4 = poseFactory.of(72.9501, 38.1993, 0);
    private final Pose penStrokeThrough5 = poseFactory.of(80.7919, 37.3612, 0);
    private final Pose penStrokeThrough6 = poseFactory.of(85.6305, 33.6348, 0);
    private final Pose penStrokeThrough7 = poseFactory.of(93.8011, 33.4068, 0);
    private final Pose penStroke_2 = poseFactory.of(56.1435, 9.8993, -77.2524);
    private final Pose penStroke_2Through1 = poseFactory.of(137.4744, 38.697, 0);
    private final Pose penStroke_2Through2 = poseFactory.of(128.2629, 76.7862, 0);
    private final Pose penStroke_2Through3 = poseFactory.of(112.2526, 110.3186, 0);
    private final Pose penStroke_2Through4 = poseFactory.of(69.918, 115.3234, 0);
    private final Pose penStroke_2Through5 = poseFactory.of(28.5702, 111.865, 0);
    private final Pose penStroke_2Through6 = poseFactory.of(16.0225, 71.484, 0);
    private final Pose penStroke_2Through7 = poseFactory.of(26.9249, 31.8318, 0);
    private final Pose point4 = poseFactory.of(56.0718, 22.9496, 90.3151);
    private final Pose path1Start = poseFactory.of(56.0718, 22.9496, 90);
    private final Pose path1End = poseFactory.of(26.8424, 43.9326, 180);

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

    private Path withHeading(Path p, double startDeg, double endDeg) {
        double startRad = Math.toRadians(startDeg);
        double endRad = Math.toRadians(endDeg);

        if (Math.abs(startDeg - endDeg) < 1e-6) {
            return p.heading(Interpolator.constant(startRad));
        }
        return p.heading(Interpolator.linear(startRad, endRad));
    }
    public Path path1() {
        return withHeading(line(start, point1), 90, 90);
    }

    public Path penStroke() {
        Path p = curve(
                point1,
                penStrokeThrough1,
                penStrokeThrough2,
                penStrokeThrough3,
                penStrokeThrough4,
                penStrokeThrough5,
                penStrokeThrough6,
                penStrokeThrough7,
                penStroke
        );
        return withHeading(p, 90, -162.5741);
    }

    public Path penStroke_2() {
        Path p = curve(
                penStroke,
                penStroke_2Through1,
                penStroke_2Through2,
                penStroke_2Through3,
                penStroke_2Through4,
                penStroke_2Through5,
                penStroke_2Through6,
                penStroke_2Through7,
                penStroke_2
        );
        return withHeading(p, -162.5741, -77.2524);
    }

    public Path path4() {
        return withHeading(line(penStroke_2, point4), -77.2524, 90.3151);
    }

    public Path path1_2() {
        return withHeading(line(path1Start, path1End), 90, 180);
    }

    public Path fullRoutine() {
        return path(path1(), penStroke(), penStroke_2(), path4(), path1_2());
    }
}