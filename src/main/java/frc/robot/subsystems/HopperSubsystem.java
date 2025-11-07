package frc.robot.subsystems;
import com.ctre.phoenix6.hardware.TalonFX;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants.HopperConstants;

public class HopperSubsystem extends SubsystemBase {
    private final TalonFX hopperMotor1 = new TalonFX(HopperConstants.kHopperMotor1ID);
    private final TalonFX hopperMotor2 = new TalonFX(HopperConstants.kHopperMotor2ID);

    public HopperSubsystem() {
        setDefaultCommand(StopMotor());
    }

    public Command StartMotor() {
        return run(() -> {hopperMotor1.set(1); hopperMotor2.set(1);});
    }

    private Command StopMotor() {
        return run(() -> {hopperMotor1.set(0); hopperMotor2.set(0);});
    }
}
