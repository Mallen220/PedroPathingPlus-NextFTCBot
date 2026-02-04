package org.firstinspires.ftc.teamcode;

import com.pedropathing.follower.Follower;
import com.pedropathing.geometry.BezierCurve;
import com.pedropathing.geometry.BezierLine;
import com.pedropathing.geometry.Pose;
import com.pedropathing.paths.PathChain;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import dev.nextftc.core.commands.CommandManager;
import dev.nextftc.core.commands.utility.InstantCommand;
import dev.nextftc.core.commands.groups.SequentialGroup;
import dev.nextftc.core.commands.delays.Delay;
import org.firstinspires.ftc.teamcode.pedroPathing.FollowPath;
import org.firstinspires.ftc.teamcode.pedroPathing.PedroConstants;

@Autonomous
public class PedroAutoSample extends LinearOpMode {
  private Follower follower;

  // Poses
  private final Pose startPose = new Pose(9, 111, Math.toRadians(-90));
  private final Pose scorePose = new Pose(16, 128, Math.toRadians(-45));
  private final Pose pickup1Pose = new Pose(30, 121, Math.toRadians(0));
  private final Pose pickup2Pose = new Pose(30, 131, Math.toRadians(0));
  private final Pose pickup3Pose = new Pose(45, 128, Math.toRadians(90));
  private final Pose parkPose = new Pose(68, 96, Math.toRadians(-90));

  // Path chains
  private PathChain scorePreload, grabPickup1, grabPickup2, grabPickup3;
  private PathChain scorePickup1, scorePickup2, scorePickup3, park;

  public void buildPaths() {
    scorePreload =
        follower
            .pathBuilder()
            .addPath(new BezierLine(startPose, scorePose))
            .setLinearHeadingInterpolation(startPose.getHeading(), scorePose.getHeading())
            .build();

    grabPickup1 =
        follower
            .pathBuilder()
            .addPath(new BezierLine(scorePose, pickup1Pose))
            .setLinearHeadingInterpolation(scorePose.getHeading(), pickup1Pose.getHeading())
            .build();

    scorePickup1 =
        follower
            .pathBuilder()
            .addPath(new BezierLine(pickup1Pose, scorePose))
            .setLinearHeadingInterpolation(pickup1Pose.getHeading(), scorePose.getHeading())
            .build();

    grabPickup2 =
        follower
            .pathBuilder()
            .addPath(new BezierLine(scorePose, pickup2Pose))
            .setLinearHeadingInterpolation(scorePose.getHeading(), pickup2Pose.getHeading())
            .build();

    scorePickup2 =
        follower
            .pathBuilder()
            .addPath(new BezierLine(pickup2Pose, scorePose))
            .setLinearHeadingInterpolation(pickup2Pose.getHeading(), scorePose.getHeading())
            .build();

    grabPickup3 =
        follower
            .pathBuilder()
            .addPath(new BezierLine(scorePose, pickup3Pose))
            .setLinearHeadingInterpolation(scorePose.getHeading(), pickup3Pose.getHeading())
            .build();

    scorePickup3 =
        follower
            .pathBuilder()
            .addPath(new BezierLine(pickup3Pose, scorePose))
            .setLinearHeadingInterpolation(pickup3Pose.getHeading(), scorePose.getHeading())
            .build();

    park =
        follower
            .pathBuilder()
            .addPath(
                new BezierCurve(
                    scorePose,
                    new Pose(68, 110), // Control point
                    parkPose))
            .setLinearHeadingInterpolation(scorePose.getHeading(), parkPose.getHeading())
            .build();
  }

  // Mechanism commands
  private static InstantCommand openOuttakeClaw() {
    return new InstantCommand(
        () -> {
          // Example: outtakeSubsystem.openClaw();
        });
  }

  private static InstantCommand grabSample() {
    return new InstantCommand(
        () -> {
          // Example: intakeSubsystem.grabSample();
        });
  }

  private static InstantCommand scoreSample() {
    return new InstantCommand(
        () -> {
          // Example: outtakeSubsystem.scoreSample();
        });
  }

  private static InstantCommand level1Ascent() {
    return new InstantCommand(
        () -> {
          // Example: hangSubsystem.level1Ascent();
        });
  }

  @Override
  public void runOpMode() {
    // Initialize follower
    follower = PedroConstants.createFollower(hardwareMap);
    follower.setStartingPose(startPose);
    buildPaths();

    // Create the autonomous command sequence
    final SequentialGroup autonomousSequence =
        new SequentialGroup(
            // Score preload
            new FollowPath(scorePreload),
            openOuttakeClaw(),
            new Delay(1000), // Wait 1 second

            // First pickup cycle
            new FollowPath(grabPickup1),
            grabSample(),
            new FollowPath(scorePickup1),
            scoreSample(),

            // Second pickup cycle
            new FollowPath(grabPickup2),
            grabSample(),
            new FollowPath(scorePickup2, true, 1.0), // Overrides maxPower to 100%
            scoreSample(),

            // Third pickup cycle
            new FollowPath(grabPickup3),
            grabSample(),
            new FollowPath(scorePickup3),
            scoreSample(),

            // Park
            new FollowPath(park, false), // park with holdEnd false
            level1Ascent());

    // Schedule the autonomous sequence
    CommandManager.INSTANCE.scheduleCommand(autonomousSequence);

    waitForStart();

    while(opModeIsActive()) {
        CommandManager.INSTANCE.run();
        telemetry.addData("X", follower.getPose().getX());
        telemetry.addData("Y", follower.getPose().getY());
        telemetry.addData("Heading", follower.getPose().getHeading());
        telemetry.update();
    }
  }
}
