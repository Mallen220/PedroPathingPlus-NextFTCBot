/* ============================================================= *
 *        Pedro Pathing Plus Visualizer — Auto-Generated         *
 *                                                               *
 *  Version: 1.7.4.                                              *
 *  Copyright (c) 2026 Matthew Allen                             *
 *                                                               *
 *  THIS FILE IS AUTO-GENERATED — DO NOT EDIT MANUALLY.          *
 *  Changes will be overwritten when regenerated.                *
 * ============================================================= */

package org.firstinspires.ftc.teamcode.Commands.AutoCommands;

import com.pedropathing.follower.Follower;
import com.pedropathing.geometry.BezierCurve;
import com.pedropathing.geometry.BezierLine;
import com.pedropathing.geometry.Pose;
import com.pedropathing.paths.PathChain;
import com.qualcomm.robotcore.hardware.HardwareMap;
import dev.nextftc.core.commands.Command;
import dev.nextftc.core.commands.delays.Delay;
import dev.nextftc.core.commands.utility.InstantCommand;
import dev.nextftc.core.commands.delays.WaitUntil;
import dev.nextftc.core.commands.groups.ParallelRaceGroup;
import dev.nextftc.core.commands.groups.SequentialGroup;
import java.io.IOException;
import org.firstinspires.ftc.teamcode.Subsystems.Drivetrain;
import org.firstinspires.ftc.teamcode.pedroPathing.FollowPath;

public class AutoPath extends Command {

    private final Follower follower;
    private Command group;

    // Poses
    private Pose startPoint;
    private Pose point1;
    private Pose point2;
    private Pose point3;
    private Pose point4;

    // Path chains
    private PathChain startPointTOpoint1;
    private PathChain point1TOpoint2;
    private PathChain point2TOpoint3;
    private PathChain point3TOpoint4;

    public AutoPath(final Drivetrain drive, HardwareMap hw) throws IOException {
        this.follower = drive.getFollower();

        // Load poses
        startPoint = new Pose(56.000, 8.000, Math.toRadians(90));
        point1 = new Pose(56.000, 36.000, Math.toRadians(180));
        point2 = new Pose(102.288, 103.992, Math.toRadians(0));
        point3 = new Pose(72.000, 65.000, Math.toRadians(0));
        point4 = new Pose(79.000, 103.000, Math.toRadians(0));

        follower.setStartingPose(startPoint);
    }

    public void buildPaths() {
        startPointTOpoint1 = follower
                .pathBuilder()
                .addPath(new BezierLine(startPoint, point1))
                .setLinearHeadingInterpolation(Math.toRadians(90), Math.toRadians(180))
                .build();

        point1TOpoint2 = follower
                .pathBuilder()
                .addPath(new BezierLine(point1, point2))
                .setTangentHeadingInterpolation()
                .build();

        point2TOpoint3 = follower
                .pathBuilder()
                .addPath(new BezierLine(point2, point3))
                .setTangentHeadingInterpolation()
                .build();

        point3TOpoint4 = follower
                .pathBuilder()
                .addPath(new BezierLine(point3, point4))
                .setTangentHeadingInterpolation()
                .build();
    }

    @Override
    public void start() {
        buildPaths();
        group = new SequentialGroup(
                new FollowPath(startPointTOpoint1),
                new FollowPath(point1TOpoint2),
                new FollowPath(point2TOpoint3),
                new FollowPath(point3TOpoint4)
        );
        group.start();
    }

    @Override
    public void update() {
        if (group != null) group.update();
    }

    @Override
    public void stop(boolean interrupted) {
        if (group != null) group.stop(interrupted);
    }

    @Override
    public boolean isDone() {
        return group != null && group.isDone();
    }
}
