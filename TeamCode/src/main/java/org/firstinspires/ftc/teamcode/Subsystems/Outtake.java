package org.firstinspires.ftc.teamcode.Subsystems;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import dev.nextftc.hardware.impl.MotorEx;
import dev.nextftc.core.subsystems.Subsystem;
import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.Constants;

public class Outtake implements Subsystem {
  private final MotorEx outtakeMotor;

  private final double MAX_VELOCITY = Constants.OuttakeConstants.OUTTAKE_MAX_VELOCITY;
  private final double MIN_VELOCITY = 1;

  private final Telemetry telemetry;

  public Outtake(final HardwareMap hwMap, final Telemetry telemetry) {
    outtakeMotor = new MotorEx(Constants.OuttakeConstants.OUTTAKE_ID);
    this.telemetry = telemetry;

    if (outtakeMotor.getMotor() instanceof DcMotorEx) {
        DcMotorEx dcMotor = (DcMotorEx) outtakeMotor.getMotor();
        dcMotor.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);
        dcMotor.setVelocityPIDFCoefficients(0.05, 0.01, 0.31, 0);
    }
  }

  @Override
  public void initialize() {
  }

  @Override
  public void periodic() {
  }

  public void setVelocity(final double velocity) {
    if (outtakeMotor.getMotor() instanceof DcMotorEx) {
        ((DcMotorEx) outtakeMotor.getMotor()).setVelocity(velocity);
    }
  }

  public double getVelocity() {
    if (outtakeMotor.getMotor() instanceof DcMotorEx) {
        return ((DcMotorEx) outtakeMotor.getMotor()).getVelocity();
    }
    return 0.0;
  }

  public void shoot() {
    setVelocity(Constants.OuttakeConstants.OUTTAKE_MOVEMENT_SPEED);
  }

  public void shootFast() {
    setVelocity(-Constants.OuttakeConstants.OUTTAKE_FAST_SPEED);
  }

  public void stop() {
    setVelocity(0);
  }
}
