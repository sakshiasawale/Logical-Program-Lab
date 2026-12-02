package com.smarthome;

import java.util.Scanner;

public class SmartHomeAutomationSystem {

	Scanner sc = new Scanner(System.in);
	int time;
	public void checkTemperature() {

		System.out.println("Enter Temprature:");
		int temp = sc.nextInt();
		
		if (temp >= 35) {
			System.out.println("Ac On");
		} else if (temp >= 25 && temp <35) {
			System.out.println("Fan On");
		} else {
			System.out.println("Cooling Off");
		}

	}

	public void checkLight() {
		
		System.out.println("Enter a Light Number:");
		int light = sc.nextInt();

		if (light <= 3) {
			System.out.println("Light On");
		} else {
			System.out.println("Lights Off");
		}
	}

	public void checkTime() {
		
		System.out.println("Enter a Time");
		time = sc.nextInt();
		
		if (time >= 6 && time <= 11) {
			System.out.println("Morning Mode Activated");
		} else if (time >= 12 && time <= 17) {
			System.out.println("Afternoon Mode Activated");
		} else if (time >= 18 && time <= 21) {
			System.out.println("Evening Mode Activated");
		} else {
			System.out.println("Night Mode Activated");
		}

	}

	public void checkDoorLock() {
		
//		System.out.println("Enter Door Time");
//		int time1 = sc.nextInt();

		if (time >= 22 && time <= 23 || time>= 0 && time <= 5) {
			System.out.println("Door Locked (Night Security ON)");
		} else
			System.out.println("Door Unlocked (Day Mode)");
	}

	public void runSystem()

	{
		SmartHomeAutomationSystem s = new SmartHomeAutomationSystem();
		s.checkTemperature();
		s.checkLight();
		s.checkTime();
		s.checkDoorLock();
	}

	public static void main(String[] args) {
		SmartHomeAutomationSystem s1 = new SmartHomeAutomationSystem();
		s1.runSystem();
	}
}
