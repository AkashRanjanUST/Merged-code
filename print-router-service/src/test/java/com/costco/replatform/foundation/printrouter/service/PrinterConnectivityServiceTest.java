package com.costco.replatform.foundation.printrouter.service;

import com.costco.replatform.foundation.printrouter.config.PrinterIppProperties;
import com.costco.replatform.foundation.printrouter.model.PrinterIppResponse;
import com.costco.replatform.foundation.printrouter.security.JasyptEncryptor;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.test.util.ReflectionTestUtils;

import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;


class PrinterConnectivityServiceTest {

    private PrinterConnectivityService service;

    private PrinterIppProperties properties;

    private JasyptEncryptor encryptor;

    private ActiveDirectoryDiscoveryService discoveryService;

    @BeforeEach
    void setUp() {

        properties =
                new PrinterIppProperties();

        discoveryService =
                mock(ActiveDirectoryDiscoveryService.class);

        encryptor =
                mock(JasyptEncryptor.class);

        service =
                new PrinterConnectivityService(
                        properties,
                        discoveryService,
                        encryptor);
    }

    @Test
    void isBlank_null_returnsTrue() throws Exception {

        Method method =
                PrinterConnectivityService.class
                        .getDeclaredMethod(
                                "isBlank",
                                String.class);

        method.setAccessible(true);

        Boolean result =
                (Boolean) method.invoke(
                        service,
                        (String) null);

        assertTrue(result);
    }

    @Test
    void isBlank_empty_returnsTrue() throws Exception {

        Method method =
                PrinterConnectivityService.class
                        .getDeclaredMethod(
                                "isBlank",
                                String.class);

        method.setAccessible(true);

        Boolean result =
                (Boolean) method.invoke(
                        service,
                        "");

        assertTrue(result);
    }

    @Test
    void isBlank_spaces_returnsTrue() throws Exception {

        Method method =
                PrinterConnectivityService.class
                        .getDeclaredMethod(
                                "isBlank",
                                String.class);

        method.setAccessible(true);

        Boolean result =
                (Boolean) method.invoke(
                        service,
                        "   ");

        assertTrue(result);
    }

    @Test
    void isBlank_value_returnsFalse() throws Exception {

        Method method =
                PrinterConnectivityService.class
                        .getDeclaredMethod(
                                "isBlank",
                                String.class);

        method.setAccessible(true);

        Boolean result =
                (Boolean) method.invoke(
                        service,
                        "ABC");

        assertFalse(result);
    }

    @Test
    void getDocumentBytes_pdf() throws Exception {

        Method method =
                PrinterConnectivityService.class
                        .getDeclaredMethod(
                                "getDocumentBytes",
                                String.class,
                                String.class);

        method.setAccessible(true);

        byte[] result =
                (byte[]) method.invoke(
                        service,
                        "PDF",
                        "ABC");

        assertArrayEquals(
                "ABC".getBytes(StandardCharsets.ISO_8859_1),
                result);
    }

    @Test
    void getDocumentBytes_zpl() throws Exception {

        Method method =
                PrinterConnectivityService.class
                        .getDeclaredMethod(
                                "getDocumentBytes",
                                String.class,
                                String.class);

        method.setAccessible(true);

        byte[] result =
                (byte[]) method.invoke(
                        service,
                        "ZPL",
                        "^XA");

        assertArrayEquals(
                "^XA".getBytes(StandardCharsets.UTF_8),
                result);
    }

    @Test
    void getDocumentBytes_unknownType() throws Exception {

        Method method =
                PrinterConnectivityService.class
                        .getDeclaredMethod(
                                "getDocumentBytes",
                                String.class,
                                String.class);

        method.setAccessible(true);

        byte[] result =
                (byte[]) method.invoke(
                        service,
                        "UNKNOWN",
                        "DATA");

        assertArrayEquals(
                "DATA".getBytes(StandardCharsets.UTF_8),
                result);
    }

    @Test
    void getJobStateDescription_null() throws Exception {

        Method method =
                PrinterConnectivityService.class
                        .getDeclaredMethod(
                                "getJobStateDescription",
                                Integer.class);

        method.setAccessible(true);

        String result =
                (String) method.invoke(
                        service,
                        new Object[]{null});

        assertNull(result);
    }

    @Test
    void getJobStateDescription_pending() throws Exception {

        assertEquals(
                "PENDING",
                invokeJobStateDescription(3));
    }

    @Test
    void getJobStateDescription_pendingHeld() throws Exception {

        assertEquals(
                "PENDING_HELD",
                invokeJobStateDescription(4));
    }

    @Test
    void getJobStateDescription_processing() throws Exception {

        assertEquals(
                "PROCESSING",
                invokeJobStateDescription(5));
    }

    @Test
    void getJobStateDescription_stopped() throws Exception {

        assertEquals(
                "STOPPED",
                invokeJobStateDescription(6));
    }

    @Test
    void getJobStateDescription_cancelled() throws Exception {

        assertEquals(
                "CANCELED",
                invokeJobStateDescription(7));
    }

    @Test
    void getJobStateDescription_aborted() throws Exception {

        assertEquals(
                "ABORTED",
                invokeJobStateDescription(8));
    }

