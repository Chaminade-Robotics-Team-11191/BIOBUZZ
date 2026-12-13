package org.firstinspires.ftc.teamcode.mechanisms;

import com.pedropathing.ivy.Command;

import org.firstinspires.ftc.teamcode.util.Config;

import dev.nextftc.hardware.actuators.NextMotor;
import dev.nextftc.hardware.actuators.NextServo;
import dev.nextftc.robot.Mechanism;

public class Intake implements Mechanism {
    private final NextMotor intake = new NextMotor(Config.intake);
    private final NextMotor intake2 = new NextMotor(Config.intake2);
    private final NextServo leftArm = new NextServo(Config.leftArm);
    private final NextServo rightArm = new NextServo(Config.rightArm);
    private IntakeState intakeState;
    private final double collect = 1.0;
    private final double off = 0.0;
    private boolean armUp = true;
    public enum IntakeState {
        INTAKE,
        SHOOT,
        OFF
    }
    public Intake() {
        intakeState = IntakeState.OFF;
        intake.setDirection(NextMotor.Direction.REVERSE);
        intake2.setDirection(NextMotor.Direction.REVERSE);
    }
    private void setState(IntakeState intakeState) {
        this.intakeState = intakeState;
    }
    public Command setSpeed(IntakeState state) {
        return instant(() -> this.setState(state));
    }
    public Command toggleArm() {
        return instant(() -> {
            armUp = !armUp;
            if (armUp) {
                leftArm.setPosition(Config.leftArmUp);
                rightArm.setPosition(Config.rightArmUp);
            } else {
                leftArm.setPosition(Config.leftArmDown);
                rightArm.setPosition(Config.rightArmDown);
            }
        });
    }
    @Override
    public void periodic() {
        switch (intakeState) {
            case INTAKE:
                intake.setThrottle(collect);
                intake2.setThrottle(off);
                break;
            case SHOOT:
                intake.setThrottle(collect);
                intake2.setThrottle(collect);
                break;
            case OFF:
                intake.setThrottle(off);
                intake2.setThrottle(off);
                break;
        }
    }
}
