package com.example.gatewayservice;

import com.example.gatewayservice.dto.CatDto;
import com.example.gatewayservice.dto.OwnerDto;
import com.example.gatewayservice.service.CatService;
import com.example.gatewayservice.service.GatewayServiceHelper;
import com.example.gatewayservice.service.OwnerService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class GatewayServiceHelperTest {

    @Mock
    private OwnerService ownerService;

    @Mock
    private CatService catService;

    @InjectMocks
    private GatewayServiceHelper gatewayServiceHelper;

    private OwnerDto ownerDto;
    private CatDto catDto;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        ownerDto = new OwnerDto();
        ownerDto.setId(5L);
        ownerDto.setName("OwnerName");

        catDto = new CatDto();
        catDto.setId(10L);
        catDto.setOwnerId(5L);
    }

    @Test
    void isOwner_trueWhenIdsMatch() {
        when(ownerService.getOwnerByUsername("user")).thenReturn(ownerDto);
        when(catService.getCatById(10L)).thenReturn(catDto);

        boolean result = gatewayServiceHelper.isOwner("user", 10L);
        assertTrue(result);
    }

    @Test
    void isOwner_falseWhenIdsDoNotMatch() {
        ownerDto.setId(5L);
        catDto.setOwnerId(6L);

        when(ownerService.getOwnerByUsername("user")).thenReturn(ownerDto);
        when(catService.getCatById(10L)).thenReturn(catDto);

        boolean result = gatewayServiceHelper.isOwner("user", 10L);
        assertFalse(result);
    }
}
