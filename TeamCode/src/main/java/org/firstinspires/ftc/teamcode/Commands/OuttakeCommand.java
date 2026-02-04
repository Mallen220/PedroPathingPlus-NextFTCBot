package org.firstinspires.ftc.teamcode.Commands;

import dev.nextftc.core.commands.Command;
import org.firstinspires.ftc.teamcode.Subsystems.Outtake;

public class OuttakeCommand extends Command {
  private final Outtake outtake;

  public OuttakeCommand(final Outtake outtake) {
    this.outtake = outtake;
    requires(outtake);
  }

  @Override
  public void update() {
    outtake.shoot();
  }

  @Override
  public void stop(final boolean interrupted) {
    outtake.stop();
  }

  @Override
  public void start() {}

  @Override
  public boolean isDone() {
      return false;
  }
}
