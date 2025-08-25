package com.natwest.txb.skaffoldtemplate.modules.info.services;

import com.natwest.txb.skaffoldtemplate.modules.info.api.dtos.InfoResponseDto;
import com.natwest.txb.skaffoldtemplate.modules.info.clients.interfaces.InfoServiceClient;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class InfoService {

    private final InfoServiceClient infoServiceClient;

    public InfoResponseDto getInfo() {
        try {
            return infoServiceClient.getInfo();
        } catch (Exception e) {
            // Fallback response
            return new InfoResponseDto("reference-app-web-only", "1.0.0", "Reference app for web-only template", "web-only");
        }
    }
}