    @Test
    void getJobStateDescription_completed() throws Exception {

        assertEquals(
                "COMPLETED",
                invokeJobStateDescription(9));
    }

    @Test
    void getJobStateDescription_unknown() throws Exception {

        assertEquals(
                "UNKNOWN(99)",
                invokeJobStateDescription(99));
    }

    @Test
    void getFailureHttpStatus_404() throws Exception {

        PrinterIppResponse response =
                new PrinterIppResponse();

        response.setStatus(404);

        Method method =
                PrinterConnectivityService.class
                        .getDeclaredMethod(
                                "getFailureHttpStatus",
                                PrinterIppResponse.class);

        method.setAccessible(true);

        Integer result =
                (Integer) method.invoke(
                        service,
                        response);

        assertEquals(404, result);
    }

    @Test
    void getFailureHttpStatus_500() throws Exception {

        PrinterIppResponse response =
                new PrinterIppResponse();

        response.setStatus(500);

        Method method =
                PrinterConnectivityService.class
                        .getDeclaredMethod(
                                "getFailureHttpStatus",
                                PrinterIppResponse.class);

        method.setAccessible(true);

        Integer result =
                (Integer) method.invoke(
                        service,
                        response);

        assertEquals(500, result);
    }

    @Test
    void getFailureHttpStatus_returnsBadGateway() throws Exception {

        PrinterIppResponse response =
                new PrinterIppResponse();

        response.setStatus(200);

        Method method =
                PrinterConnectivityService.class
                        .getDeclaredMethod(
                                "getFailureHttpStatus",
                                PrinterIppResponse.class);

        method.setAccessible(true);

        Integer result =
                (Integer) method.invoke(
                        service,
                        response);

        assertEquals(
                HttpStatus.BAD_GATEWAY.value(),
                result);
    }

    @Test
    void buildPrinterResponse_success() throws Exception {

        Method method =
                PrinterConnectivityService.class
                        .getDeclaredMethod(
                                "buildPrinterResponse",
                                int.class,
                                Integer.class,
                                int.class,
                                String.class,
                                boolean.class,
                                Integer.class);

        method.setAccessible(true);

        PrinterIppResponse response =
                (PrinterIppResponse) method.invoke(
                        service,
                        200,
                        0,
                        1,
                        "Success",
                        true,
                        1001);

        assertTrue(response.isOk());
        assertEquals(200, response.getStatus());
        assertEquals("Success", response.getMessage());
        assertEquals(1001, response.getPrintJobId());
    }


    @Test
    void extractJobStateOfJobStatusRequest_notFound()
            throws Exception {

        Method method =
                PrinterConnectivityService.class
                        .getDeclaredMethod(
                                "extractJobStateOfJobStatusRequest",
                                byte[].class);

        method.setAccessible(true);

        byte[] response =
                "some text".getBytes(StandardCharsets.ISO_8859_1);

        Integer result =
                (Integer) method.invoke(
                        service,
                        (Object) response);

        assertNull(result);
    }

    @Test
    void getIppStatusDescription_success()
            throws Exception {

        Method method =
                PrinterConnectivityService.class
                        .getDeclaredMethod(
                                "getIppStatusDescription",
                                int.class);

        method.setAccessible(true);

        String result =
                (String) method.invoke(
                        service,
                        0x0000);

        assertEquals(
                "successful-ok",
                result);
    }

    @Test
    void getIppStatusDescription_clientError()
            throws Exception {

        Method method =
                PrinterConnectivityService.class
                        .getDeclaredMethod(
                                "getIppStatusDescription",
                                int.class);

        method.setAccessible(true);

        String result =
                (String) method.invoke(
                        service,
                        0x0400);

        assertEquals(
                "client-error-bad-request",
                result);
    }

    @Test
    void getIppStatusDescription_serverError()
            throws Exception {

        Method method =
                PrinterConnectivityService.class
                        .getDeclaredMethod(
                                "getIppStatusDescription",
                                int.class);

        method.setAccessible(true);

        String result =
                (String) method.invoke(
                        service,
                        0x0500);

        assertEquals(
                "server-error-internal-error",
                result);
    }

    @Test
    void getIppStatusDescription_unknown()
            throws Exception {

        Method method =
                PrinterConnectivityService.class
                        .getDeclaredMethod(
                                "getIppStatusDescription",
                                int.class);

        method.setAccessible(true);

        String result =
                (String) method.invoke(
                        service,
                        9999);

        assertTrue(
                result.startsWith("unknown-ipp-status"));
    }

    @ParameterizedTest
    @CsvSource({
            "0x0000, successful-ok",
            "0x0001, successful-ok-ignored-or-substituted-attributes",
            "0x0002, successful-ok-conflicting-attributes",
            "0x0400, client-error-bad-request",
            "0x0401, client-error-forbidden",
            "0x0402, client-error-not-authenticated",
            "0x0403, client-error-not-authorized",
            "0x0404, client-error-not-possible",
            "0x0406, client-error-not-found",
            "0x040A, client-error-document-format-not-supported",
            "0x0500, server-error-internal-error",
            "0x0501, server-error-operation-not-supported",
            "0x0502, server-error-service-unavailable",
            "0x0503, server-error-version-not-supported",
            "0x0999, unknown-ipp-status-0x0999"
    })
    void getIppStatusDescription_allCodes(String hexCode, String expected) throws Exception {
        int code = Integer.decode(hexCode);
        Method method = PrinterConnectivityService.class
                .getDeclaredMethod("getIppStatusDescription", int.class);
        method.setAccessible(true);

        assertEquals(expected, method.invoke(service, code));
    }

