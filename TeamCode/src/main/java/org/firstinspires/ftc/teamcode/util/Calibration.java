package org.firstinspires.ftc.teamcode.util;

import static dev.nextftc.units.Units.Rotations;
import static dev.nextftc.units.Units.RotationsPerMinute;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.PhanuelRobot;

import dev.nextftc.hardware.actuators.NextMotor;
import dev.nextftc.robot.opmode.NextOpMode;
import dev.nextftc.robot.opmode.NextTeleop;

@com.acmerobotics.dashboard.config.Config
@NextTeleop(name = "Calibration")
public class Calibration extends NextOpMode {
    public static double kP = 0.001;
    public static double kV = 0.00016199;
    public static double kS = 0.03;

    private static final NextMotor smallShooter = new NextMotor(Config.smallShooter);
    private final Telemetry dashTelemetry;

    public Calibration(PhanuelRobot robot) {
        super(robot);
        smallShooter.setAnglePerCount(Rotations.of(1.0 / 28.0));
        smallShooter.getVelocityConstants().setKP(kP);
        smallShooter.getVelocityConstants().setKS(kS);
        smallShooter.getVelocityConstants().setKV(kV);
        dashTelemetry = new MultipleTelemetry(telemetry, FtcDashboard.getInstance().getTelemetry());
    }

    @Override
    public void start() {
        smallShooter.setVelocitySetpoint(RotationsPerMinute.of(3600));
    }

    @Override
    public void periodic() {
        smallShooter.getVelocityConstants().setKP(kP);
        smallShooter.getVelocityConstants().setKS(kS);
        smallShooter.getVelocityConstants().setKV(kV);

        dashTelemetry.addData("Target RPM", 3600.0);
        dashTelemetry.addData("Current RPM", smallShooter.getEncoderVelocity().into(RotationsPerMinute));
        dashTelemetry.addData("Power", smallShooter.getThrottle());
        dashTelemetry.update();
    }

    @Override
    public void end() {
        smallShooter.setThrottle(0.0);
    }
}
