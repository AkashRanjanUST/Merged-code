package com.costco.replatform.foundation.printrouter.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PrinterMetadataTest {

    @Test
    void gettersSettersAndToString_coverAllFields() {
        PrinterMetadata metadata = new PrinterMetadata();

        metadata.setPrinterName("Zebra-01");
        metadata.setShareName("ZEBRA_SHARE");
        metadata.setServer("PRINTSRV01");
        metadata.setLocation("01680/LA/WHS/MGROFC");
        metadata.setModel("ZDesigner ZT411");
        metadata.setPortName("IP_10.20.30.40");
        metadata.setIpAddress("10.20.30.40");

        assertEquals("Zebra-01", metadata.getPrinterName());
        assertEquals("ZEBRA_SHARE", metadata.getShareName());
        assertEquals("PRINTSRV01", metadata.getServer());
        assertEquals("01680/LA/WHS/MGROFC", metadata.getLocation());
        assertEquals("ZDesigner ZT411", metadata.getModel());
        assertEquals("IP_10.20.30.40", metadata.getPortName());
        assertEquals("10.20.30.40", metadata.getIpAddress());

        String expectedToString = "PrinterMetadata{" +
                "portName='IP_10.20.30.40'" +
                "ipAddress='10.20.30.40'" +
                "printerName='Zebra-01'" +
                ", shareName='ZEBRA_SHARE'" +
                ", server='PRINTSRV01'" +
                ", location='01680/LA/WHS/MGROFC'" +
                ", model='ZDesigner ZT411'" +
                '}';
        assertEquals(expectedToString, metadata.toString());
    }
}
