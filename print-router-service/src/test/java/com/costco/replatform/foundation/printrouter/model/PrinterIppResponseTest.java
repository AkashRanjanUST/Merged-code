package com.costco.replatform.foundation.printrouter.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PrinterIppResponseTest {

    @Test
    void gettersSettersAndToString_coverAllBranches() {
        PrinterIppResponse response = new PrinterIppResponse();

        response.setOk(true);
        response.setTransId("TXN-1001");
        response.setStatus(200);
        response.setMessage("Print job accepted");
        response.setPrinterName("Zebra-01");
        response.setPrinterIp("10.0.0.1");
        response.setPrintJobId(55);
        response.setPrintJobStatus("COMPLETED");

        assertTrue(response.isOk());
        assertEquals("TXN-1001", response.getTransId());
        assertEquals(200, response.getStatus());
        assertEquals("Print job accepted", response.getMessage());
        assertEquals("Zebra-01", response.getPrinterName());
        assertEquals("10.0.0.1", response.getPrinterIp());
        assertEquals(55, response.getPrintJobId());
        assertEquals("COMPLETED", response.getPrintJobStatus());

        // Cover setStatus(Integer) non-null branch
        response.setStatus(Integer.valueOf(202));
        assertEquals(202, response.getStatus());

        // Cover setStatus(Integer) null branch (retains previous status)
        response.setStatus((Integer) null);
        assertEquals(202, response.getStatus());

        String expectedToString = "PrinterIppResponse{" +
                "ok=true" +
                ", printerIp='10.0.0.1'" +
                ", transId='TXN-1001'" +
                ", status=202" +
                ", message='Print job accepted'" +
                ", printerName='Zebra-01'" +
                ", printJobId='55'" +
                ", printJobStatus='COMPLETED'" +
                '}';
        assertEquals(expectedToString, response.toString());
    }
}
