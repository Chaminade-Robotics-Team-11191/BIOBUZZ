package org.firstinspires.ftc.teamcode.opmodes.teleop;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Servo;

@TeleOp(name = "main")
public class main extends OpMode {

    //private Follower follower;
    DcMotor intake, smallShooter, largeShooter;
    Servo leftArm, rightArm;

    @Override
    public void init() {
        //follower = Constants.create(hardwareMap);
        intake = hardwareMap.dcMotor.get("intake");
        smallShooter = hardwareMap.dcMotor.get("smallShooter");
        largeShooter = hardwareMap.dcMotor.get("largeShooter");
        leftArm = hardwareMap.servo.get("leftArm");
        rightArm = hardwareMap.servo.get("rightArm");

        intake.setDirection(DcMotorSimple.Direction.REVERSE);
    }

    @Override
    public void loop() {
        //follower.manual(
        //        -gamepad1.left_stick_y,
        //        gamepad1.left_stick_x,
        //        gamepad1.right_stick_x
        //);

        if (gamepad2.left_bumper) {
            intake.setPower(1);
        }
        else {
            intake.setPower(0);
        }
        if (gamepad2.dpadUpWasPressed()) {
            smallShooter.setPower(smallShooter.getPower() + 0.1);
        }
        if (gamepad2.dpadDownWasPressed()) {
            smallShooter.setPower(smallShooter.getPower() - 0.1);
        }
        largeShooter.setPower(gamepad2.left_trigger);
        //follower.update();
    }
}