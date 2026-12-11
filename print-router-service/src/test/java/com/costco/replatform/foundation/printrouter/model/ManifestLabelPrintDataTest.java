package com.costco.replatform.foundation.printrouter.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ManifestLabelPrintDataTest {

    @Test
    void gettersAndSetters_coverAllFields() {
        ManifestLabelPrintData data = new ManifestLabelPrintData();

        data.setTitle("Manifest Label");
        data.setLoader("John Smith");
        data.setLoadNumber("LD-1001");
        data.setFreightBill("FB-2002");
        data.setShipTo("Warehouse 404");
        data.setPalletQuantity("12");
        data.setCartboardQuantity("30");
        data.setPieceQuantity("150");
        data.setBinQuantity("8");
        data.setWeightLb("1450.5");
        data.setManifestNumber("MAN-9009");
        data.setManifestBarcodeValue("990011223344");
        data.setHazmatInfo("NON-HAZMAT");
        data.setTrailerId("TRL-55");
        data.setSealNumber("SEAL-7788");
        data.setDate("2026-12-10");
        data.setTime("19:15:00");

        assertEquals("Manifest Label", data.getTitle());
        assertEquals("John Smith", data.getLoader());
        assertEquals("LD-1001", data.getLoadNumber());
        assertEquals("FB-2002", data.getFreightBill());
        assertEquals("Warehouse 404", data.getShipTo());
        assertEquals("12", data.getPalletQuantity());
        assertEquals("30", data.getCartboardQuantity());
        assertEquals("150", data.getPieceQuantity());
        assertEquals("8", data.getBinQuantity());
        assertEquals("1450.5", data.getWeightLb());
        assertEquals("MAN-9009", data.getManifestNumber());
        assertEquals("990011223344", data.getManifestBarcodeValue());
        assertEquals("NON-HAZMAT", data.getHazmatInfo());
        assertEquals("TRL-55", data.getTrailerId());
        assertEquals("SEAL-7788", data.getSealNumber());
        assertEquals("2026-12-10", data.getDate());
        assertEquals("19:15:00", data.getTime());
    }
}