    @Test
    @SuppressWarnings("unchecked")
    void doPrint_coversSuccessFailureAndValidationBranches() throws Exception {
        populateValidProperties();
        ReflectionTestUtils.setField(service, "domainName", "CORP");
        ReflectionTestUtils.setField(service, "printerAuthUserName", "svc_print");
        ReflectionTestUtils.setField(service, "printerAuthPassword", "secret");

        // 1. Null metadata element in list -> returns initialized ApiResponse
        com.costco.replatform.foundation.printrouter.model.ApiResponse<com.costco.replatform.foundation.printrouter.model.PrintRouteResponse> emptyRes =
                service.doPrint(1, "doc", "ZPL", "trk1", "^XA^XZ", java.util.Collections.singletonList(null), 1);
        assertNotNull(emptyRes);
        assertNotNull(emptyRes.getResponse());

        // 2. Invalid IP addresses (null, "", "EMPTY") -> throws PrintRouteInvalidArgumentException
        for (String badIp : new String[]{null, "", "EMPTY"}) {
            com.costco.replatform.foundation.printrouter.model.PrinterMetadata badMeta =
                    new com.costco.replatform.foundation.printrouter.model.PrinterMetadata();
            badMeta.setPrinterName("Zebra-01");
            badMeta.setIpAddress(badIp);

            assertThrows(com.costco.replatform.foundation.printrouter.exception.PrintRouteInvalidArgumentException.class,
                    () -> service.doPrint(1, "doc", "ZPL", "trk1", "^XA^XZ", java.util.List.of(badMeta), 1));
        }

        // Mock HttpClient purely in memory
        java.net.http.HttpClient.Builder mockBuilder =
                mock(java.net.http.HttpClient.Builder.class, org.mockito.Mockito.RETURNS_SELF);
        java.net.http.HttpClient mockClient = mock(java.net.http.HttpClient.class);
        java.net.http.HttpResponse<byte[]> mockHttpResponse = mock(java.net.http.HttpResponse.class);

        org.mockito.Mockito.when(mockBuilder.build()).thenReturn(mockClient);
        org.mockito.Mockito.when(mockClient.send(
                        org.mockito.ArgumentMatchers.any(),
                        org.mockito.ArgumentMatchers.any(java.net.http.HttpResponse.BodyHandler.class)))
                .thenReturn(mockHttpResponse);
        org.mockito.Mockito.when(mockHttpResponse.headers())
                .thenReturn(java.net.http.HttpHeaders.of(java.util.Map.of("Content-Type", java.util.List.of("application/ipp")), (a, b) -> true));

        com.costco.replatform.foundation.printrouter.model.PrinterMetadata validMeta =
                new com.costco.replatform.foundation.printrouter.model.PrinterMetadata();
        validMeta.setPrinterName("Zebra-01");
        validMeta.setIpAddress("10.0.0.1");
        validMeta.setLocation("LOC-101");

        try (org.mockito.MockedStatic<java.net.http.HttpClient> httpClientStatic =
                     org.mockito.Mockito.mockStatic(java.net.http.HttpClient.class)) {

            httpClientStatic.when(java.net.http.HttpClient::newBuilder).thenReturn(mockBuilder);

            // 3. Happy path: HTTP 200 + IPP 0x0000 + requestId=1 + job-id=55 + job-state=9 (COMPLETED)
            org.mockito.Mockito.when(mockHttpResponse.statusCode()).thenReturn(200);
            org.mockito.Mockito.when(mockHttpResponse.body()).thenReturn(new byte[]{
                    0x01, 0x01, 0x00, 0x00, 0x00, 0x00, 0x00, 0x01,
                    0x21, 0x00, 0x06, 'j', 'o', 'b', '-', 'i', 'd', 0x00, 0x04, 0x00, 0x00, 0x00, 0x37,
                    0x23, 0x00, 0x09, 'j', 'o', 'b', '-', 's', 't', 'a', 't', 'e', 0x00, 0x04, 0x00, 0x00, 0x00, 0x09,
                    0x03, 0x00, 0x00
            });

            var okResult = service.doPrint(1, "doc", "ZPL", "trk1", "^XA^XZ", java.util.List.of(validMeta), 2);
            assertTrue(okResult.isSuccess());
            assertEquals("Zebra-01", okResult.getResponse().getPrinterName());
            assertEquals("10.0.0.1", okResult.getResponse().getPrinterIp());
            assertEquals("LOC-101", okResult.getResponse().getLocationId());
            assertEquals(55, okResult.getResponse().getPrintJobId());
            assertEquals("COMPLETED", okResult.getResponse().getPrintStatus());

            // 4. HTTP 401 inside sendPrintRequest -> returns failure -> wrapped in PrintRouteException
            org.mockito.Mockito.when(mockHttpResponse.statusCode()).thenReturn(401);
            org.mockito.Mockito.when(mockHttpResponse.body()).thenReturn("Unauthorized".getBytes(StandardCharsets.UTF_8));
            assertThrows(com.costco.replatform.foundation.printrouter.exception.PrintRouteException.class,
                    () -> service.doPrint(1, "doc", "ZPL", "trk1", "^XA^XZ", java.util.List.of(validMeta), 1));

            // 5. HTTP 200 + IPP Rejected (0x0400) -> sendPrintRequest returns failure -> wrapped in PrintRouteException
            org.mockito.Mockito.when(mockHttpResponse.statusCode()).thenReturn(200);
            org.mockito.Mockito.when(mockHttpResponse.body()).thenReturn(new byte[]{0x01, 0x01, 0x04, 0x00, 0x00, 0x00, 0x00, 0x01});
            assertThrows(com.costco.replatform.foundation.printrouter.exception.PrintRouteException.class,
                    () -> service.doPrint(1, "doc", "ZPL", "trk1", "^XA^XZ", java.util.List.of(validMeta), 1));
        }
    }

