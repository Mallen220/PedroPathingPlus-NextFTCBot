package org.firstinspires.ftc.teamcode.Subsystems;

import com.pedropathing.follower.Follower;
import com.pedropathing.geometry.Pose;
import com.qualcomm.robotcore.hardware.HardwareMap;
import dev.nextftc.core.subsystems.Subsystem;
import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.pedroPathing.PedroConstants;

public class Drivetrain implements Subsystem {
  private final Follower follower;
  private final Telemetry telemetry;

  public Drivetrain(final HardwareMap hwMap, final Telemetry telemetry) {
    this.telemetry = telemetry;
    this.follower = PedroConstants.createFollower(hwMap);
  }

  @Override
  public void initialize() {
  }

  @Override
  public void periodic() {
    follower.update();
  }

  public Follower getFollower() {
    return follower;
  }

  public void setStartingPose(Pose pose) {
      follower.setStartingPose(pose);
  }

  public void driveFieldCentric(double forward, double strafe, double rotate) {
      // Pedro setTeleOpDrive parameters: forward, strafe, turn, robotCentric
      follower.setTeleOpDrive(forward, strafe, rotate, false);
  }

  public void stopMotors() {
      follower.setTeleOpDrive(0, 0, 0, false);
  }
}
