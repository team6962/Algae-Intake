package first.robot;

import static org.wpilib.units.Units.Amps;
import static org.wpilib.units.Units.Degrees;
import static org.wpilib.units.Units.Inches;
import static org.wpilib.units.Units.KilogramSquareMeters;
import static org.wpilib.units.Units.Pounds;

import org.wpilib.units.measure.Angle;
import org.wpilib.units.measure.Distance;
import org.wpilib.units.measure.Mass;
import org.wpilib.units.measure.MomentOfInertia;

import com.ctre.phoenix6.configs.CurrentLimitsConfigs;
import com.ctre.phoenix6.configs.FeedbackConfigs;
import com.ctre.phoenix6.configs.MotorOutputConfigs;
import com.ctre.phoenix6.configs.Slot0Configs;
import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.signals.InvertedValue;

public class IntakeConstants {
    public static final int ARM_ID = 1; //change later
    public static final int ROLLER_ID = 2; //change later
    public static final double ARM_GEAR_RATIO = 44.01;

    // public static final double MOI = 67; //change later
    public static final double GEAR_RATIO = 44.01;
    public static final Distance COM_TO_ROTATION_AXIS_DISTANCE = Inches.of(8.726682);
    public static final Mass MOVING_MASS = Pounds.of(3.677);
    public static final MomentOfInertia MOI = KilogramSquareMeters.of(67.0); 
    public static final Angle MIN_ANGLE_COM_WRT_ROTATION_AXIS = Degrees.of(33.04726291);
    public static final Angle MAX_ANGLE_COM_WRT_ROTATION_AXIS = Degrees.of(133.04726291);


    public static final TalonFXConfiguration ARM_CONFIGS = 
         new TalonFXConfiguration()
            .withMotorOutput(
                new MotorOutputConfigs()
                .withInverted(InvertedValue.Clockwise_Positive))
                .withFeedback(new FeedbackConfigs().withSensorToMechanismRatio(ARM_GEAR_RATIO))
                .withSlot0(new Slot0Configs().withKP(21.285)
                .withKV(0.643)
                .withKA(0.026)
                .withKG(0.521)
                .withKD(0.947))
                .withCurrentLimits(
                    new CurrentLimitsConfigs()
                        .withStatorCurrentLimit(Amps.of(120))
                        .withSupplyCurrentLimit(Amps.of(40))
                        .withStatorCurrentLimitEnable(true)
                        .withSupplyCurrentLimitEnable(true));

    public static final TalonFXConfiguration ROLLER_CONFIGS =
            new TalonFXConfiguration()
            .withMotorOutput(
                new MotorOutputConfigs()
                .withInverted(InvertedValue.Clockwise_Positive))
                .withCurrentLimits(
                    new CurrentLimitsConfigs()
                        .withStatorCurrentLimit(Amps.of(120))
                        .withSupplyCurrentLimit(Amps.of(40))
                        .withStatorCurrentLimitEnable(true)
                        .withSupplyCurrentLimitEnable(true));
}