package first.robot.subsystems;

import org.wpilib.units.measure.Angle;
import org.wpilib.units.measure.Voltage;

import com.ctre.phoenix6.ffi.StatusSignalNative.return_values_t;

public enum IntakeState {
    IDLE (IntakeConstants.MAX_ANGLE_COM_WRT_ROTATION_AXIS,0.0),
    INTAKING (IntakeConstants.MIN_ANGLE_COM_WRT_ROTATION_AXIS, 12.0),
    EXTAKING (IntakeConstants.MIN_ANGLE_COM_WRT_ROTATION_AXIS, -12.0);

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