package org.firstinspires.ftc.teamcode;

import com.pedropathing.follower.ManualDrive;
import com.pedropathing.ivy.Command;

import org.firstinspires.ftc.teamcode.mechanisms.Intake;
import org.firstinspires.ftc.teamcode.mechanisms.Vision;
import org.firstinspires.ftc.teamcode.mechanisms.smallLauncher;
import org.firstinspires.ftc.teamcode.pedro.Constants;

import java.util.Set;

import dev.nextftc.robot.Mechanism;
import dev.nextftc.robot.NextRobot;
import dev.nextftc.robot.triggers.CommandGamepad;
import dev.nextftc.v2.pedro.PedroMechanism;

public class Phanuel implements NextRobot {
    public final PedroMechanism pedro = new PedroMechanism(Constants::create);
    private final smallLauncher smalllauncher = new smallLauncher();
    private final Intake intake = new Intake();
    private final Vision vision = new Vision();

    public Intake getIntake() {
        return intake;
    }

    public smallLauncher getSmalllauncher() {
        return smalllauncher;
    }

    public Vision getVision() {
        return vision;
    }

    public Command fieldCentricDrive(CommandGamepad gamepad) {
        return pedro.infinite(() -> ManualDrive.driveOrHold(
                pedro.follower(),
                ManualDrive.fieldCentric(
                        -gamepad.leftStickY().getValue(),
                        -gamepad.leftStickX().getValue(),
                        -gamepad.rightStickX().getValue(),
                        pedro.follower().pose().heading()
                )
        ));
    }

    @Override
    public Set<Mechanism> getMechanisms() {
        return Set.of(intake, smalllauncher, pedro, vision);
    }
}
