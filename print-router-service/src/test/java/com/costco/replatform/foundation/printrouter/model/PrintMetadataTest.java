package com.costco.replatform.foundation.printrouter.model;

import com.costco.replatform.foundation.printrouter.common.enums.DocumentType;
import com.costco.replatform.foundation.printrouter.common.enums.PrintType;
import com.costco.replatform.foundation.printrouter.common.enums.PrinterType;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PrintMetadataTest {

    @Test
    void gettersAndSetters_coverAllFields() {
        PrintMetadata metadata = new PrintMetadata();

        metadata.setTrackingId("TRK-001");
        metadata.setRequestTime("2026-12-11T12:00:00Z");
        metadata.setRequestedUser("jdoe");
        metadata.setDocumentName("label.zpl");
        metadata.setDocumentType(DocumentType.ZPL);
        metadata.setPrintType(PrintType.SHIPPING_LABEL);
        metadata.setPrintPreview(Boolean.TRUE);
        metadata.setPrinterType(PrinterType.ZEBRA);
        metadata.setCopies(2);
        metadata.setItemNo(101);
        metadata.setLocationId("LOC-101");
        metadata.setWarehouseId("WH-01680");
        metadata.setFilecontent("^XA^XZ");

        assertEquals("TRK-001", metadata.getTrackingId());
        assertEquals("2026-12-11T12:00:00Z", metadata.getRequestTime());
        assertEquals("jdoe", metadata.getRequestedUser());
        assertEquals("label.zpl", metadata.getDocumentName());
        assertEquals(DocumentType.ZPL, metadata.getDocumentType());
        assertEquals(PrintType.SHIPPING_LABEL, metadata.getPrintType());
        assertTrue(metadata.getPrintPreview());
        assertEquals(PrinterType.ZEBRA, metadata.getPrinterType());
        assertEquals(2, metadata.getCopies());
        assertEquals(101, metadata.getItemNo());
        assertEquals("LOC-101", metadata.getLocationId());
        assertEquals("WH-01680", metadata.getWarehouseId());
        assertEquals("^XA^XZ", metadata.getFilecontent());
    }
}
