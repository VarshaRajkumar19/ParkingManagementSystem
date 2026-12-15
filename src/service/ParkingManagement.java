package service;

import bean.ResidentVehicle;
import bean.Vehicle;
import bean.VisitorVehicle;
import exception.ParkingSlotNotAvailableException;
import exception.VehicleNotFoundException;

import java.util.ArrayList;

public class ParkingManagement{
    ArrayList<Vehicle> v = new ArrayList<>();
    public String addVehicle(Vehicle vehicle) throws ParkingSlotNotAvailableException
    {
        if(v.size()<10)
        {
            v.add(vehicle);
            return "Vehicle parked at Parking Slot no :"+v.size();
        }
            throw new ParkingSlotNotAvailableException("No Parking Slots Available!");
    }
    public String setVisitorVehicleOutTime(String regNumber, int outTime)  throws VehicleNotFoundException {

        for (Vehicle a : v) {
            if (a.getRegNumber().equals(regNumber) && a instanceof VisitorVehicle) {
                ((VisitorVehicle) a).setOutTime(outTime);
                v.remove(a);
                return "Vehicle with Reg Number " + regNumber + " updated successfully";
            }
        }

        throw new VehicleNotFoundException("Searched Vehicle Not Found: " + regNumber);
    }

    public int getParkedResidentVehicleCount(){
        int c=0;
        for(Vehicle a:v){
            if(a instanceof ResidentVehicle && ((ResidentVehicle) a).isParkingStatus()){
                c+=1;
            }
        }
        return c;
    }
    public void displayAllVehicles(){
        if (v.isEmpty()) {
            System.out.println("No vehicles are parked");
        }
        else {
            for (Vehicle a :v) {
                System.out.println("Registration Number:" + a.getRegNumber()+"\tOwner Name:" + a.getOwnerName()+"\tMobile Number:" + a.getMobileNumber());
            }
        }
    }
}
