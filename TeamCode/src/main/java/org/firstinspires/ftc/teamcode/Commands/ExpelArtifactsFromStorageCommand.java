package org.firstinspires.ftc.teamcode.Commands;

import dev.nextftc.core.commands.Command;
import org.firstinspires.ftc.teamcode.Subsystems.Storage;

public class ExpelArtifactsFromStorageCommand extends Command {
  private final Storage storage;

  public ExpelArtifactsFromStorageCommand(final Storage storage) {
    this.storage = storage;
    requires(storage);
  }

  @Override
  public void update() {
    storage.expelStorage();
  }

  @Override
  public void stop(final boolean interrupted) {
    storage.stop();
  }

  @Override
  public void start() {}

  @Override
  public boolean isDone() {
      return false;
  }
}
