package org.firstinspires.ftc.teamcode.Commands.AutoCommands;

import com.pedropathing.follower.Follower;
import com.pedropathing.geometry.BezierLine;
import com.pedropathing.geometry.Pose;
import com.pedropathing.paths.PathChain;
import com.pedropathingplus.PedroPathReader;
import com.qualcomm.robotcore.hardware.HardwareMap;
import dev.nextftc.core.commands.Command;
import dev.nextftc.core.commands.groups.SequentialGroup;
import org.firstinspires.ftc.teamcode.pedroPathing.FollowPath;
import java.io.IOException;
import org.firstinspires.ftc.teamcode.Subsystems.Drivetrain;

public class reg extends Command {

  private final Follower follower;
  private Command group;

  // Poses
  private Pose startPoint;
  private Pose BeforeFirstRow;
  private Pose AfterFirstRow;
  private Pose BeforeSecondRow;
  private Pose AfterSecondRow;
  private Pose ScoringPosition;

  // Path chains
  private PathChain startPointTOBeforeFirstRow;
  private PathChain BeforeFirstRowTOAfterFirstRow;
  private PathChain AfterFirstRowTOBeforeSecondRow;
  private PathChain BeforeSecondRowTOAfterSecondRow;
  private PathChain AfterSecondRowTOScoringPosition;

  public reg(final Drivetrain drive, HardwareMap hw) throws IOException {
    this.follower = drive.getFollower();

    PedroPathReader pp = new PedroPathReader("reg.pp", hw.appContext);

    startPoint = pp.get("startPoint");
    BeforeFirstRow = pp.get("BeforeFirstRow");
    AfterFirstRow = pp.get("AfterFirstRow");
    BeforeSecondRow = pp.get("BeforeSecondRow");
    AfterSecondRow = pp.get("AfterSecondRow");
    ScoringPosition = pp.get("ScoringPosition");

    follower.setStartingPose(startPoint);
  }

  public void buildPaths() {
    startPointTOBeforeFirstRow =
        follower
            .pathBuilder()
            .addPath(new BezierLine(startPoint, BeforeFirstRow))
            .setLinearHeadingInterpolation(startPoint.getHeading(), BeforeFirstRow.getHeading())
            .build();

    BeforeFirstRowTOAfterFirstRow =
        follower
            .pathBuilder()
            .addPath(new BezierLine(BeforeFirstRow, AfterFirstRow))
            .setTangentHeadingInterpolation()
            .build();

    AfterFirstRowTOBeforeSecondRow =
        follower
            .pathBuilder()
            .addPath(new BezierLine(AfterFirstRow, BeforeSecondRow))
            .setTangentHeadingInterpolation()
            .build();

    BeforeSecondRowTOAfterSecondRow =
        follower
            .pathBuilder()
            .addPath(new BezierLine(BeforeSecondRow, AfterSecondRow))
            .setTangentHeadingInterpolation()
            .build();

    AfterSecondRowTOScoringPosition =
        follower
            .pathBuilder()
            .addPath(new BezierLine(AfterSecondRow, ScoringPosition))
            .setTangentHeadingInterpolation()
            .build();
  }

  @Override
  public void start() {
      buildPaths();
      group = new SequentialGroup(
        new FollowPath(startPointTOBeforeFirstRow),
        new FollowPath(BeforeFirstRowTOAfterFirstRow),
        new FollowPath(AfterFirstRowTOBeforeSecondRow),
        new FollowPath(BeforeSecondRowTOAfterSecondRow),
        new FollowPath(AfterSecondRowTOScoringPosition));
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
