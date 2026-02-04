package org.firstinspires.ftc.teamcode.Commands;

import dev.nextftc.core.commands.Command;
import dev.nextftc.core.commands.groups.ParallelGroup;
import org.firstinspires.ftc.teamcode.Subsystems.Intake;
import org.firstinspires.ftc.teamcode.Subsystems.Storage;

public class TransferToStorageCommand extends Command {
  private final Command group;

  public TransferToStorageCommand(final Intake intake, final Storage storage) {
    group = new ParallelGroup(new IntakeCommand(intake), new StoreArtifactsCommand(storage));
  }

  @Override
  public void start() {
      group.start();
  }

  @Override
  public void update() {
      group.update();
  }

  @Override
  public void stop(boolean interrupted) {
      group.stop(interrupted);
  }

  @Override
  public boolean isDone() {
      return group.isDone();
  }
}
