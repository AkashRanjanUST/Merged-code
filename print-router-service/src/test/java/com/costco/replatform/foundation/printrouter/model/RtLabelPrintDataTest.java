package com.costco.replatform.foundation.printrouter.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class RtLabelPrintDataTest {

    @Test
    void gettersAndSetters_coverAllFields() {
        RtLabelPrintData data = new RtLabelPrintData();

        data.setItemDescription("Kirkland Signature Coffee");
        data.setItemNumber("ITM-778899");
        data.setBarcode("BC-123456");
        data.setBarcodeLabel("ITEM BARCODE");
        data.setBarcodeValue("123456789012");
        data.setQuantity("24");
        data.setDepartmentNumber("DEPT-14");
        data.setVendorNumber("VND-990");
        data.setRtd("RTD-05");
        data.setShipLocation("DEPOT-202");
        data.setShipId("SHP-443322");
        data.setWorkOrder("WO-8811");
        data.setWorkOrderBarcode("WOBC-5566");
        data.setWorkOrderBarcodeValue("5566778899");

        assertEquals("Kirkland Signature Coffee", data.getItemDescription());
        assertEquals("ITM-778899", data.getItemNumber());
        assertEquals("BC-123456", data.getBarcode());
        assertEquals("ITEM BARCODE", data.getBarcodeLabel());
        assertEquals("123456789012", data.getBarcodeValue());
        assertEquals("24", data.getQuantity());
        assertEquals("DEPT-14", data.getDepartmentNumber());
        assertEquals("VND-990", data.getVendorNumber());
        assertEquals("RTD-05", data.getRtd());
        assertEquals("DEPOT-202", data.getShipLocation());
        assertEquals("SHP-443322", data.getShipId());
        assertEquals("WO-8811", data.getWorkOrder());
        assertEquals("WOBC-5566", data.getWorkOrderBarcode());
        assertEquals("5566778899", data.getWorkOrderBarcodeValue());
    }
}
