package org.firstinspires.ftc.teamcode.mechanisms;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Launcher {

    private DcMotor feederMotor, leftLauncher, rightLauncher;
    double maxPower = 1.0;

    // Initializes launcher motors
    public void init(HardwareMap hwMap){

        feederMotor = hwMap.get(DcMotor.class, "feeder_motor");
        leftLauncher = hwMap.get(DcMotor.class, "left_launcher");
        rightLauncher = hwMap.get(DcMotor.class, "right_launcher");

        leftLauncher.setDirection(DcMotorSimple.Direction.REVERSE);

        feederMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        leftLauncher.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        rightLauncher.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

    }

    // Sets launcher power On
    public void launcherOn(){
        leftLauncher.setPower(maxPower);
        rightLauncher.setPower(maxPower);
    }

    // launcher power off
    public void launcherOff(){
        leftLauncher.setPower(0);
        rightLauncher.setPower(0);
    }

    public void feederOn(){
        feederMotor.setPower(maxPower);
    }

    public void feederOff(){
        feederMotor.setPower(0);
    }
}
