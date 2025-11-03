package com.att.ms_demo.dto;

import lombok.Data;

@Data
public class ChangeStatusRequestEBMDto {
    private ContextDto context;
    private ConfigurationDto configuration;
}
