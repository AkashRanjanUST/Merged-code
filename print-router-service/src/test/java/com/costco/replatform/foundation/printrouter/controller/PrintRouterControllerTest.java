package com.costco.replatform.foundation.printrouter.controller;

import com.costco.replatform.foundation.printrouter.common.enums.DocumentType;
import com.costco.replatform.foundation.printrouter.common.enums.PrintType;
import com.costco.replatform.foundation.printrouter.common.enums.PrinterType;
import com.costco.replatform.foundation.printrouter.model.ActiveDirectoryDiscoveryResponse;
import com.costco.replatform.foundation.printrouter.model.ApiRequest;
import com.costco.replatform.foundation.printrouter.model.ApiResponse;
import com.costco.replatform.foundation.printrouter.model.PrintMetadata;
import com.costco.replatform.foundation.printrouter.model.PrintRouteRequest;
import com.costco.replatform.foundation.printrouter.model.PrintRouteResponse;
import com.costco.replatform.foundation.printrouter.model.PrintStatusRequest;
import com.costco.replatform.foundation.printrouter.model.PrintStatusResponse;
import com.costco.replatform.foundation.printrouter.model.PrinterMetadata;
import com.costco.replatform.foundation.printrouter.service.ActiveDirectoryDiscoveryService;
import com.costco.replatform.foundation.printrouter.service.PrinterConnectivityService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.lang.reflect.Method;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PrintRouterControllerTest {

    @Mock
    private ActiveDirectoryDiscoveryService activeDirectoryDiscoveryService;

    @Mock
    private PrinterConnectivityService printService;

    @InjectMocks
    private PrintRouterController controller;

    @Test
    void routePrint_validMetadataAndPrinters_returnsOk() {
        PrintMetadata metadata = new PrintMetadata();
        metadata.setFilecontent("^XA^XZ");
        metadata.setCopies(2);
        metadata.setDocumentName("label.zpl");
        metadata.setDocumentType(DocumentType.ZPL);
        metadata.setItemNo(101);
        metadata.setLocationId("01680/LA/WHS/MGROFC");
        metadata.setPrinterType(PrinterType.ZEBRA);
        metadata.setPrintType(PrintType.SHIPPING_LABEL);
        metadata.setRequestedUser("jdoe");
        metadata.setRequestTime("2026-12-10T10:00:00Z");
        metadata.setTrackingId("TRK-123");

        PrintRouteRequest routeReq = new PrintRouteRequest();
        routeReq.setPrintMetadata(metadata);

        ApiRequest<PrintRouteRequest> apiRequest = new ApiRequest<>();
        apiRequest.setRequestId("REQ-1");
        apiRequest.setRequest(routeReq);

        PrinterMetadata printer = new PrinterMetadata();
        printer.setPrinterName("Zebra-01");
        printer.setIpAddress("10.0.0.1");

        ActiveDirectoryDiscoveryResponse discoveryResp = new ActiveDirectoryDiscoveryResponse();
        discoveryResp.setPrinterList(List.of(printer));

        when(activeDirectoryDiscoveryService.discoverPrintersByLocation("01680/LA/WHS/MGROFC"))
                .thenReturn(ApiResponse.ok(discoveryResp));

        PrintRouteResponse expectedRouteResp = new PrintRouteResponse();
        expectedRouteResp.setPrinterName("Zebra-01");
        when(printService.doPrint(eq(101), eq("label.zpl"), eq("ZPL"), eq("TRK-123"), eq("^XA^XZ"), anyList(), eq(2)))
                .thenReturn(ApiResponse.ok(expectedRouteResp));

        ResponseEntity<ApiResponse<PrintRouteResponse>> response = controller.routePrint(apiRequest);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals("Zebra-01", response.getBody().getResponse().getPrinterName());
    }

    @Test
    void routePrint_nullEnumsInMetadataAndEmptyPrinterList_returnsBadRequest404() {
        PrintMetadata metadata = new PrintMetadata();
        metadata.setLocationId("LOC-EMPTY");
        // documentType, printerType, printType, requestedUser left null to cover null ternary & mask branches

        PrintRouteRequest routeReq = new PrintRouteRequest();
        routeReq.setPrintMetadata(metadata);

        ApiRequest<PrintRouteRequest> apiRequest = new ApiRequest<>();
        apiRequest.setRequest(routeReq);

        ActiveDirectoryDiscoveryResponse emptyDiscovery = new ActiveDirectoryDiscoveryResponse();
        emptyDiscovery.setPrinterList(Collections.emptyList());

        when(activeDirectoryDiscoveryService.discoverPrintersByLocation("LOC-EMPTY"))
                .thenReturn(ApiResponse.ok(emptyDiscovery));

        ResponseEntity<ApiResponse<PrintRouteResponse>> response = controller.routePrint(apiRequest);

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals("404", response.getBody().getErrorStatus());
        assertEquals("No Printers in requested location", response.getBody().getMessage());
        verifyNoInteractions(printService);
    }

    @Test
    void routePrint_nullInnerRequestAndNullMetadata_handlesGracefully() {
        // Branch 1: request == null
        ApiRequest<PrintRouteRequest> reqWithNullBody = new ApiRequest<>();
        reqWithNullBody.setRequest(null);

        ActiveDirectoryDiscoveryResponse emptyDiscovery = new ActiveDirectoryDiscoveryResponse();
        emptyDiscovery.setPrinterList(Collections.emptyList());
        when(activeDirectoryDiscoveryService.discoverPrintersByLocation(null))
                .thenReturn(ApiResponse.ok(emptyDiscovery));

        ResponseEntity<ApiResponse<PrintRouteResponse>> res1 = controller.routePrint(reqWithNullBody);
        assertEquals(HttpStatus.BAD_REQUEST, res1.getStatusCode());

        // Branch 2: request != null, metaData == null
        PrintRouteRequest routeReq = new PrintRouteRequest();
        routeReq.setPrintMetadata(null);
        reqWithNullBody.setRequest(routeReq);

        ResponseEntity<ApiResponse<PrintRouteResponse>> res2 = controller.routePrint(reqWithNullBody);
        assertEquals(HttpStatus.BAD_REQUEST, res2.getStatusCode());
    }

    @Test
    void routePrint_nullApiRequest_returnsBadRequest400() {
        ResponseEntity<ApiResponse<PrintRouteResponse>> response = controller.routePrint(null);

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals("400", response.getBody().getErrorStatus());
        assertEquals("API request is null.", response.getBody().getMessage());
    }

    @Test
    void getPrintStatus_validRequest_returnsOk() {
        PrintStatusRequest statusReq = new PrintStatusRequest();
        statusReq.setItemNo(202);
        statusReq.setPrinterName("Zebra-01");
        statusReq.setPrintJobId(99);
        statusReq.setPrinterIp("10.0.0.1");

        ApiRequest<PrintStatusRequest> apiRequest = new ApiRequest<>();
        apiRequest.setRequestId("REQ-STATUS-1");
        apiRequest.setRequest(statusReq);

        PrintStatusResponse statusResp = new PrintStatusResponse();
        statusResp.setPrintJobStatus("COMPLETED");
        when(printService.doStatusCheck(202, "Zebra-01", 99, "10.0.0.1"))
                .thenReturn(ApiResponse.ok(statusResp));

        ResponseEntity<ApiResponse<PrintStatusResponse>> response = controller.getPrintStatus(apiRequest);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals("COMPLETED", response.getBody().getResponse().getPrintJobStatus());
    }

    @Test
    void getPrintStatus_nullInnerRequest_returnsOkWithInitialResponse() {
        ApiRequest<PrintStatusRequest> apiRequest = new ApiRequest<>();
        apiRequest.setRequestId("REQ-STATUS-2");
        apiRequest.setRequest(null);

        ResponseEntity<ApiResponse<PrintStatusResponse>> response = controller.getPrintStatus(apiRequest);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        verifyNoInteractions(printService);
    }

    @Test
    void getPrintStatus_nullApiRequest_returnsBadRequest() {
        ResponseEntity<ApiResponse<PrintStatusResponse>> response = controller.getPrintStatus(null);

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertNotNull(response.getBody());
    }

    @Test
    void mask_allBranches() throws Exception {
        Method maskMethod = PrintRouterController.class.getDeclaredMethod("mask", String.class);
        maskMethod.setAccessible(true);

        assertNull(maskMethod.invoke(null, (Object) null));
        assertEquals("   ", maskMethod.invoke(null, "   "));
        assertEquals("*", maskMethod.invoke(null, "a"));
        assertEquals("**", maskMethod.invoke(null, "ab"));
        assertEquals("j**e", maskMethod.invoke(null, "jdoe"));
    }
}
