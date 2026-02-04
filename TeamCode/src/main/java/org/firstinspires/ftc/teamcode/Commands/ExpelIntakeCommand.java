package org.firstinspires.ftc.teamcode.Commands;

import dev.nextftc.core.commands.Command;
import org.firstinspires.ftc.teamcode.Subsystems.Intake;

public class ExpelIntakeCommand extends Command {
  private final Intake intake;

  public ExpelIntakeCommand(Intake intake) {
    this.intake = intake;
    requires(intake);
  }

  @Override
  public void update() {
    intake.expel();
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
