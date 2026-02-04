package org.firstinspires.ftc.teamcode.Subsystems;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.CRServo;
import dev.nextftc.core.subsystems.Subsystem;
import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.Constants;

public class BombshellServo implements Subsystem {
  private final CRServo bombshellServo;
  private final Telemetry telemetry;

  public BombshellServo(final HardwareMap hwMap, final Telemetry telemetry) {
    // NextFTC might have CRServoEx, but standard CRServo is fine if we just set power.
    // If NextFTC has CRServoEx, I should use it for consistency.
    // Docs mentioned "Continuous-Rotation Servos".
    // I'll try to use standard CRServo for now as I don't recall seeing CRServoEx in the immediate class list I verified.
    // Actually, `MotorEx` might cover it? No.
    // Let's stick to standard SDK CRServo for simplicity unless I need NextFTC features.
    // But wait, "no references to SolversLib allowed". The previous code used SolversLib CRServoEx.
    // I'll use standard CRServo.
    bombshellServo = hwMap.get(CRServo.class, Constants.BombshellServoConstants.BOMBSHELL_SERVO_ID);
    this.telemetry = telemetry;

    // Inverted? standard CRServo doesn't have setInverted?
    // CRServo has setDirection.
    bombshellServo.setDirection(CRServo.Direction.FORWARD);
  }

  @Override
  public void initialize() {
  }

  @Override
  public void periodic() {
  }

  public void setPower(double power) {
    bombshellServo.setPower(power);
  }

  public void pushUp() {
    setPower(1);
  }

  public void reverse() {
    setPower(-0.8);
  }

  public void stop() {
    bombshellServo.setPower(0);
  }
}
