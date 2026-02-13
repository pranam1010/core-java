class AirConditionerExecutor{

public static void main(String [] args){

boolean on = AirConditioner.onOrOff();
System.out.println("The Air Conditioner is turned on "+on);

AirConditioner.decreaseTemperature();
AirConditioner.decreaseTemperature();
AirConditioner.decreaseTemperature();
AirConditioner.decreaseTemperature();
AirConditioner.decreaseTemperature();
AirConditioner.decreaseTemperature();
AirConditioner.increaseTemperature();
AirConditioner.increaseTemperature();

boolean off = AirConditioner.onOrOff();
System.out.println("The Air Conditioner is turned on "+off);

AirConditioner.increaseTemperature();

}}
