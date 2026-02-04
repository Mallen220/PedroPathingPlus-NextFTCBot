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

public class BlueAutoBase extends Command {

  private final Follower follower;
  private final ProgressTracker progressTracker;
  private Command group;

  // Poses
  private Pose startPoint;
  private Pose Path1;
  private Pose Path2;

  // Path chains
  private PathChain startPointTOPath1;
  private PathChain Path1TOPath2;

  public BlueAutoBase(final Drivetrain drive, HardwareMap hw, Telemetry telemetry)
      throws IOException {
    this.follower = drive.getFollower();
    this.progressTracker = new ProgressTracker(follower, telemetry);

    PedroPathReader pp = new PedroPathReader("reg.pp", hw.appContext);

    // Load poses
    startPoint = pp.get("startPoint");
    Path1 = pp.get("Path1");
    Path2 = pp.get("Path2");

    follower.setStartingPose(startPoint);
  }

  public void buildPaths() {
    startPointTOPath1 =
        follower
            .pathBuilder()
            .addPath(new BezierLine(startPoint, Path1))
            .setLinearHeadingInterpolation(startPoint.getHeading(), Path1.getHeading())
            .build();

    Path1TOPath2 =
        follower
            .pathBuilder()
            .addPath(new BezierLine(Path1, Path2))
            .setTangentHeadingInterpolation()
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
        new FollowPath(startPointTOPath1),
        new InstantCommand(
            () -> {
              progressTracker.setCurrentChain(Path1TOPath2);
              progressTracker.setCurrentPathName("Path1TOPath2");
            }),
        new FollowPath(Path1TOPath2));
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
