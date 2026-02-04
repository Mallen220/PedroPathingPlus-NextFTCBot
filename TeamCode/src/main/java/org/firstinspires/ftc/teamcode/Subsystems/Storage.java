package org.firstinspires.ftc.teamcode.Subsystems;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import dev.nextftc.hardware.impl.MotorEx;
import dev.nextftc.core.subsystems.Subsystem;
import org.firstinspires.ftc.teamcode.Constants;

public class Storage implements Subsystem {
  private final MotorEx storageMotor;

  private final double MAX_VELOCITY = Constants.StorageConstants.STORAGE_MAX_VELOCITY;
  private final double MIN_VELOCITY = 1;

  public Storage(final HardwareMap hwMap) {
    storageMotor = new MotorEx(Constants.StorageConstants.STORAGE_MOTOR_ID);

    if (storageMotor.getMotor() instanceof DcMotorEx) {
        ((DcMotorEx) storageMotor.getMotor()).setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);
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
        if (storageMotor.getMotor() instanceof DcMotorEx) {
            ((DcMotorEx) storageMotor.getMotor()).setVelocity(velocity);
        }
    }
  }

  public double getVelocity() {
    if (storageMotor.getMotor() instanceof DcMotorEx) {
        return ((DcMotorEx) storageMotor.getMotor()).getVelocity();
    }
    return 0.0;
  }

  public void store() {
    setVelocity(Constants.StorageConstants.STORAGE_VELOCITY);
  }

  public void expelStorage() {
    setVelocity(-Constants.StorageConstants.STORAGE_EXPEL_VELOCITY);
  }

  public void stop() {
    setVelocity(0);
  }
}
