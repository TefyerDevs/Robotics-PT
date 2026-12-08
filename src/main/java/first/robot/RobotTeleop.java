// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package first.robot;

import org.wpilib.opmode.OpMode;
import org.wpilib.opmode.Teleop;

import static org.wpilib.units.Units.Degrees;

@Teleop
public class RobotTeleop implements OpMode {
  public RobotTeleop(Robot robot) {
      robot.driverController.faceDown().whileTrue(robot.pivotMechanism.setAngle(Degrees.of(90)));
      robot.baseBoardController.button(0).whileTrue(robot.pivotMechanism.setAngle(Degrees.of(45)));
  }
}
