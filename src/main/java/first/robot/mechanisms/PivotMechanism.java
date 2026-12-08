// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package first.robot.mechanisms;

import com.ctre.phoenix6.CANBus;
import first.robot.constants.RobotConstants;
import org.wpilib.command3.Command;
import org.wpilib.command3.Trigger;
import org.wpilib.command3.Mechanism;
import com.ctre.phoenix6.hardware.TalonFX;
import org.wpilib.math.controller.ArmFeedforward;
import org.wpilib.math.system.DCMotor;
import org.wpilib.units.measure.Angle;
import yams.commands3.config.SmartMotorControllerConfig;
import yams.commands3.mechanisms.Pivot;
import yams.core.gearing.GearBox;
import yams.core.gearing.MechanismGearing;
import yams.core.mechanisms.config.PivotConfig;
import yams.core.motorcontrollers.SmartMotorController;
import yams.core.motorcontrollers.enums.ControlMode;
import yams.core.motorcontrollers.enums.MotorMode;
import yams.core.motorcontrollers.remote.TalonFXWrapper;
import yams.core.telemetry.enums.TelemetryVerbosity;

import static org.wpilib.units.Units.*;

/** An example class demonstrating basic use of mechanisms and commands. */
public class PivotMechanism implements Mechanism {
    private final TalonFX pivotMotor = new TalonFX(RobotConstants.PIVOT_MOTOR_ID, new CANBus("rio"));

    private final SmartMotorControllerConfig pivotSmcConfig = new SmartMotorControllerConfig(this)
            .withControlMode(ControlMode.CLOSED_LOOP)
            .withClosedLoopController(50, 0, 0)
            .withSimClosedLoopController(50, 0, 0)
            .withFeedforward(new ArmFeedforward(0, 0, 0))
            .withSimFeedforward(new ArmFeedforward(0, 0, 0))
            .withTrapezoidalProfile(DegreesPerSecond.of(90), DegreesPerSecondPerSecond.of(45))
            .withGearing(new MechanismGearing(12))
            .withMotorInverted(false)
            .withZeroPower(MotorMode.BRAKE)
            .withStatorCurrentLimit(Amps.of(40))
            .withStartingPosition(Degrees.of(-5))
            .withSoftLimits(Degrees.of(0), Degrees.of(90))
            .withTelemetry("PivotMotor", TelemetryVerbosity.HIGH);

    private SmartMotorController pivotMotorController = new TalonFXWrapper(pivotMotor,
            DCMotor.getKrakenX60(1), pivotSmcConfig);

    private final PivotConfig pivotConfig = new PivotConfig()
            .withHardLimits(Degrees.of(-30), Degrees.of(40))
            .withTelemetry("Pivot", TelemetryVerbosity.HIGH);

    private final Pivot pivot = new Pivot(pivotConfig, pivotMotorController);

    public void periodic() {
        pivot.updateTelemetry();
    }

    public void simulationPeriodic() {
        pivot.simIterate();
    }


    public Command setAngle(Angle angle) {
        return pivot.setAngle(angle);
    }

    public Command moveTo(Angle angle, Angle tolerance) {
        return pivot.runTo(angle, tolerance);
    }

    public Command set(double dutyCycle) {
        return pivot.set(dutyCycle);
    }

    public void setPivotVoltage(double voltage) {
        pivotMotor.setVoltage(voltage);
    }

    public Command holdPivot(Angle angle) {
        return run(coroutine -> coroutine.await(pivot.setAngle(angle)))
                .withPriority(Command.LOWEST_PRIORITY)
                .named("Hold Pivot");
    }

}
