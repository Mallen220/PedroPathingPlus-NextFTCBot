package org.firstinspires.ftc.teamcode.Subsystems;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import dev.nextftc.hardware.impl.MotorEx;
import dev.nextftc.core.subsystems.Subsystem;
import org.firstinspires.ftc.teamcode.Constants;

public class Intake implements Subsystem {
  private final MotorEx intakeMotor;

  private final double MAX_VELOCITY = Constants.IntakeConstants.INTAKE_MAX_VELOCITY;
  private final double MIN_VELOCITY = 1;

  public Intake(final HardwareMap hwMap) {
    intakeMotor = new MotorEx(Constants.IntakeConstants.INTAKE_ID);

    if (intakeMotor.getMotor() instanceof DcMotorEx) {
        ((DcMotorEx) intakeMotor.getMotor()).setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);
    }
  }

  @Override
  public void initialize() {
  }

  @Override
  public void periodic() {
  }

  private void setVelocity(final double velocity) {
    if (Math.abs(velocity) >= MIN_VELOCITY && Math.abs(velocity) <= MAX_VELOCITY) {
      if (intakeMotor.getMotor() instanceof DcMotorEx) {
          ((DcMotorEx) intakeMotor.getMotor()).setVelocity(velocity);
      }
    }
  }

  public double getVelocity() {
    if (intakeMotor.getMotor() instanceof DcMotorEx) {
        return ((DcMotorEx) intakeMotor.getMotor()).getVelocity();
    }
    return 0.0;
  }

  public void intake() {
    setVelocity(Constants.IntakeConstants.INTAKE_VELOCITY);
  }

  public void expel() {
    setVelocity(-Constants.IntakeConstants.EXPEL_VELOCITY);
  }

  public void stop() {
    setVelocity(0);
  }
}
