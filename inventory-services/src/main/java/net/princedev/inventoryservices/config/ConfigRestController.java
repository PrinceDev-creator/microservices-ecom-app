package net.princedev.inventoryservices.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RefreshScope
public class ConfigRestController {

    @Autowired
    private InventoryConfigParams configRestParams;

    @GetMapping("/testConfig")
    public InventoryConfigParams testConfig(){
        return configRestParams;
    }
}
