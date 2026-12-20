package org.firstinspires.ftc.teamcode.mechanisms;

import static dev.nextftc.units.Units.Rotations;
import static dev.nextftc.units.Units.RotationsPerMinute;

import com.pedropathing.ivy.Command;

import org.firstinspires.ftc.teamcode.util.Config;

import dev.nextftc.hardware.actuators.NextMotor;
import dev.nextftc.hardware.actuators.NextServo;
import dev.nextftc.robot.Mechanism;

public class smallLauncher implements Mechanism {
    private final NextMotor smallShooter = new NextMotor(Config.hardware.ExpansionHub.motors[1]);
    private final NextServo smallTurret = new NextServo(Config.hardware.ControlHub.servos[2]);

    public smallLauncher() {
        smallShooter.setAnglePerCount(Rotations.of(Config.smallShooter.rotationsPerCount));
        applyGains();
    }

    private void applyGains() {
        Config.Gains.gains gains = Config.gains.smallShooter;
        smallShooter.getVelocityConstants()
                .withP(gains.kP).withI(gains.kI).withD(gains.kD)
                .withS(gains.kS).withV(gains.kV).withA(gains.kA);
    }

    public void setTargetVelocity(double rpm) {
        smallShooter.setVelocitySetpoint(RotationsPerMinute.of(rpm));
    }

    public Command startShooter() {
        return instant(() -> setTargetVelocity(Config.smallShooter.targetRpm));
    }

    @Override
    public void periodic() {
        applyGains();
    }
}
