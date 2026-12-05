package org.firstinspires.ftc.teamcode.TeleOp;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Servo;

@TeleOp(name = "main")
public class main extends LinearOpMode {
    DcMotor LeftFront, RightFront, LeftBack, RightBack, Intake, smallShooter, bigShooter;
    Servo arm;
    @Override
    public void runOpMode() throws InterruptedException {
        LeftFront = hardwareMap.dcMotor.get("LeftFront");
        LeftBack = hardwareMap.dcMotor.get("LeftBack");
        RightFront = hardwareMap.dcMotor.get("RightFront");
        RightBack = hardwareMap.dcMotor.get("RightBack");
        Intake = hardwareMap.dcMotor.get("Intake");
        smallShooter = hardwareMap.dcMotor.get("smallShooter");
        bigShooter = hardwareMap.dcMotor.get("bigShooter");
        arm = hardwareMap.servo.get("arm");

        RightFront.setDirection(DcMotorSimple.Direction.REVERSE);
        RightBack.setDirection(DcMotorSimple.Direction.REVERSE);
        Intake.setDirection(DcMotorSimple.Direction.REVERSE);
        smallShooter.setDirection(DcMotorSimple.Direction.REVERSE);
        waitForStart();

        if (isStopRequested()) return;

        while (opModeIsActive()) {
            double y = -gamepad1.left_stick_y;
            double x = gamepad1.left_stick_x * 1.1;
            double rx = gamepad1.right_stick_x;

            double denominator = Math.max(Math.abs(y) + Math.abs(x) + Math.abs(rx), 1);
            double frontLeftPower = (y + x + rx) / denominator;
            double backLeftPower = (y - x + rx) / denominator;
            double frontRightPower = (y - x - rx) / denominator;
            double backRightPower = (y + x - rx) / denominator;

            LeftFront.setPower(frontLeftPower);
            LeftBack.setPower(backLeftPower);
            RightFront.setPower(frontRightPower);
            RightBack.setPower(backRightPower);

            if (gamepad2.left_bumper) {
                Intake.setPower(1);
            }
            else {
                Intake.setPower(0);
            }
            smallShooter.setPower(gamepad2.right_trigger);
            bigShooter.setPower(gamepad2.left_trigger);
        }
    }
}
