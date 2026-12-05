package first.robot.Subsystems;

import static org.wpilib.units.Units.Degrees;
import static org.wpilib.units.Units.Inches;
import static org.wpilib.units.Units.KilogramSquareMeters;
import static org.wpilib.units.Units.Pounds;

import org.wpilib.units.measure.Angle;
import org.wpilib.units.measure.Distance;
import org.wpilib.units.measure.Mass;
import org.wpilib.units.measure.MomentOfInertia;

public class IntakeConstants {
    public static final int intakeID = 1;
    public static final int armID = 2;
    public static final double GEAR_RATIO = 44.01;
    public static final Distance COM_TO_ROTATION_AXIS_DISTANCE = Inches.of(8.726682);
    public static final Mass MOVING_MASS = Pounds.of(3.677);
    public static final MomentOfInertia MOI = KilogramSquareMeters.of(67.0); 
    public static final Angle MIN_ANGLE_COM_WRT_ROTATION_AXIS = Degrees.of(33.04726291);
    public static final Angle MAX_ANGLE_COM_WRT_ROTATION_AXIS = Degrees.of(133.04726291);
}
