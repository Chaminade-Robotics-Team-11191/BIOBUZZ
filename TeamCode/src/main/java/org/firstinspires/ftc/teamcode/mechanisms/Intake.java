package org.firstinspires.ftc.teamcode.mechanisms;

import static dev.nextftc.units.Units.Rotations;
import static dev.nextftc.units.Units.RotationsPerMinute;

import com.pedropathing.ivy.Command;

import org.firstinspires.ftc.teamcode.util.Config;

import dev.nextftc.hardware.actuators.NextMotor;
import dev.nextftc.hardware.actuators.NextServo;
import dev.nextftc.robot.Mechanism;

public class Intake implements Mechanism {
    private final NextMotor intake = new NextMotor(Config.hardware.ExpansionHub.motors[0]);
    private final NextServo leftArm = new NextServo(Config.hardware.ControlHub.servos[0]);
    private final NextServo rightArm = new NextServo(Config.hardware.ControlHub.servos[1]);
    private final NextServo gateServo = new NextServo(Config.hardware.ControlHub.servos[4]);
    private IntakeState intakeState;
    private boolean armUp = true;
    public enum IntakeState {
        INTAKE,
        SHOOT,
        OFF
    }
    public Intake() {
        intakeState = IntakeState.OFF;
        intake.setDirection(NextMotor.Direction.REVERSE);
        intake.setAnglePerCount(Rotations.of(Config.intake.rotationsPerCount));
        applyGains();
    }

    private void applyGains() {
        Config.Gains.gains gains = Config.gains.intake;
        intake.getVelocityConstants()
                .withP(gains.kP).withI(gains.kI).withD(gains.kD)
                .withS(gains.kS).withV(gains.kV).withA(gains.kA);
    }
    public void setArmUp(boolean up) {
        armUp = up;
        Config.Intake.ArmPositions.ArmPose pos = armUp ? Config.intake.armPositions.up : Config.intake.armPositions.down;
        leftArm.setPosition(pos.leftArm);
        rightArm.setPosition(pos.rightArm);
    }

    public void setGateOpen(boolean open) {
        gateServo.setPosition(open ? Config.intake.gatePositions.open : Config.intake.gatePositions.closed);
    }

    public void setIntakeState(IntakeState state) {
        this.intakeState = state;
    }

    public Command setSpeed(IntakeState state) {
        return instant(() -> setIntakeState(state));
    }
    public Command toggleArm() {
        return instant(() -> setArmUp(!armUp));
    }

    @Override
    public void periodic() {
        applyGains();
        switch (intakeState) {
            case INTAKE:
                intake.setVelocitySetpoint(RotationsPerMinute.of(Config.intake.targetRPM));
                setGateOpen(false);
                break;
            case SHOOT:
                intake.setVelocitySetpoint(RotationsPerMinute.of(Config.intake.targetRPM));
                setGateOpen(true);
                break;
            case OFF:
                intake.setVelocitySetpoint(RotationsPerMinute.of(Config.intake.offRPM));
                setGateOpen(false);
                break;
        }
    }
}
