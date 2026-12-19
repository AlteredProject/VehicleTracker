package app.dtos.vehicle;

public record VehicleSummaryDTO(Long vehicleId, String registrationNumber, String status, String vin, String type, String make, String model, String variant, String chassisType, Integer modelYear, String color, String fuelType, Double engineVolume, Double enginePower, Float mileage) {
    public VehicleSummaryDTO(Long vehicleId, String registrationNumber, String make, String model, Integer modelYear, String type) {
        this(vehicleId, registrationNumber, null, null, type, make, model, null, null, modelYear, null, null, null, null, null);
    }
}