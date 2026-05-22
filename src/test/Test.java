package test;

import bean.ResidentVehicle;
import bean.Vehicle;
import bean.VisitorVehicle;
import exception.ParkingSlotNotAvailableException;
import exception.VehicleNotFoundException;
import service.ParkingManagement;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Test {
    public static void main(String[] args) throws IOException,ParkingSlotNotAvailableException,VehicleNotFoundException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int ch, ch1, ch2;
        String regNumber, ownerName;
        long mobileNumber;
        int flatNumber, visitingFlatNumber, inTime, outTime;
        ResidentVehicle rv;
        VisitorVehicle vv;
        ParkingManagement pm = new ParkingManagement();

        boolean parkingStatus;
            do {
                System.out.println("1.Resident Vehicle");
                System.out.println("2.Visitor Vehicle");
                System.out.println("3.Display vehicles parked");
                System.out.println("4.Exit");
                System.out.println("Enter your choice:");
                ch = Integer.parseInt(br.readLine());
                if (ch == 1) {
                    do {
                        System.out.println("1.Add New Resident Vehicle");
                        System.out.println("2.Count of Resident Vehicle Parked");
                        System.out.println("3.Exit");
                        System.out.println("Enter your choice:");
                        ch1 = Integer.parseInt(br.readLine());
                        if (ch1 == 1) {
                            System.out.println("Enter Registration Number,Owner Name,Mobile Number,Flat Number,Parking Status(true/false):");
                            regNumber = String.valueOf(br.readLine());
                            ownerName = String.valueOf(br.readLine());
                            mobileNumber = Long.parseLong(br.readLine());
                            flatNumber = Integer.parseInt(br.readLine());
                            parkingStatus = Boolean.parseBoolean(br.readLine());
                            rv = new ResidentVehicle(regNumber, ownerName, mobileNumber, flatNumber, parkingStatus);
                            pm.addVehicle(rv);
                            System.out.println("Resident Vehicle Added Successfully!");
                        } else if (ch1 == 2) {
                            System.out.println(pm.getParkedResidentVehicleCount());
                        } else if (ch1 == 3) {
                            System.out.println("Thanks for parking with us! You are redirected to the main menu!");
                            break;
                        } else {
                            System.out.println("Invalid choice!Try again");
                        }
                    } while (ch1 != 3);
                } else if (ch == 2) {
                    do {
                        System.out.println("1.Add New Visitor Vehicle");
                        System.out.println("2.Out time Entry");
                        System.out.println("3.Exit");
                        System.out.println("Enter your choice:");
                        ch2 = Integer.parseInt(br.readLine());
                        if (ch2 == 1) {
                            System.out.println("Enter Registration Number,Owner Name,Mobile Number,Visiting Flat Number,inTime:");
                            regNumber = br.readLine();
                            ownerName = br.readLine();
                            mobileNumber = Long.parseLong(br.readLine());
                            visitingFlatNumber = Integer.parseInt(br.readLine());
                            inTime = Integer.parseInt(br.readLine());
                            vv = new VisitorVehicle(regNumber, ownerName, mobileNumber, visitingFlatNumber, inTime);
                            pm.addVehicle(vv);
                            System.out.println("Visitor Vehicle Added Successfully!");
                        } else if (ch2 == 2) {
                            System.out.println("Enter registration number,out time:");
                            regNumber=br.readLine();
                            outTime = Integer.parseInt(br.readLine());
                            pm.setVisitorVehicleOutTime(regNumber,outTime);
                            System.out.println("Thanks for visiting!Redirecting");
                        } else if (ch2 == 3) {
                            System.out.println("Thanks for parking with us! You are redirected to the main menu!");
                            break;
                        } else {
                            System.out.println("Invalid choice!Try again");
                        }
                    } while (ch2 != 3);
                }
                else if(ch==3)
                {
                    pm.displayAllVehicles();
                }
                else if (ch == 4) {
                    System.out.println("Thanks for parking with us. Have a great day!");
                    break;
                } else {
                    System.out.println("Invalid choice!Try again");
                }
            } while (ch!= 4);
        }
    }


