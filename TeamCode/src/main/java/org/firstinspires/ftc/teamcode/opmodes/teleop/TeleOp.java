package org.firstinspires.ftc.teamcode.opmodes.teleop;

import com.pedropathing.ivy.Scheduler;
import com.pedropathing.math.Pose;

import org.firstinspires.ftc.teamcode.Phanuel;
import org.firstinspires.ftc.teamcode.mechanisms.Intake;
import org.firstinspires.ftc.teamcode.util.Config;

import dev.nextftc.robot.opmode.BulkReadHook;
import dev.nextftc.robot.opmode.NextOpMode;
import dev.nextftc.robot.opmode.NextTeleop;
import dev.nextftc.robot.triggers.CommandGamepad;

@NextTeleop(name = "TeleOp")
public class TeleOp extends NextOpMode {
    private final Phanuel robot;

    public TeleOp(Phanuel robot) {
        super(robot, BulkReadHook.INSTANCE);
        robot.pedro.follower().setPose(new Pose(0, 0, 0));
        this.robot = robot;
        Scheduler.reset();
    }

    @Override
    public void start() {
        CommandGamepad gp1 = new CommandGamepad(gamepad1);
        CommandGamepad gp2 = new CommandGamepad(gamepad2);
        robot.fieldCentricDrive(gp1).schedule();
        robot.getSmalllauncher().startShooter().schedule();
        gp2.leftBumper().onTrue(robot.getIntake().setSpeed(Intake.IntakeState.SHOOT));
        gp2.rightBumper().onTrue(robot.getIntake().setSpeed(Intake.IntakeState.INTAKE));
        gp2.rightBumper().onFalse(robot.getIntake().setSpeed(Intake.IntakeState.OFF));
        gp2.leftBumper().onFalse(robot.getIntake().setSpeed(Intake.IntakeState.OFF));
        gp2.b().onTrue(robot.getIntake().toggleArm());
    }
    @Override
    public void periodic() {
        telemetry.update();
    }
    @Override
    public void end() {
    }
}
