package org.firstinspires.ftc.teamcode.pedro;

import com.pedropathing.algorithm.Foresight;
import com.pedropathing.algorithm.ForesightConfig;
import com.pedropathing.controllers.Controller;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Matrix;
import com.pedropathing.math.Vector2D;
import com.pedropathing.revhub.drivetrains.MecanumConfig;
import com.pedropathing.revhub.localizers.PinpointConfig;
import com.pedropathing.revhub.localizers.PinpointLocalizer;
import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;

import dev.nextftc.v2.pedro.constants.NextMecanum;

public class Constants {
    public static MecanumConfig drivetrainConfig = new MecanumConfig(c -> {
        c.frontLeftName.set("LeftFront");
        c.frontRightName.set("RightFront");
        c.backLeftName.set("LeftBack");
        c.backRightName.set("RightBack");
        c.frontLeftDirection.set(DcMotorSimple.Direction.REVERSE);
        c.frontRightDirection.set(DcMotorSimple.Direction.FORWARD);
        c.backLeftDirection.set(DcMotorSimple.Direction.REVERSE);
        c.backRightDirection.set(DcMotorSimple.Direction.FORWARD);
    });
    public static PinpointConfig localizerConfig = new PinpointConfig(c -> {
        c.name.set("odo");
        c.podType.set(GoBildaPinpointDriver.GoBildaOdometryPods.goBILDA_4_BAR_POD);
        c.xPodOffset.set(-6.5439370079);
        c.yPodOffset.set(-0.6299212598);
        c.xPodDirection.set(GoBildaPinpointDriver.EncoderDirection.FORWARD);
        c.yPodDirection.set(GoBildaPinpointDriver.EncoderDirection.FORWARD);
        c.globalDistanceUnit.set(DistanceUnit.INCH);
        c.offsetUnits.set(DistanceUnit.INCH);
    });
    public static ForesightConfig foresightConfig = new ForesightConfig(
            c -> {
                Controller primaryTranslationalForward = Controller.proportional(0.42864571303743904);
                Controller secondaryTranslationalForward = Controller.proportional(0.15837313734293693);
                Controller primaryTranslationalLateral = Controller.proportional(0.8390840611649325);
                Controller secondaryTranslationalLateral = Controller.proportional(0.31001913986139956);

                c.forwardTranslational.set(Controller.piecewise(secondaryTranslationalForward).put(2.5, primaryTranslationalForward));
                c.strafeTranslational.set(Controller.piecewise(secondaryTranslationalLateral).put(2.5, primaryTranslationalLateral));

                c.coast.set(Controller.proportionalFeedforward(0.013817313614704266));
                c.brake.set(Controller.proportionalFeedforward(0.011744716572498625));

                c.headingFeedback.set(Controller.proportional(7.60364055712864));
                c.headingBrakeCoefficients.set(Vector2D.cartesian(0.05650260972229568, 0.008653697319879524));

                c.linearBrakeCoefficients.set(Matrix.diag(0.08293586693872056, 0.07467215980318054));
                c.quadraticBrakeCoefficients.set(Matrix.diag(0.0021550076565812677, 0.001955485714566534));

                c.maxAchievableForwardVelocity.set(75.1310128525928);
                c.maxAchievableStrafeVelocity.set(56.92825741827595);
                c.naturalForwardDeceleration.set(36.0290506427563);
                c.naturalStrafeDeceleration.set(66.78393070939916);
            }
    );

    public static Follower create(HardwareMap h) {
        return new Follower(
                new PinpointLocalizer(h, localizerConfig),
                new NextMecanum(h, drivetrainConfig),
                new Foresight(foresightConfig)
        );
    }
}