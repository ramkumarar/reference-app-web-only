package com.natwest.txb.skaffoldtemplate.modules.info.clients.interfaces;

import com.natwest.txb.skaffoldtemplate.modules.info.api.dtos.InfoResponseDto;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;
import org.springframework.http.MediaType;

@HttpExchange(accept = MediaType.APPLICATION_JSON_VALUE)
public interface InfoServiceClient {

    @GetExchange("/info")
    InfoResponseDto getInfo();
}