    @Test
    @SuppressWarnings("unchecked")
    void doStatusCheck_coversSuccessFailureAndInventoryBranches() throws Exception {
        populateValidProperties();
        ReflectionTestUtils.setField(service, "domainName", "CORP");
        ReflectionTestUtils.setField(service, "printerAuthUserName", "svc_print");
        ReflectionTestUtils.setField(service, "printerAuthPassword", "secret");

        String printerName = "Zebra-01";
        String printerIp = "10.0.0.1";

        // 1. approvedPrinterIp: null inventory -> PrintStatusCheckException
        org.mockito.Mockito.when(discoveryService.discoverPrintersByLocation(null)).thenReturn(null);
        assertThrows(com.costco.replatform.foundation.printrouter.exception.PrintStatusCheckException.class,
                () -> service.doStatusCheck(1, printerName, 55, printerIp));

        // 2. approvedPrinterIp: failed inventory -> PrintStatusCheckException
        org.mockito.Mockito.when(discoveryService.discoverPrintersByLocation(null))
                .thenReturn(com.costco.replatform.foundation.printrouter.model.ApiResponse.failures("ERR", "Failed", 500));
        assertThrows(com.costco.replatform.foundation.printrouter.exception.PrintStatusCheckException.class,
                () -> service.doStatusCheck(1, printerName, 55, printerIp));

        // 3. approvedPrinterIp: null response body -> PrintStatusCheckException
        org.mockito.Mockito.when(discoveryService.discoverPrintersByLocation(null))
                .thenReturn(com.costco.replatform.foundation.printrouter.model.ApiResponse.ok(null));
        assertThrows(com.costco.replatform.foundation.printrouter.exception.PrintStatusCheckException.class,
                () -> service.doStatusCheck(1, printerName, 55, printerIp));

        // 4. approvedPrinterIp: null printerList -> PrintStatusCheckException
        com.costco.replatform.foundation.printrouter.model.ActiveDirectoryDiscoveryResponse nullListResp =
                new com.costco.replatform.foundation.printrouter.model.ActiveDirectoryDiscoveryResponse();
        nullListResp.setPrinterList(null);
        org.mockito.Mockito.when(discoveryService.discoverPrintersByLocation(null))
                .thenReturn(com.costco.replatform.foundation.printrouter.model.ApiResponse.ok(nullListResp));
        assertThrows(com.costco.replatform.foundation.printrouter.exception.PrintStatusCheckException.class,
                () -> service.doStatusCheck(1, printerName, 55, printerIp));

        // 5. approvedPrinterIp: non-matching items -> IllegalArgumentException (covers lambda$approvedPrinterIp$0 & $1)
        com.costco.replatform.foundation.printrouter.model.PrinterMetadata wrongNameMeta =
                new com.costco.replatform.foundation.printrouter.model.PrinterMetadata();
        wrongNameMeta.setPrinterName("Other-Printer");
        wrongNameMeta.setIpAddress(printerIp);

        com.costco.replatform.foundation.printrouter.model.PrinterMetadata wrongIpMeta =
                new com.costco.replatform.foundation.printrouter.model.PrinterMetadata();
        wrongIpMeta.setPrinterName(printerName);
        wrongIpMeta.setIpAddress("10.0.0.99");

        com.costco.replatform.foundation.printrouter.model.PrinterMetadata nullNameMeta =
                new com.costco.replatform.foundation.printrouter.model.PrinterMetadata();
        nullNameMeta.setPrinterName(null);
        nullNameMeta.setIpAddress(printerIp);

        com.costco.replatform.foundation.printrouter.model.ActiveDirectoryDiscoveryResponse mismatchInventory =
                new com.costco.replatform.foundation.printrouter.model.ActiveDirectoryDiscoveryResponse();
        mismatchInventory.setPrinterList(java.util.Arrays.asList(null, nullNameMeta, wrongNameMeta, wrongIpMeta));
        org.mockito.Mockito.when(discoveryService.discoverPrintersByLocation(null))
                .thenReturn(com.costco.replatform.foundation.printrouter.model.ApiResponse.ok(mismatchInventory));

        assertThrows(IllegalArgumentException.class,
                () -> service.doStatusCheck(1, printerName, 55, printerIp));

        // Setup valid approved inventory
        com.costco.replatform.foundation.printrouter.model.PrinterMetadata validMeta =
                new com.costco.replatform.foundation.printrouter.model.PrinterMetadata();
        validMeta.setPrinterName(printerName);
        validMeta.setIpAddress(printerIp);

        com.costco.replatform.foundation.printrouter.model.ActiveDirectoryDiscoveryResponse validInventory =
                new com.costco.replatform.foundation.printrouter.model.ActiveDirectoryDiscoveryResponse();
        validInventory.setPrinterList(java.util.List.of(validMeta));
        org.mockito.Mockito.when(discoveryService.discoverPrintersByLocation(null))
                .thenReturn(com.costco.replatform.foundation.printrouter.model.ApiResponse.ok(validInventory));

        // Mock HttpClient purely in memory
        java.net.http.HttpClient.Builder mockBuilder =
                mock(java.net.http.HttpClient.Builder.class, org.mockito.Mockito.RETURNS_SELF);
        java.net.http.HttpClient mockClient = mock(java.net.http.HttpClient.class);
        java.net.http.HttpResponse<byte[]> mockHttpResponse = mock(java.net.http.HttpResponse.class);

        org.mockito.Mockito.when(mockBuilder.build()).thenReturn(mockClient);
        org.mockito.Mockito.when(mockClient.send(
                        org.mockito.ArgumentMatchers.any(),
                        org.mockito.ArgumentMatchers.any(java.net.http.HttpResponse.BodyHandler.class)))
                .thenReturn(mockHttpResponse);

        try (org.mockito.MockedStatic<java.net.http.HttpClient> httpClientStatic =
                     org.mockito.Mockito.mockStatic(java.net.http.HttpClient.class)) {

            httpClientStatic.when(java.net.http.HttpClient::newBuilder).thenReturn(mockBuilder);

            // 6. Happy path: HTTP 200 + IPP 0x0000 + job-state=9 (COMPLETED)
            org.mockito.Mockito.when(mockHttpResponse.statusCode()).thenReturn(200);
            org.mockito.Mockito.when(mockHttpResponse.body()).thenReturn(new byte[]{
                    0x01, 0x01, 0x00, 0x00, 0x00, 0x00, 0x00, 0x01,
                    'j', 'o', 'b', '-', 's', 't', 'a', 't', 'e', 0x00, 0x04, 0x00, 0x00, 0x00, 0x09
            });

            var okResult = service.doStatusCheck(1, printerName, 55, printerIp);
            assertTrue(okResult.isSuccess());
            assertEquals("COMPLETED", okResult.getResponse().getPrintJobStatus());
            assertEquals(printerName, okResult.getResponse().getPrinterName());
            assertEquals(printerIp, okResult.getResponse().getPrinterIp());
            assertEquals(55, okResult.getResponse().getPrintJobId());

            // 7. IPP rejected (0x0400) -> sendPrintJobStatusRequest returns failure -> PrintStatusCheckInvalidResponseException
            org.mockito.Mockito.when(mockHttpResponse.body())
                    .thenReturn(new byte[]{0x01, 0x01, 0x04, 0x00, 0x00, 0x00, 0x00, 0x01});
            assertThrows(com.costco.replatform.foundation.printrouter.exception.PrintStatusCheckInvalidResponseException.class,
                    () -> service.doStatusCheck(1, printerName, 55, printerIp));

            // 8. IOException during client.send -> wrapped in PrintStatusCheckException
            org.mockito.Mockito.when(mockClient.send(org.mockito.ArgumentMatchers.any(), org.mockito.ArgumentMatchers.any()))
                    .thenThrow(new java.io.IOException("Connection reset"));
            assertThrows(com.costco.replatform.foundation.printrouter.exception.PrintStatusCheckException.class,
                    () -> service.doStatusCheck(1, printerName, 55, printerIp));
        }
    }



