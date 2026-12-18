package org.firstinspires.ftc.teamcode;

import com.pedropathing.ivy.Command;

import org.firstinspires.ftc.teamcode.mechanisms.Intake;
import org.firstinspires.ftc.teamcode.mechanisms.smallLauncher;
import org.firstinspires.ftc.teamcode.pedro.Constants;
import org.firstinspires.ftc.teamcode.pedro.PushResistantDrive;

import java.util.Set;

import dev.nextftc.robot.Mechanism;
import dev.nextftc.robot.NextRobot;
import dev.nextftc.robot.triggers.CommandGamepad;
import dev.nextftc.v2.pedro.PedroMechanism;

public class PhanuelRobot implements NextRobot {
    public final PedroMechanism pedro = new PedroMechanism(Constants::create);
    private final smallLauncher smalllauncher = new smallLauncher();
    private final Intake intake = new Intake();

    public Intake getIntake() {
        return intake;
    }

    public smallLauncher getSmalllauncher() {
        return smalllauncher;
    }

    public Command fieldCentricDrive(CommandGamepad gamepad) {
        // New instance per command so the target pose resets each time TeleOp starts.
        PushResistantDrive drive = new PushResistantDrive(pedro.follower());
        return pedro.infinite(() -> drive.update(
                -gamepad.leftStickY().getValue(),
                -gamepad.leftStickX().getValue(),
                -gamepad.rightStickX().getValue()
        ));
    }

    @Override
    public Set<Mechanism> getMechanisms() {
        return Set.of(intake, smalllauncher, pedro);
    }
}
