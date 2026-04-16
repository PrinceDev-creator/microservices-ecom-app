package net.princedev.inventoryservices.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "spring.datasource")
public record InventoryConfigParams(String url) {
}
