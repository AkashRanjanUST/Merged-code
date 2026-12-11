package com.costco.replatform.foundation.printrouter.util;

import org.junit.jupiter.api.Test;

import java.lang.reflect.Constructor;

import static org.junit.jupiter.api.Assertions.*;

class PrintRouterIppRequestBuilderTest {

    @Test
    void createGetPrinterAttributesRequest_generatesValidRequest()
            throws Exception {

        byte[] request =
                PrintRouterIppRequestBuilder
                        .createGetPrinterAttributesRequest(
                                123,
                                "ipp://10.20.30.40/ipp/print");

        assertNotNull(request);

        assertTrue(request.length > 0);

        // IPP version 1.1
        assertEquals(0x01, request[0]);
        assertEquals(0x01, request[1]);

        // operation id 0x000B
        assertEquals(0x00, request[2]);
        assertEquals(0x0B, request[3]);

        // end-of-attributes marker
        assertEquals(0x03,
                request[request.length - 1]);
    }

    @Test
    void createGetPrinterAttributesRequest_containsRequestId()
            throws Exception {

        int requestId = 999;

        byte[] request =
                PrintRouterIppRequestBuilder
                        .createGetPrinterAttributesRequest(
                                requestId,
                                "ipp://10.20.30.40/ipp/print");

        int extractedRequestId =
                ((request[4] & 0xFF) << 24)
                        | ((request[5] & 0xFF) << 16)
                        | ((request[6] & 0xFF) << 8)
                        | (request[7] & 0xFF);

        assertEquals(
                requestId,
                extractedRequestId);
    }

    @Test
    void createGetPrinterAttributesRequest_containsPrinterUri()
            throws Exception {

        String printerUri =
                "ipp://10.20.30.40/ipp/print";

        byte[] request =
                PrintRouterIppRequestBuilder
                        .createGetPrinterAttributesRequest(
                                1,
                                printerUri);

        String requestText =
                new String(request);

        assertTrue(
                requestText.contains(printerUri));
    }

    @Test
    void constructorCoverage()
            throws Exception {

        Constructor<PrintRouterIppRequestBuilder> constructor =
                PrintRouterIppRequestBuilder.class
                        .getDeclaredConstructor();

        constructor.setAccessible(true);

        assertNotNull(
                constructor.newInstance());
    }
}