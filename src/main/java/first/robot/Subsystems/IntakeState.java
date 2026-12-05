package first.robot.Subsystems;

import org.wpilib.units.measure.Angle;

import first.robot.subsystems.IntakeConstants;

public enum IntakeState {
    STOP (IntakeConstants.MAX_ANGLE,0.0),
    INTAKE (IntakeConstants.MIN_ANGLE, IntakeConstants.INTAKE_SPEED),
    EXTAKE (IntakeConstants.MIN_ANGLE, -1 *IntakeConstants.INTAKE_SPEED);

    private final Angle angle;
    private final double voltage;

    IntakeState(Angle pivotAngle, double voltage) {
        this.angle = pivotAngle;
        this.voltage = voltage;
    }

    public Angle getAngle(){
        return angle
    }

    public Angle getVoltage(){
        return voltage
    }
}
