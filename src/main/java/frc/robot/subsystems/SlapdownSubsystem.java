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
import frc.robot.Constants.SlapdownConstants;

public class SlapdownSubsystem extends SubsystemBase{
    private final TalonFX slapdownMotor = new TalonFX(SlapdownConstants.kSlapdownMotorID);

    private final TalonFXConfiguration talonFXConfigs = new TalonFXConfiguration();
    private Slot0Configs slot0Configs = talonFXConfigs.Slot0;
    private MotionMagicConfigs motionMagicConfigs = talonFXConfigs.MotionMagic;
    private final MotionMagicVoltage m_request = new MotionMagicVoltage(0);

    private boolean down = false;
    
    private Angle setpoint = SlapdownConstants.kUpPosAngle;

    public SlapdownSubsystem() {
        slot0Configs.kS = 0;
        slot0Configs.kV = 0;
        slot0Configs.kA = 0;
        slot0Configs.kP = 5;
        slot0Configs.kI = 0;
        slot0Configs.kD = 0;

        motionMagicConfigs.MotionMagicCruiseVelocity = 80;
        motionMagicConfigs.MotionMagicAcceleration = 160;
        motionMagicConfigs.MotionMagicJerk = 1600;

        slapdownMotor.getConfigurator().apply(talonFXConfigs);

        setDefaultCommand(setAngle());
    }

    public Command changePosition() { return run(() -> down = !down); }

    private Command setAngle() {
        return run(() -> slapdownMotor.setControl(m_request.withPosition(down ? SlapdownConstants.kDownPosAngle : SlapdownConstants.kUpPosAngle )));
    }
}
