package org.firstinspires.ftc.teamcode.Commands.AutoCommands;

import com.pedropathing.follower.Follower;
import com.pedropathing.geometry.BezierCurve;
import com.pedropathing.geometry.BezierLine;
import com.pedropathing.geometry.Pose;
import com.pedropathing.paths.PathChain;
import dev.nextftc.core.commands.Command;
import dev.nextftc.core.commands.groups.SequentialGroup;
import dev.nextftc.core.commands.groups.ParallelGroup;
import dev.nextftc.core.commands.utility.InstantCommand;
import dev.nextftc.core.commands.delays.Delay;
import org.firstinspires.ftc.teamcode.pedroPathing.FollowPath;
import org.firstinspires.ftc.teamcode.Commands.IntakeCommand;
import org.firstinspires.ftc.teamcode.Commands.OuttakeCommand;
import org.firstinspires.ftc.teamcode.Commands.StoreArtifactsCommand;
import org.firstinspires.ftc.teamcode.Subsystems.Drivetrain;
import org.firstinspires.ftc.teamcode.Subsystems.Intake;
import org.firstinspires.ftc.teamcode.Subsystems.Outtake;
import org.firstinspires.ftc.teamcode.Subsystems.Storage;
import org.firstinspires.ftc.teamcode.Utils.Utils;

public class BlueTwelveArtifact extends Command {
  private final Follower follower;
  private final Intake intakeWheel;
  private final Storage storage;
  private final Outtake outtake;
  private Command group;

  // Poses
  private final Pose startPose = newPose(56, 8, 90);
  private final Pose outtakePreload = newPose(48, 96, 135);
  private final Pose beforeIntake1Pose = newPose(42, 44, 180);
  private final Pose afterIntake1Pose = newPose(5, 44, 180);
  private final Pose curveToOuttake1Pose = newPose(64, 46, 180);
  private final Pose outtake1Pose = newPose(48, 96, 135);
  private final Pose beforeIntake2Pose = newPose(42, 68, 180);
  private final Pose afterIntake2Pose = newPose(5, 68, 180);
  private final Pose curveToOuttake2Pose = newPose(60, 58, 180);
  private final Pose outtake2Pose = newPose(48, 96, 135);
  private final Pose beforeIntake3Pose = newPose(42, 90, 180);
  private final Pose afterIntake3Pose = newPose(13, 90, 180);
  private final Pose outtake3Pose = newPose(48, 96, 135);
  private final Pose releasePose = newPose(25, 69, 180);

  // Path chains
  private PathChain setupIntake1Path,
      scorePreload,
      intake1Path,
      goToOuttake1Path,
      setupIntake2Path,
      intake2Path,
      goToOuttake2Path,
      setupIntake3Path,
      intake3Path,
      goToOuttake3Path,
      releasePath;

  public BlueTwelveArtifact(
      final Drivetrain drive, final Intake intake, final Storage storage, final Outtake outtake) {
    this.follower = drive.getFollower();
    this.intakeWheel = intake;
    this.storage = storage;
    this.outtake = outtake;
    follower.setStartingPose(startPose);
  }

  private InstantCommand stopIntake() {
    return new InstantCommand(() -> intakeWheel.stop());
  }

  private ParallelGroup intakeWhileRunning(final PathChain path) {
    return new ParallelGroup(
        new FollowPath(path),
        Utils.timeout(new IntakeCommand(intakeWheel), 1500),
        Utils.timeout(new StoreArtifactsCommand(storage), 2000));
  }

  public void buildPaths() {
    scorePreload =
        follower
            .pathBuilder()
            .addPath(new BezierLine(startPose, outtakePreload))
            .setLinearHeadingInterpolation(startPose.getHeading(), outtakePreload.getHeading())
            .build();
    setupIntake1Path =
        follower
            .pathBuilder()
            .addPath(new BezierLine(outtakePreload, beforeIntake1Pose))
            .setLinearHeadingInterpolation(
                outtakePreload.getHeading(), beforeIntake1Pose.getHeading())
            .build();

    intake1Path =
        follower
            .pathBuilder()
            .addPath(new BezierLine(beforeIntake1Pose, afterIntake1Pose))
            .setTangentHeadingInterpolation()
            .build();

    goToOuttake1Path =
        follower
            .pathBuilder()
            .addPath(new BezierCurve(afterIntake1Pose, curveToOuttake1Pose, outtake1Pose))
            .setLinearHeadingInterpolation(afterIntake1Pose.getHeading(), outtake1Pose.getHeading())
            .build();

    setupIntake2Path =
        follower
            .pathBuilder()
            .addPath(new BezierLine(outtake1Pose, beforeIntake2Pose))
            .setLinearHeadingInterpolation(
                outtake1Pose.getHeading(), beforeIntake2Pose.getHeading())
            .build();
    intake2Path =
        follower
            .pathBuilder()
            .addPath(new BezierLine(beforeIntake2Pose, afterIntake2Pose))
            .setLinearHeadingInterpolation(
                beforeIntake2Pose.getHeading(), afterIntake2Pose.getHeading())
            .build();
    goToOuttake2Path =
        follower
            .pathBuilder()
            .addPath(new BezierCurve(afterIntake2Pose, curveToOuttake2Pose, outtake2Pose))
            .setLinearHeadingInterpolation(afterIntake2Pose.getHeading(), outtake2Pose.getHeading())
            .build();

    setupIntake3Path =
        follower
            .pathBuilder()
            .addPath(new BezierLine(outtake2Pose, beforeIntake3Pose))
            .setLinearHeadingInterpolation(
                outtake2Pose.getHeading(), beforeIntake3Pose.getHeading())
            .build();

    intake3Path =
        follower
            .pathBuilder()
            .addPath(new BezierLine(beforeIntake3Pose, afterIntake3Pose))
            .setLinearHeadingInterpolation(
                beforeIntake3Pose.getHeading(), afterIntake3Pose.getHeading())
            .build();
    goToOuttake3Path =
        follower
            .pathBuilder()
            .addPath(new BezierLine(afterIntake3Pose, outtake3Pose))
            .setLinearHeadingInterpolation(afterIntake3Pose.getHeading(), outtake3Pose.getHeading())
            .build();
    releasePath =
        follower
            .pathBuilder()
            .addPath(new BezierLine(outtake3Pose, releasePose))
            .setLinearHeadingInterpolation(outtake3Pose.getHeading(), releasePose.getHeading())
            .build();
  }

  public static Pose newPose(final int x, final int y, final int heading) {
    return new Pose(y, 144 - x, Math.toRadians(heading - 90));
  }

  @Override
  public void start() {
      buildPaths();
      group = new SequentialGroup(
        new FollowPath(scorePreload),
        new Delay(1000),
        new FollowPath(setupIntake1Path),
        new Delay(500),
        intakeWhileRunning(intake1Path),
        stopIntake(),
        new Delay(500),
        new FollowPath(goToOuttake1Path),
        new Delay(1000),
        Utils.timeout(new OuttakeCommand(outtake), 2000),
        new FollowPath(setupIntake2Path),
        new Delay(500),
        intakeWhileRunning(intake2Path),
        stopIntake(),
        new FollowPath(goToOuttake2Path),
        new Delay(1000),
        Utils.timeout(new OuttakeCommand(outtake), 2000),
        new FollowPath(setupIntake3Path),
        new Delay(500),
        intakeWhileRunning(intake3Path),
        stopIntake(),
        new FollowPath(goToOuttake3Path),
        new Delay(1000),
        Utils.timeout(new OuttakeCommand(outtake), 2000),
        new FollowPath(releasePath),
        new Delay(500));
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