    @Test
    void processResponse_allBranches() throws Exception {
        Method method = PrinterConnectivityService.class
                .getDeclaredMethod("processResponse", java.net.http.HttpResponse.class, int.class, String.class);
        method.setAccessible(true);

        @SuppressWarnings("unchecked")
        java.net.http.HttpResponse<byte[]> mockResponse = mock(java.net.http.HttpResponse.class);

        // 1. 401 Unauthorized (with and without WWW-Authenticate header)
        org.mockito.Mockito.when(mockResponse.statusCode()).thenReturn(401);
        org.mockito.Mockito.when(mockResponse.headers())
                .thenReturn(java.net.http.HttpHeaders.of(java.util.Map.of("WWW-Authenticate", java.util.List.of("Basic")), (a, b) -> true));
        PrinterIppResponse res401 = (PrinterIppResponse) method.invoke(service, mockResponse, 1, "PRINT_REQUEST");
        assertFalse(res401.isOk());
        assertTrue(res401.getMessage().contains("Basic"));

        // 2. 403 Forbidden
        org.mockito.Mockito.when(mockResponse.statusCode()).thenReturn(403);
        PrinterIppResponse res403 = (PrinterIppResponse) method.invoke(service, mockResponse, 1, "PRINT_REQUEST");
        assertEquals(403, res403.getStatus());

        // 3. 404 Not Found
        org.mockito.Mockito.when(mockResponse.statusCode()).thenReturn(404);
        PrinterIppResponse res404 = (PrinterIppResponse) method.invoke(service, mockResponse, 1, "PRINT_REQUEST");
        assertEquals(404, res404.getStatus());

        // 4. 500 Server Error (< 200 or >= 300)
        org.mockito.Mockito.when(mockResponse.statusCode()).thenReturn(500);
        PrinterIppResponse res500 = (PrinterIppResponse) method.invoke(service, mockResponse, 1, "PRINT_REQUEST");
        assertEquals(500, res500.getStatus());

        // 5. 200 OK with null or short body (< 8 bytes)
        org.mockito.Mockito.when(mockResponse.statusCode()).thenReturn(200);
        org.mockito.Mockito.when(mockResponse.body()).thenReturn(null);
        assertFalse(((PrinterIppResponse) method.invoke(service, mockResponse, 1, "PRINT_REQUEST")).isOk());

        org.mockito.Mockito.when(mockResponse.body()).thenReturn(new byte[]{0x01, 0x01});
        assertFalse(((PrinterIppResponse) method.invoke(service, mockResponse, 1, "PRINT_REQUEST")).isOk());

        // 6. 200 OK with Request ID mismatch (expected 1, received 2)
        byte[] mismatchBody = new byte[]{0x01, 0x01, 0x00, 0x00, 0x00, 0x00, 0x00, 0x02};
        org.mockito.Mockito.when(mockResponse.body()).thenReturn(mismatchBody);
        PrinterIppResponse resMismatch = (PrinterIppResponse) method.invoke(service, mockResponse, 1, "PRINT_REQUEST");
        assertTrue(resMismatch.getMessage().contains("mismatch"));

        // 7. 200 OK + IPP Rejected (0x0400)
        byte[] rejectedBody = new byte[]{0x01, 0x01, 0x04, 0x00, 0x00, 0x00, 0x00, 0x01};
        org.mockito.Mockito.when(mockResponse.body()).thenReturn(rejectedBody);
        PrinterIppResponse resRejected = (PrinterIppResponse) method.invoke(service, mockResponse, 1, "PRINT_REQUEST");
        assertFalse(resRejected.isOk());
        assertTrue(resRejected.getMessage().contains("Print job rejected"));

        // 8. 200 OK + IPP Accepted (0x0000) for PRINT_REQUEST (no job-state -> jobState == null)
        byte[] acceptedNoState = new byte[]{0x01, 0x01, 0x00, 0x00, 0x00, 0x00, 0x00, 0x01, 0x03};
        org.mockito.Mockito.when(mockResponse.body()).thenReturn(acceptedNoState);
        PrinterIppResponse resAcceptedPrint = (PrinterIppResponse) method.invoke(service, mockResponse, 1, "PRINT_REQUEST");
        assertTrue(resAcceptedPrint.isOk());
        assertNull(resAcceptedPrint.getPrintJobStatus());

        // 9. 200 OK + IPP Accepted (0x0000) for STATUS_REQUEST (with job-state = 9 -> COMPLETED)
        byte[] acceptedStatus = new byte[]{
                0x01, 0x01, 0x00, 0x00, 0x00, 0x00, 0x00, 0x01,
                'j', 'o', 'b', '-', 's', 't', 'a', 't', 'e', 0x00, 0x04, 0x00, 0x00, 0x00, 0x09
        };
        org.mockito.Mockito.when(mockResponse.body()).thenReturn(acceptedStatus);
        PrinterIppResponse resAcceptedStatus = (PrinterIppResponse) method.invoke(service, mockResponse, 1, "STATUS_REQUEST");
        assertTrue(resAcceptedStatus.isOk());
        assertEquals("COMPLETED", resAcceptedStatus.getPrintJobStatus());
    }

