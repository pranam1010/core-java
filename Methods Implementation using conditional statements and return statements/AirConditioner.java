class AirConditioner{
	static boolean isCoolingOn;
	static int currentTemperature =24;
	static int maxTemperature =30;
	static int minTemperature =16;

static boolean onOrOff(){
	if(isCoolingOn == false){
		isCoolingOn = true;
		System.out.println("The Air Conditioner is turned On...");
	}
	else{
		isCoolingOn = false;
		System.out.println("The Air Conditioner is turned Off...");
	}
	return isCoolingOn;
}

static void increaseTemperature(){
	System.out.println("Increase temperature is invoked..");
	System.out.println("Number of arguments is 0..");
	if(isCoolingOn == true){
		System.out.println("Proceed to increase temperature");
		if(currentTemperature < maxTemperature){
			currentTemperature = currentTemperature +1;
			System.out.println("The current Temperature is :"+currentTemperature);
		}
		else{
			System.out.println("Max Temperature is Reached");
		}
	}
	else{
		System.out.println("First Turn on the Air Conditioner..");
	}
}

static void decreaseTemperature(){
	System.out.println("Decrease temperature is invoked..");
	System.out.println("Number of arguments is 0..");
	if(isCoolingOn == true){
		System.out.println("Proceed to Decrease temperature");
		if(currentTemperature > minTemperature){
			currentTemperature = currentTemperature -1;
			System.out.println("The current Temperature is :"+currentTemperature);
		}
		else{
			System.out.println("Minimum Temperature is Reached");
		}
	}
	else{
		System.out.println("First Turn on the Air Conditioner..");
	}
}
}
