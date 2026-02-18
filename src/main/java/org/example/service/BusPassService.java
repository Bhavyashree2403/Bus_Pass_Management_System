package org.example.service;

import org.example.model.Bus_Pass;
import org.example.model.PassStatus;
import org.example.model.PassType;
import org.example.model.Passenger;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class BussPassService {
    private List<Bus_Pass> busPasses = new ArrayList<>();

    // Issue New Bus Pass
    public Bus_Pass issuePass(int passId, PassType passType, Passenger passenger) {

        double fare = calculateFare(passType);
        LocalDate issueDate = LocalDate.now();
        LocalDate expiryDate = issueDate.plusMonths(1);

        Bus_Pass busPass = new Bus_Pass(
                passId,
                passType,
                issueDate,
                expiryDate,
                fare,
                PassStatus.ACTIVE,
                passenger
        );

        busPasses.add(busPass);
        return busPass;
    }

    // Calculate Fare Based on Pass Type
    private double calculateFare(PassType passType) {
        switch (passType) {
            case STUDENT:
                return 300;
            case EMPLOYEE:
                return 600;
            case SENIOR_CITIZEN:
                return 200;
            default:
                return 0;
        }
    }

    // Renew Bus Pass
    public void renewPass(int passId) {
        for (Bus_Pass pass : busPasses) {
            if (pass.getPassId() == passId) {
                pass.setIssueDate(LocalDate.now());
                pass.setExpiryDate(LocalDate.now().plusMonths(1));
                pass.setStatus(PassStatus.ACTIVE);
                break;
            }
        }
    }

    // View All Bus Passes
    public List<Bus_Pass> getAllBusPasses() {
        return busPasses;
    }
}