    @Test
    void httpClient_encodedAndPlainCredentials() throws Exception {
        populateValidProperties();
        ReflectionTestUtils.setField(service, "domainName", "CORP");
        ReflectionTestUtils.setField(service, "printerAuthUserName", "svc_print");
        ReflectionTestUtils.setField(service, "printerAuthPassword", "secret");

        Method method = PrinterConnectivityService.class
                .getDeclaredMethod("httpClient", java.net.URI.class);
        method.setAccessible(true);

        java.net.URI uri = java.net.URI.create("https://10.0.0");

        // Branch 1: isCredEncoded = false
        properties.setCredEncoded(false);
        assertNotNull(method.invoke(service, uri));

        // Branch 2: isCredEncoded = true
        properties.setCredEncoded(true);
        assertNotNull(method.invoke(service, uri));
    }



    private void populateValidProperties() {

        properties.setRequestingUser("user");
        properties.setJobName("job");
        properties.setPrintContent("content");
        properties.setConnectTimeoutSeconds(10);
        properties.setRequestTimeoutSeconds(30);
    }

    @Test
    void validateInput_success() throws Exception {

        populateValidProperties();

        Method method =
                PrinterConnectivityService.class
                        .getDeclaredMethod("validateInput");

        method.setAccessible(true);

        assertDoesNotThrow(() ->
                method.invoke(service));
    }

