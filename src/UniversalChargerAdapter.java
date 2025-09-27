public class UniversalChargerAdapter implements UsbCConnector {
    private final LegacyCharger legacy;

    public UniversalChargerAdapter(LegacyCharger legacy) {
        this.legacy = legacy;
    }

    @Override
    public void chargeWithUsbC() {
        legacy.legacyCharge();
    }
}

