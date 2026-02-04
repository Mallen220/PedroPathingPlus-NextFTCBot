package org.firstinspires.ftc.teamcode.Commands.AutoCommands;

import static org.firstinspires.ftc.teamcode.Commands.AutoCommands.BlueTwelveArtifact.newPose;

import com.pedropathing.follower.Follower;
import com.pedropathing.geometry.BezierLine;
import com.pedropathing.geometry.Pose;
import com.pedropathing.paths.PathChain;
import dev.nextftc.core.commands.Command;
import dev.nextftc.core.commands.groups.SequentialGroup;
import org.firstinspires.ftc.teamcode.pedroPathing.FollowPath;
import org.firstinspires.ftc.teamcode.Subsystems.Drivetrain;

public class BlueLeaveBigTri extends Command {
  private final Follower follower;
  private Command group;

  private final Pose startPose = newPose(27, 128, 180);
  private final Pose finalParkedPose = newPose(57, 128, 180);

  private PathChain leaveTriangle;

  public BlueLeaveBigTri(final Drivetrain drive) {
    this.follower = drive.getFollower();
    follower.setStartingPose(startPose);
  }

  void buildPaths() {
    leaveTriangle =
        follower
            .pathBuilder()
            .addPath(new BezierLine(startPose, finalParkedPose))
            .setLinearHeadingInterpolation(startPose.getHeading(), finalParkedPose.getHeading())
            .build();
  }

  @Override
  public void start() {
      buildPaths();
      group = new FollowPath(leaveTriangle); // Just one command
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
