package org.firstinspires.ftc.teamcode.pedroPathing;

import com.pedropathing.follower.Follower;
import com.pedropathing.paths.Path;
import com.pedropathing.paths.PathChain;
import dev.nextftc.core.commands.Command;

public class FollowPath extends Command {
    private final Path path;
    private final PathChain pathChain;
    private final boolean holdEnd;
    private final double maxPower;

    public FollowPath(Path path, boolean holdEnd, double maxPower) {
        this.path = path;
        this.pathChain = null;
        this.holdEnd = holdEnd;
        this.maxPower = maxPower;
    }

    public FollowPath(PathChain pathChain, boolean holdEnd, double maxPower) {
        this.path = null;
        this.pathChain = pathChain;
        this.holdEnd = holdEnd;
        this.maxPower = maxPower;
    }

    public FollowPath(Path path) {
        this(path, true, 1.0);
    }

    public FollowPath(PathChain pathChain) {
        this(pathChain, true, 1.0);
    }

    public FollowPath(PathChain pathChain, boolean holdEnd) {
        this(pathChain, holdEnd, 1.0);
    }

    @Override
    public void start() {
        Follower follower = PedroConstants.followerInstance;
        if (follower != null) {
            follower.setMaxPower(maxPower);
            if (path != null) {
                follower.followPath(path, holdEnd);
            } else if (pathChain != null) {
                follower.followPath(pathChain, holdEnd);
            }
        }
    }

    @Override
    public void update() {
        // Follower update is handled in Drivetrain subsystem periodic
    }

    @Override
    public boolean isDone() {
        Follower follower = PedroConstants.followerInstance;
        return follower != null && !follower.isBusy();
    }

    @Override
    public void stop(boolean interrupted) {
        // Optional: stop follower if interrupted?
        // follower.breakFollowing();
    }
}
