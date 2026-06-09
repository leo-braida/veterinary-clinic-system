package com.veterinary;

public class VeterinaryService {
    private final String description;
    private final Double basePrice;

    private static VeterinaryService generalCheckUp;
    private static VeterinaryService wellnessExame;
    private static VeterinaryService corePolyvalentVaccination;

    public VeterinaryService(String description, Double basePrice) {
        this.description = description;
        this.basePrice = basePrice;
    }

    public static synchronized VeterinaryService getGeneralCheckUp() {
        if (generalCheckUp == null) {
            generalCheckUp = new VeterinaryService(
                "Standard medical evaluation by a primary care veterinarian to diagnose and treat non-emergency illnesses, minor injuries or general heath concerns.",
                80.00
            );
        }
        return generalCheckUp;
    }

    public static synchronized VeterinaryService getWellnessExame() {
        if (wellnessExame == null) {
            wellnessExame = new VeterinaryService(
                "Comprehensive physical examination for healthy pets, including weight tracking, nutritional counseling, heart/lung auscultation, and preventative care planning.",
                60.00
            );
        }
        return wellnessExame;
    }

    public static synchronized VeterinaryService getCorePolyvalentVaccination() {
        if (corePolyvalentVaccination == null) {
            corePolyvalentVaccination = new VeterinaryService(
                "Administration of the annual core polyvalent vaccine (V10 for dogs or FVRCP for cats) and brief physical wellness check.",
                100.00
            );
        }
        return corePolyvalentVaccination;
    }

    public String getDescription() {
        return description;
    }

    public Double getBasePrice() {
        return basePrice;
    }
}
