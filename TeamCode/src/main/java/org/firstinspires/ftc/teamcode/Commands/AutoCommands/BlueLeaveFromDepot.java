package org.firstinspires.ftc.teamcode.Commands.AutoCommands;

import com.pedropathing.follower.Follower;
import com.pedropathing.geometry.BezierLine;
import com.pedropathing.geometry.Pose;
import com.pedropathing.paths.PathChain;
import com.pedropathingplus.PedroPathReader;
import com.pedropathingplus.pathing.ProgressTracker;
import com.qualcomm.robotcore.hardware.HardwareMap;
import dev.nextftc.core.commands.Command;
import dev.nextftc.core.commands.groups.SequentialGroup;
import dev.nextftc.core.commands.utility.InstantCommand;
import org.firstinspires.ftc.teamcode.pedroPathing.FollowPath;
import java.io.IOException;
import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.Subsystems.Drivetrain;

public class BlueLeaveFromDepot extends Command {

  private final Follower follower;
  private final ProgressTracker progressTracker;
  private Command group;

  // Poses
  private Pose startPoint;
  private Pose Path1;

  // Path chains
  private PathChain startPointTOPath1;

  public BlueLeaveFromDepot(final Drivetrain drive, HardwareMap hw, Telemetry telemetry)
      throws IOException {
    this.follower = drive.getFollower();
    this.progressTracker = new ProgressTracker(follower, telemetry);

    PedroPathReader pp = new PedroPathReader("reg.pp", hw.appContext);

    // Load poses
    startPoint = pp.get("startPoint");
    Path1 = pp.get("Path1");

    follower.setStartingPose(startPoint);
  }

  public void buildPaths() {
    startPointTOPath1 =
        follower
            .pathBuilder()
            .addPath(new BezierLine(startPoint, Path1))
            .setLinearHeadingInterpolation(startPoint.getHeading(), Path1.getHeading())
            .build();
  }

  @Override
  public void start() {
      buildPaths();
      group = new SequentialGroup(
        new InstantCommand(
            () -> {
              progressTracker.setCurrentChain(startPointTOPath1);
              progressTracker.setCurrentPathName("startPointTOPath1");
            }),
        new FollowPath(startPointTOPath1));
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
