// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants;

import com.ctre.phoenix.motorcontrol.ControlMode;
import com.ctre.phoenix.motorcontrol.NeutralMode;
import com.ctre.phoenix.motorcontrol.can.VictorSPX;

public class CANDriveSubsystem extends SubsystemBase {
  private VictorSPX leftLeader;
  private VictorSPX leftFollower;
  private VictorSPX rightLeader;
  private VictorSPX rightFollower;

  public CANDriveSubsystem() {

    leftLeader = new VictorSPX(Constants.DriveConstants.LEFT_LEADER_ID);
    leftFollower = new VictorSPX(Constants.DriveConstants.LEFT_FOLLOWER_ID);
    rightLeader = new VictorSPX(Constants.DriveConstants.RIGHT_LEADER_ID);
    rightFollower = new VictorSPX(Constants.DriveConstants.RIGHT_FOLLOWER_ID);

    leftFollower.follow(leftLeader);
    rightFollower.follow(rightLeader);

    leftLeader.setNeutralMode(NeutralMode.Brake);
    leftFollower.setNeutralMode(NeutralMode.Brake);
    rightLeader.setNeutralMode(NeutralMode.Brake);
    rightFollower.setNeutralMode(NeutralMode.Brake);
  }

  @Override
  public void periodic() {
  }

  public void drive(double leftSide, double rightSide) {
    rightLeader.set(ControlMode.PercentOutput, rightSide);
    leftLeader.set(ControlMode.PercentOutput, leftSide);
  }

  public void stop() {
    rightLeader.set(ControlMode.PercentOutput, 0);
    leftLeader.set(ControlMode.PercentOutput, 0);
  }

}
