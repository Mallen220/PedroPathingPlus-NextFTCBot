package org.firstinspires.ftc.teamcode.Commands;

import dev.nextftc.core.commands.Command;
import org.firstinspires.ftc.teamcode.Subsystems.BombshellServo;

public class BombshellPushUpCommand extends Command {
  private final BombshellServo bombshellServo;

  private long startTime;

  public BombshellPushUpCommand(BombshellServo bombshellServo) {
    this.bombshellServo = bombshellServo;
    requires(bombshellServo);
  }

  @Override
  public void start() {
    startTime = System.currentTimeMillis();
  }

  @Override
  public void update() {
    bombshellServo.pushUp();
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
