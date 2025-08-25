package com.natwest.txb.skaffoldtemplate.modules.info.api.controllers;

import com.natwest.txb.skaffoldtemplate.modules.info.api.dtos.InfoResponseDto;
import com.natwest.txb.skaffoldtemplate.modules.info.services.InfoService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1/info")
@RequiredArgsConstructor
public class InfoController {

    private final InfoService infoService;

    @GetMapping
    public InfoResponseDto getInfo() {
        return infoService.getInfo();
    }
}
