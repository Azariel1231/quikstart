package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.ServoControllerEx;

@TeleOp
public class Teleop extends LinearOpMode{
    //definir variables
    public DcMotorEx motorD;
    public DcMotorEx motorDA;
    public DcMotorEx motori;
    public DcMotorEx motorIA;
    public DcMotorEx indexer;
    public DcMotorEx indexer1;
    public DcMotorEx Expulsador;

    @Override
    public void runOpMode() {
        motorD = hardwareMap.get(DcMotorEx.class, "motor-D");
        motorDA = hardwareMap.get(DcMotorEx.class, "motor-DA");

        motori = hardwareMap.get(DcMotorEx.class, "motor-i");
        motorIA = hardwareMap.get(DcMotorEx.class, "motor-iA");
        motori.setDirection(DcMotorSimple.Direction.REVERSE);
        motorIA.setDirection(DcMotorSimple.Direction.REVERSE);

        indexer = hardwareMap.get(DcMotorEx.class, "indexer");
        indexer1 = hardwareMap.get(DcMotorEx.class, "indexer1");
        indexer.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);

        Expulsador = hardwareMap.get(DcMotorEx.class, "Expulsador");
        Expulsador.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);

        waitForStart();

        while (opModeIsActive()) {

            // 3. Leer valores de los joysticks (invertir Y porque el eje está al revés)
            double y = gamepad1.left_stick_y; // Adelante/Atrás
            double x = -gamepad1.left_stick_x; // Strafe (Lateral)
            double rx = -gamepad1.right_stick_x; // Giro
            // 4. Ecuaciones cinemáticas para Mecanum
            double denominator = Math.max(Math.abs(y) + Math.abs(x) + Math.abs(rx), 1.3);
            double motoriPower = (y + x + rx) / denominator;
            double motoriAPower = (y - x + rx) / denominator;
            double motorDPower = (y - x - rx) / denominator;
            double motorDAPower = (y + x - rx) / denominator;

            // 5. Aplicar potencia
            motorD.setPower(motorDPower);
            motorDA.setPower(motorDAPower);
            motori.setPower(motoriPower);
            motorIA.setPower(motoriAPower);

            if (gamepad2.left_bumper) {
                indexer.setPower(0.4);
                indexer1.setPower(5);
            } else if (gamepad2.left_trigger == 0) {
                indexer.setVelocity(-500);
                indexer1.setPower(-500);
            } else {
                indexer.setPower(0);
                indexer1.setPower(0);
            }
            if (gamepad2.right_bumper) {
                indexer1.setPower(1);
            } else {
                indexer1.setPower(0);
            }
            if (gamepad2.a) {
                Expulsador.setVelocity(1000);
            } else if (gamepad2.y){
                Expulsador.setVelocity(-2500);
            }else {
                Expulsador.setVelocity(0);
            }
        }
    }
}
