package org.firstinspires.ftc.teamcode.opmodes.teleop;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Servo;

@TeleOp(name = "TraditionalTeleOp")
public class TraditionalTeleOp extends OpMode {
    DcMotor LeftFront, RightFront, LeftBack, RightBack, intake, smallShooter, largeShooter, intake2;
    Servo leftArm, rightArm, smallTurret, largeTurret;
    @Override
    public void init() {
        LeftFront = hardwareMap.dcMotor.get("LeftFront");
        LeftBack = hardwareMap.dcMotor.get("LeftBack");
        RightFront = hardwareMap.dcMotor.get("RightFront");
        RightBack = hardwareMap.dcMotor.get("RightBack");
        intake = hardwareMap.dcMotor.get("intake");
        smallShooter = hardwareMap.dcMotor.get("smallShooter");
        largeShooter = hardwareMap.dcMotor.get("largeShooter");
        leftArm = hardwareMap.servo.get("leftArm");
        rightArm = hardwareMap.servo.get("rightArm");
        smallTurret = hardwareMap.servo.get("smallTurret");
        largeTurret = hardwareMap.servo.get("largeTurret");
        intake2 = hardwareMap.dcMotor.get("intake2");

        LeftBack.setDirection(DcMotorSimple.Direction.REVERSE);
        LeftFront.setDirection(DcMotorSimple.Direction.REVERSE);
        intake.setDirection(DcMotorSimple.Direction.REVERSE);
        intake2.setDirection(DcMotorSimple.Direction.REVERSE);
        smallShooter.setDirection(DcMotorSimple.Direction.REVERSE);
    }

    @Override
    public void loop() {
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
            intake.setPower(1);
            intake2.setPower(1);
        }
        else {
            intake.setPower(0);
            intake2.setPower(0);
        }
        if (gamepad2.dpadUpWasPressed()) {
            leftArm.setPosition(0.4);
            rightArm.setPosition(0.6);
        }
        else if (gamepad2.dpadDownWasPressed()) {
            leftArm.setPosition(0.95);
            rightArm.setPosition(0.05);
        }
        smallShooter.setPower(0.6);
        largeShooter.setPower(gamepad2.left_trigger);
        telemetry.update();
    }
}