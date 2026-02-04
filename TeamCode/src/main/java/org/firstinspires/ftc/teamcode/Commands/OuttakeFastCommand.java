package org.firstinspires.ftc.teamcode.Commands;

import dev.nextftc.core.commands.Command;
import org.firstinspires.ftc.teamcode.Subsystems.Outtake;

public class OuttakeFastCommand extends Command {
  private final Outtake outtake;

  public OuttakeFastCommand(final Outtake outtake) {
    this.outtake = outtake;
    requires(outtake);
  }

  @Override
  public void update() {
    outtake.shootFast();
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
