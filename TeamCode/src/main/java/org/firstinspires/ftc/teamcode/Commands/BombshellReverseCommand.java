package org.firstinspires.ftc.teamcode.Commands;

import dev.nextftc.core.commands.Command;
import org.firstinspires.ftc.teamcode.Subsystems.BombshellServo;

public class BombshellReverseCommand extends Command {
  private final BombshellServo bombshellServo;

  public BombshellReverseCommand(BombshellServo bombshellServo) {
    this.bombshellServo = bombshellServo;
    requires(bombshellServo);
  }

  @Override
  public void start() {}

  @Override
  public void update() {
    bombshellServo.reverse();
  }

  @Override
  public void stop(boolean interrupted) {
    bombshellServo.stop();
  }

  @Override
  public boolean isDone() {
      return false;
  }
}
