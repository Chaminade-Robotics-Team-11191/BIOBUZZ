package org.firstinspires.ftc.teamcode.mechanisms;

import static dev.nextftc.units.Units.Rotations;
import static dev.nextftc.units.Units.RotationsPerMinute;

import com.pedropathing.ivy.Command;

import org.firstinspires.ftc.teamcode.util.Config;

import dev.nextftc.hardware.actuators.NextMotor;
import dev.nextftc.hardware.actuators.NextServo;
import dev.nextftc.robot.Mechanism;

public class smallLauncher implements Mechanism {
    private final NextMotor smallShooter = new NextMotor(Config.smallShooter);
    private final NextServo smallTurret = new NextServo(Config.smallTurret);
    public smallLauncher() {
        smallShooter.setAnglePerCount(Rotations.of(1.0 / 28.0));
        smallShooter.getVelocityConstants().setKS(Config.smallShooterkS);
        smallShooter.getVelocityConstants().setKV(Config.smallShooterkV);
        smallShooter.getVelocityConstants().setKP(Config.smallShooterkP);
    }
    public Command startShooter() {
        return instant(() -> smallShooter.setVelocitySetpoint(RotationsPerMinute.of(3400)));
    }
    public boolean isAtVelocity(){
        return Math.abs(smallShooter.getEncoderVelocity().into(RotationsPerMinute) - 3400) <= 25;
    }
    @Override
    public void periodic() {
    }
}
