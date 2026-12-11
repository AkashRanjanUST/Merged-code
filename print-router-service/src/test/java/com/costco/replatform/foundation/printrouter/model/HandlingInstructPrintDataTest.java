package com.costco.replatform.foundation.printrouter.model;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class HandlingInstructPrintDataTest {

    @Test
    void gettersAndSetters_coverAllFields() {
        HandlingInstructPrintData data = new HandlingInstructPrintData();
        List<String> instructionsList = List.of("Keep refrigerated", "Handle with care");

        data.setPrintDate("2026-12-10");
        data.setPrintTime("19:17:00");
        data.setTitle("Special Handling Instructions");
        data.setItemNumber("ITM-554433");
        data.setReportNumber("RPT-101");
        data.setPageNumber("1 of 2");
        data.setReviewMessage("Review prior to loading");
        data.setNote("Fragile glass containers");
        data.setInstructions(instructionsList);
        data.setContactLabel("Warehouse Supervisor");
        data.setContactPhone("555-0199");
        data.setContactEmail("supervisor@example.com");
        data.setFooterText("Confidential - Internal Use Only");

        assertEquals("2026-12-10", data.getPrintDate());
        assertEquals("19:17:00", data.getPrintTime());
        assertEquals("Special Handling Instructions", data.getTitle());
        assertEquals("ITM-554433", data.getItemNumber());
        assertEquals("RPT-101", data.getReportNumber());
        assertEquals("1 of 2", data.getPageNumber());
        assertEquals("Review prior to loading", data.getReviewMessage());
        assertEquals("Fragile glass containers", data.getNote());
        assertEquals(instructionsList, data.getInstructions());
        assertEquals("Warehouse Supervisor", data.getContactLabel());
        assertEquals("555-0199", data.getContactPhone());
        assertEquals("supervisor@example.com", data.getContactEmail());
        assertEquals("Confidential - Internal Use Only", data.getFooterText());
    }
}
