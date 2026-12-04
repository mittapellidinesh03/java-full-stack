package com.execeptionhandling;

import java.util.Scanner;

class InvalidLicenseNumberException extends Exception {

	public InvalidLicenseNumberException(String msg) {
		super(msg);
	}

}

class InvalidAgeRegistrationException extends Exception {
	public InvalidAgeRegistrationException(String msg) {
		super(msg);
	}
}

class IllegalArgumentException extends Exception {
	public IllegalArgumentException(String msg) {
		super(msg);
	}
}

class DrivingTestNotQualifiedException extends Exception {
	public DrivingTestNotQualifiedException(String msg) {
		super(msg);
	}
}

class InSuffiecientException extends Exception {
	public InSuffiecientException(String msg) {
		super(msg);
	}
}

public class VehicleRegistration {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		try {
			System.out.println("Enter a License Number:");
			String licenseNumber = sc.next();
			if (licenseNumber.length() != 8) {
				throw new InvalidLicenseNumberException("Enter a valid License Number");
			}
			System.out.println("enter your age:");
			int age = sc.nextInt();
			if (age < 18) {
				throw new InvalidAgeRegistrationException("your Age must be above 18 years...");
			}
			System.out.println("Are You Qualified Test?(True/False):");
			boolean isDriveTestQualified = sc.nextBoolean();
			if (!isDriveTestQualified) {
				throw new DrivingTestNotQualifiedException("Your Driving Test Not Qualified");
			}
			System.out.println("Enter your Amount Balance:");
			double amount = sc.nextDouble();
			if (amount < 1500) {
				throw new InSuffiecientException("InSuffient Amount Balance");
			}
		} catch (InvalidLicenseNumberException | InvalidAgeRegistrationException | DrivingTestNotQualifiedException
				| InSuffiecientException e) {
			e.printStackTrace();
		} finally {
			sc.close();
		}
		System.out.println("Thank You Visit Again");
	}

}
