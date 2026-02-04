package org.firstinspires.ftc.teamcode.Commands;

import dev.nextftc.core.commands.Command;
import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.Subsystems.LimelightSub;

public class DistanceCommand extends Command {

  private final LimelightSub limelight;
  private final Telemetry telemetry;

  public DistanceCommand(final LimelightSub limelight, final Telemetry telemetry) {
    this.limelight = limelight;
    this.telemetry = telemetry;
    requires(limelight);
  }

  @Override
  public void update() {
    final double distance = limelight.getDistance();
    final double tx = limelight.getTx();
    final double ty = limelight.getTy();
    final double ta = limelight.getTa();

    telemetry.addData("Has Target", limelight.hasTarget());
    telemetry.addData("Distance", "%.2f", distance);
    telemetry.addData("Tx", "%.2f", tx);
    telemetry.addData("Ty", "%.2f", ty);
    telemetry.addData("Ta", "%.2f", ta);
    telemetry.update();
  }

  @Override
  public boolean isDone() {
    return false;
  }

  @Override
  public void stop(boolean interrupted) {}

  @Override
  public void start() {}
}
