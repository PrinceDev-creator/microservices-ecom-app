package net.princedev.customerservices.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

//@ConfigurationProperties(prefix = "customer.params")
//public record CustomerConfigParams(int x, int y) {
//}

@ConfigurationProperties(prefix = "spring.datasource")
public record CustomerConfigParams(String url) {
}