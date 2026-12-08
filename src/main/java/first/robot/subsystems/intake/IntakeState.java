package first.robot.subsystems.intake;

import org.wpilib.units.measure.Angle;

public enum IntakeState {
    IDLE (IntakeConstants.MAX_ANGLE_ARM,0.0),
    INTAKING (IntakeConstants.MIN_ANGLE_ARM, 12.0),
    EXTAKING (IntakeConstants.MIN_ANGLE_ARM, -12.0);

    private final Angle pivotAngle;
    private final double voltage;

    IntakeState(Angle pivotAngle, double voltage) {
        this.pivotAngle = pivotAngle;
        this.voltage = voltage;
    }

    public double getVoltage() {
        return voltage;
    }

    public Angle getAngle() {
        return pivotAngle;
    }
}