    @Test
    void validateInput_missingRequestingUser() throws Exception {

        populateValidProperties();

        properties.setRequestingUser(null);

        Method method =
                PrinterConnectivityService.class
                        .getDeclaredMethod("validateInput");

        method.setAccessible(true);

        Exception exception =
                assertThrows(
                        Exception.class,
                        () -> method.invoke(service));

        assertTrue(
                exception.getCause()
                        instanceof IllegalArgumentException);
    }

    @Test
    void validateInput_missingJobName() throws Exception {

        populateValidProperties();

        properties.setJobName(null);

        Method method =
                PrinterConnectivityService.class
                        .getDeclaredMethod("validateInput");

        method.setAccessible(true);

        assertThrows(
                Exception.class,
                () -> method.invoke(service));
    }

    @Test
    void validateInput_missingPrintContent() throws Exception {

        populateValidProperties();

        properties.setPrintContent(null);

        Method method =
                PrinterConnectivityService.class
                        .getDeclaredMethod("validateInput");

        method.setAccessible(true);

        assertThrows(
                Exception.class,
                () -> method.invoke(service));
    }

    @Test
    void validateInput_invalidConnectTimeout() throws Exception {

        populateValidProperties();

        properties.setConnectTimeoutSeconds(0);

        Method method =
                PrinterConnectivityService.class
                        .getDeclaredMethod("validateInput");

        method.setAccessible(true);

        assertThrows(
                Exception.class,
                () -> method.invoke(service));
    }

    @Test
    void validateInput_invalidRequestTimeout() throws Exception {

        populateValidProperties();

        properties.setRequestTimeoutSeconds(0);

        Method method =
                PrinterConnectivityService.class
                        .getDeclaredMethod("validateInput");

        method.setAccessible(true);

        assertThrows(
                Exception.class,
                () -> method.invoke(service));
    }

    @Test
    void extractJobId_validJobId() throws Exception {

        byte[] response = new byte[] {
                0x01, 0x01,
                0x00, 0x00,
                0x00, 0x00, 0x00, 0x01,

                0x21,

                0x00, 0x06,
                'j', 'o', 'b', '-', 'i', 'd',

                0x00, 0x04,

                0x00, 0x00, 0x04, (byte) 0xD2,

                0x03
        };

        Method method =
                PrinterConnectivityService.class
                        .getDeclaredMethod(
                                "extractJobId",
                                byte[].class);

        method.setAccessible(true);

        Integer jobId =
                (Integer) method.invoke(
                        service,
                        (Object) response);

        assertEquals(
                1234,
                jobId);
    }

    @Test
    void extractJobId_notPresent() throws Exception {

        byte[] response = new byte[] {
                0x01,0x01,
                0x00,0x00,
                0x00,0x00,0x00,0x01,
                0x03
        };

        Method method =
                PrinterConnectivityService.class
                        .getDeclaredMethod(
                                "extractJobId",
                                byte[].class);

        method.setAccessible(true);

        Integer jobId =
                (Integer) method.invoke(
                        service,
                        (Object) response);

        assertNull(jobId);
    }

    @Test
    void extractJobId_invalidPayload() throws Exception {

        byte[] response = new byte[] {
                0x01, 0x01
        };

        Method method =
                PrinterConnectivityService.class
                        .getDeclaredMethod(
                                "extractJobId",
                                byte[].class);

        method.setAccessible(true);

        Integer jobId =
                (Integer) method.invoke(
                        service,
                        (Object) response);

        assertNull(jobId);
    }

//    @Test
//    void extractJobStateOfPrintRequest_completed()
//            throws Exception {
//
//        byte[] response = new byte[]{
//                0x23,
//                0x00, 0x09,
//                'j','o','b','-','s','t','a','t','e',
//                0x00, 0x04,
//                0x00,0x00,0x00,0x09
//        };
//
//        Method method =
//                PrinterConnectivityService.class
//                        .getDeclaredMethod(
//                                "extractJobStateOfPrintRequest",
//                                byte[].class);
//
//        method.setAccessible(true);
//
//        Integer result =
//                (Integer) method.invoke(
//                        service,
//                        (Object) response);
//
//        assertEquals(
//                9,
//                result);
//    }
//
//    @Test
//    void extractJobStateOfPrintRequest_notFound()
//            throws Exception {
//
//        byte[] response =
//                new byte[]{0x01,0x02,0x03,0x04};
//
//        Method method =
//                PrinterConnectivityService.class
//                        .getDeclaredMethod(
//                                "extractJobStateOfPrintRequest",
//                                byte[].class);
//
//        method.setAccessible(true);
//
//        Integer result =
//                (Integer) method.invoke(
//                        service,
//                        (Object) response);
//
//        assertNull(result);
//    }
//
//    @Test
//    void extractJobStateOfPrintRequest_invalidLength()
//            throws Exception {
//
//        byte[] response = new byte[]{
//                0x23,
//                0x00,0x00
//        };
//
//        Method method =
//                PrinterConnectivityService.class
//                        .getDeclaredMethod(
//                                "extractJobStateOfPrintRequest",
//                                byte[].class);
//
//        method.setAccessible(true);
//
//        Integer result =
//                (Integer) method.invoke(
//                        service,
//                        (Object) response);
//
//        assertNull(result);
//    }

