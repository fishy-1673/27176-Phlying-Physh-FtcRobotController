package org.firstinspires.ftc.teamcode.systems;

import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.hardwareMap;
import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.telemetry;

import androidx.annotation.NonNull;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Encoder_Launcher {


private DcMotor S1;
double ticks = 28;
double NewTarget;


    public void init( ){

    S1 = hardwareMap.get(DcMotor.class, "S1");
    telemetry.addData("Hardware: ", "Intailized");
    S1.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
    S1.setDirection(DcMotorSimple.Direction.FORWARD);

}

public void Shooter(boolean shoot){

    if (shoot){
     encoder(2);
    }


}

   public void encoder(int turnage){
    S1.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
    NewTarget = ticks/turnage;
    S1.setTargetPosition((int)NewTarget);
    S1.setPower(0.3);
    S1.setMode(DcMotor.RunMode.RUN_TO_POSITION);
   }
}
