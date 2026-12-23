package org.firstinspires.ftc.teamcode.pedro;

import com.pedropathing.api.Paths;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;

public class linea {

    private final PoseFactory poseFactory = PoseFactory.degrees();

    // Expuesto como público para que recta.java use exactamente la misma pose inicial
    //aqui son las poses osea la x y Y de donde esta el robot
    public final Pose start = poseFactory.of(55, 8, 90);
    private final Pose point1 = poseFactory.of(55, 9, 90);

    public Path path1() {
        return Paths.line(start, point1).tangent();
    }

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
    public Path fullRoutine() {
        return path1();
    }
}