    @Test
    void extractJobStateOfPrintRequest_completed() throws Exception {
        // Must be > 20 bytes because the loop condition is `i < ippResponse.length - 20`
        byte[] response = new byte[]{
                0x23,
                0x00, 0x09,
                'j', 'o', 'b', '-', 's', 't', 'a', 't', 'e',
                0x00, 0x04,
                0x00, 0x00, 0x00, 0x09,
                0x03, 0x00, 0x00 // padding to exceed 20 bytes
        };

        Method method = PrinterConnectivityService.class
                .getDeclaredMethod("extractJobStateOfPrintRequest", byte[].class);
        method.setAccessible(true);

        Integer result = (Integer) method.invoke(service, (Object) response);
        assertEquals(9, result);
    }

    @Test
    void extractJobStateOfPrintRequest_edgeCases_returnsNull() throws Exception {
        Method method = PrinterConnectivityService.class
                .getDeclaredMethod("extractJobStateOfPrintRequest", byte[].class);
        method.setAccessible(true);

        // 1. nameLength == 0 (hits `nameLength <= 0` branch)
        byte[] zeroNameLen = new byte[25];
        zeroNameLen[0] = 0x23;

        // 2. Different attribute name ("job-other")
        byte[] wrongName = new byte[]{
                0x23, 0x00, 0x09,
                'j', 'o', 'b', '-', 'o', 't', 'h', 'e', 'r',
                0x00, 0x04, 0x00, 0x00, 0x00, 0x09,
                0x03, 0x00, 0x00
        };

        // 3. Invalid valueLength (!= 4)
        byte[] badValueLen = new byte[]{
                0x23, 0x00, 0x09,
                'j', 'o', 'b', '-', 's', 't', 'a', 't', 'e',
                0x00, 0x02, 0x00, 0x09,
                0x03, 0x00, 0x00, 0x00, 0x00
        };

        assertNull(method.invoke(service, (Object) zeroNameLen));
        assertNull(method.invoke(service, (Object) wrongName));
        assertNull(method.invoke(service, (Object) badValueLen));
    }

    @Test
    void extractJobStateOfJobStatusRequest_validAndEdgeCases() throws Exception {
        Method method = PrinterConnectivityService.class
                .getDeclaredMethod("extractJobStateOfJobStatusRequest", byte[].class);
        method.setAccessible(true);

        // Valid payload with delimiter 0x04 followed by 4-byte integer (state = 9)
        byte[] valid = new byte[]{
                'j', 'o', 'b', '-', 's', 't', 'a', 't', 'e',
                0x00, 0x04,
                0x00, 0x00, 0x00, 0x09
        };
        assertEquals(9, method.invoke(service, (Object) valid));

        // Missing 0x04 marker or truncated after 0x04
        byte[] truncated = new byte[]{
                'j', 'o', 'b', '-', 's', 't', 'a', 't', 'e',
                0x04, 0x00, 0x01
        };
        assertNull(method.invoke(service, (Object) truncated));
    }

    @Test
    void extractJobId_remainingBranches_returnsNull() throws Exception {
        Method method = PrinterConnectivityService.class
                .getDeclaredMethod("extractJobId", byte[].class);
        method.setAccessible(true);

        // 1. Delimiter tag (0x01) + another attribute ("other" = 1) + truncated nameLength
        byte[] otherAttrAndTruncated = new byte[]{
                0x01, 0x01, 0x00, 0x00, 0x00, 0x00, 0x00, 0x01, // 8-byte header
                0x01, // delimiter tag <= 0x0F (continues)
                0x21, 0x00, 0x05, 'o', 't', 'h', 'e', 'r', 0x00, 0x04, 0x00, 0x00, 0x00, 0x01, // skips non-job-id
                0x21, 0x00, 0x10 // nameLength (16) exceeds remaining bytes -> breaks
        };

        // 2. Value length exceeds remaining bytes -> breaks
        byte[] truncatedValue = new byte[]{
                0x01, 0x01, 0x00, 0x00, 0x00, 0x00, 0x00, 0x01,
                0x21, 0x00, 0x06, 'j', 'o', 'b', '-', 'i', 'd',
                0x00, 0x04, 0x00 // only 1 byte left instead of 4
        };

        assertNull(method.invoke(service, (Object) otherAttrAndTruncated));
        assertNull(method.invoke(service, (Object) truncatedValue));
    }



    @Test
    void buildPrinterResponse_failure() throws Exception {

        Method method =
                PrinterConnectivityService.class
                        .getDeclaredMethod(
                                "buildPrinterResponse",
                                int.class,
                                Integer.class,
                                int.class,
                                String.class,
                                boolean.class,
                                Integer.class);

        method.setAccessible(true);

        PrinterIppResponse response =
                (PrinterIppResponse) method.invoke(
                        service,
                        500,
                        0,
                        1,
                        "Failure",
                        false,
                        null);

        assertFalse(response.isOk());
        assertEquals(500, response.getStatus());
        assertEquals("Failure", response.getMessage());
        assertNull(response.getPrintJobId());
    }

    private String invokeJobStateDescription(Integer state)
            throws Exception {

        Method method =
                PrinterConnectivityService.class
                        .getDeclaredMethod(
                                "getJobStateDescription",
                                Integer.class);

        method.setAccessible(true);

        return (String) method.invoke(
                service,
                state);
    }
}