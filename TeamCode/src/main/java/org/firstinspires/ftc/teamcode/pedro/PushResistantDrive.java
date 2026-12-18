package org.firstinspires.ftc.teamcode.pedro;

import com.acmerobotics.dashboard.config.Config;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.pedropathing.utils.Angle;

/**
 * Field-centric TeleOp drive that resists pushes while driving.
 * <p>
 * The sticks move a target pose around the field; the follower holds that target every loop.
 * If the robot is pushed (while moving or stationary), the target is unaffected, so Pedro
 * drives back to where the driver wanted to go.
 */
@Config
public class PushResistantDrive {
    /** Stick deadband. */
    public static double DEADBAND = 0.05;
    /** Max target turn rate at full stick (rad/s). */
    public static double MAX_TURN_RATE = 4.0;
    /** Max distance the target may lead the robot (in). Prevents wind-up when blocked. */
    public static double MAX_TRANSLATION_LEAD = 30.0;
    /** Max angle the target heading may lead the robot (rad). */
    public static double MAX_HEADING_LEAD = Math.toRadians(60);

    private final Follower follower;
    private Pose target;
    private long lastNanos;

    public PushResistantDrive(Follower follower) {
        this.follower = follower;
    }

    /**
     * @param forward field +X input (-1..1)
     * @param strafe  field +Y input (-1..1)
     * @param turn    CCW turn input (-1..1)
     */
    public void update(double forward, double strafe, double turn) {
        Pose current = follower.pose();
        long now = System.nanoTime();

        if (target == null) {
            target = current;
            lastNanos = now;
            follower.hold(target);
            return;
        }

        double dt = Math.min((now - lastNanos) / 1e9, 0.1);
        lastNanos = now;

        forward = deadband(forward);
        strafe = deadband(strafe);
        turn = deadband(turn);

        double maxSpeed = Constants.foresightConfig.maxAchievableForwardVelocity.get();

        double x = target.x() + forward * maxSpeed * dt;
        double y = target.y() + strafe * maxSpeed * dt;
        double h = target.heading() + turn * MAX_TURN_RATE * dt;

        // Anti-windup: keep the target within a reasonable lead of the robot.
        double dx = x - current.x();
        double dy = y - current.y();
        double dist = Math.hypot(dx, dy);
        if (dist > MAX_TRANSLATION_LEAD) {
            double scale = MAX_TRANSLATION_LEAD / dist;
            x = current.x() + dx * scale;
            y = current.y() + dy * scale;
        }
        double dh = Angle.normalizeSigned(h - current.heading());
        if (Math.abs(dh) > MAX_HEADING_LEAD) {
            h = current.heading() + Math.signum(dh) * MAX_HEADING_LEAD;
        }

        target = new Pose(x, y, Angle.normalize(h));
        follower.hold(target);
    }

    private static double deadband(double v) {
        return Math.abs(v) < DEADBAND ? 0 : v;
    }
}
