public class Main {
    public static void main(String[] args) {
        UsbCConnector usbC = new UsbCCharger();
        usbC.chargeWithUsbC();

        LegacyCharger micro = new MicroUsbCharger();
        LegacyCharger lightning = new LightningCharger();

        UsbCConnector microAdapter = new UniversalChargerAdapter(micro);
        UsbCConnector lightningAdapter = new UniversalChargerAdapter(lightning);

        microAdapter.chargeWithUsbC();
        lightningAdapter.chargeWithUsbC();
    }
}

