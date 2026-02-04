package org.firstinspires.ftc.teamcode.Commands;

import dev.nextftc.core.commands.Command;
import org.firstinspires.ftc.teamcode.Subsystems.Intake;

public class IntakeCommand extends Command {
  private final Intake intake;

  public IntakeCommand(Intake intake) {
    this.intake = intake;
    requires(intake);
  }

  @Override
  public void update() {
    intake.intake();
  }

  @Override
  public void stop(boolean interrupted) {
    intake.stop();
  }

  @Override
  public void start() {}

  @Override
  public boolean isDone() {
      return false;
  }
}
