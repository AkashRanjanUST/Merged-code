package com.costco.replatform.foundation.printrouter.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ShippingDocPrintDataTest {

    @Test
    void gettersAndSetters_coverAllFields() {
        ShippingDocPrintData data = new ShippingDocPrintData();

        data.setTitle("Shipping Manifest");
        data.setPackageId("PKG-001");
        data.setPackageType("BOX");
        data.setVendorName("Acme Supplies");
        data.setDate("2026-12-10");
        data.setDocumentNumber("DOC-9876");
        data.setLocation("WH-101");
        data.setAccountNumber("ACC-555");
        data.setRaNumber("RA-222");
        data.setItemNumber("ITM-12345");
        data.setItemDescription("Widget Pack");
        data.setSellUnits("10");
        data.setShippingCharge("15.50");
        data.setExtendedWeight("25.0");
        data.setItemBarcode("000123456789");
        data.setProductStatus("ACTIVE");
        data.setAction("SHIP");
        data.setRtv("RTV-01");
        data.setManager("Jane Doe");
        data.setLogLine("LOG-88");
        data.setCaseCount("5");
        data.setBoff("BOFF-02");
        data.setTotalWeightCases("125.0");
        data.setTotalSell("155.00");
        data.setControlTotal("170.50");
        data.setTotalDate("2026-12-10");
        data.setPageNumber("1 of 1");

        assertEquals("Shipping Manifest", data.getTitle());
        assertEquals("PKG-001", data.getPackageId());
        assertEquals("BOX", data.getPackageType());
        assertEquals("Acme Supplies", data.getVendorName());
        assertEquals("2026-12-10", data.getDate());
        assertEquals("DOC-9876", data.getDocumentNumber());
        assertEquals("WH-101", data.getLocation());
        assertEquals("ACC-555", data.getAccountNumber());
        assertEquals("RA-222", data.getRaNumber());
        assertEquals("ITM-12345", data.getItemNumber());
        assertEquals("Widget Pack", data.getItemDescription());
        assertEquals("10", data.getSellUnits());
        assertEquals("15.50", data.getShippingCharge());
        assertEquals("25.0", data.getExtendedWeight());
        assertEquals("000123456789", data.getItemBarcode());
        assertEquals("ACTIVE", data.getProductStatus());
        assertEquals("SHIP", data.getAction());
        assertEquals("RTV-01", data.getRtv());
        assertEquals("Jane Doe", data.getManager());
        assertEquals("LOG-88", data.getLogLine());
        assertEquals("5", data.getCaseCount());
        assertEquals("BOFF-02", data.getBoff());
        assertEquals("125.0", data.getTotalWeightCases());
        assertEquals("155.00", data.getTotalSell());
        assertEquals("170.50", data.getControlTotal());
        assertEquals("2026-12-10", data.getTotalDate());
        assertEquals("1 of 1", data.getPageNumber());
    }
}
