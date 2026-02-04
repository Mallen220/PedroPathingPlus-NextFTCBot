package org.firstinspires.ftc.teamcode.Commands;

import dev.nextftc.core.commands.Command;
import org.firstinspires.ftc.teamcode.Subsystems.Storage;

public class StoreArtifactsCommand extends Command {
  private final Storage storage;

  public StoreArtifactsCommand(Storage storage) {
    this.storage = storage;
    requires(storage);
  }

  @Override
  public void update() {
    storage.store();
  }

  @Override
  public void stop(boolean interrupted) {
    storage.stop();
  }

  @Override
  public void start() {}

  @Override
  public boolean isDone() {
      return false;
  }
}
