package frc.robot.subsystems;

import static edu.wpi.first.units.Units.Degrees;

import com.ctre.phoenix6.configs.MotionMagicConfigs;
import com.ctre.phoenix6.configs.Slot0Configs;
import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.controls.MotionMagicVoltage;
import com.ctre.phoenix6.hardware.TalonFX;

import edu.wpi.first.units.measure.Angle;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants.PivotConstants;

public class PivotSubsystem extends SubsystemBase{
    private final TalonFX pivotMotor = new TalonFX(PivotConstants.kPivotMotorID);

    private final TalonFXConfiguration talonFXConfigs = new TalonFXConfiguration();
    private Slot0Configs slot0Configs = talonFXConfigs.Slot0;
    private MotionMagicConfigs motionMagicConfigs = talonFXConfigs.MotionMagic;
    private final MotionMagicVoltage m_request = new MotionMagicVoltage(0);

    private int level = 1;
    

    public PivotSubsystem() {
        slot0Configs.kS = 0;
        slot0Configs.kV = 0;
        slot0Configs.kA = 0;
        slot0Configs.kP = 5;
        slot0Configs.kI = 0;
        slot0Configs.kD = 0;

        motionMagicConfigs.MotionMagicCruiseVelocity = 80;
        motionMagicConfigs.MotionMagicAcceleration = 160;
        motionMagicConfigs.MotionMagicJerk = 1600;

        pivotMotor.getConfigurator().apply(talonFXConfigs);

        setDefaultCommand(setAngle());
    }

    public Command changeAngle(boolean up) {
        if (up && level <= PivotConstants.kAngles.length) {
            return run(() -> level++);
        } else if (!up && level-1 > 0) {
            return run(() -> level--);
        }
        return null;
    }

    private Command setAngle() {
        return run(() -> pivotMotor.setControl(m_request.withPosition(PivotConstants.kAngles[level-1])));
    }
}
