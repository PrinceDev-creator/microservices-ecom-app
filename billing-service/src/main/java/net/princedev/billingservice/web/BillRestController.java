package net.princedev.billingservice.web;

import net.princedev.billingservice.entities.Bill;
import net.princedev.billingservice.entities.ProductItem;
import net.princedev.billingservice.feign.CustomerRestClient;
import net.princedev.billingservice.feign.ProductRestClient;
import net.princedev.billingservice.repository.BillRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class BillRestController {

    @Autowired
    private BillRepository billRepository;
    @Autowired
    private CustomerRestClient customerRestClient;
    @Autowired
    private ProductRestClient productRestClient;

    @GetMapping(path = "/bills/{id}")
    public Bill getBill(@PathVariable Long id){
        Bill bill = billRepository.findById(id).get();
        bill.setCustomer(customerRestClient.getCustomerById(bill.getCustomerId()));
        List<ProductItem> productItems = bill.getProductItems();
        productItems.forEach(productItem -> {
            productItem.setProduct(productRestClient.getProductById(productItem.getProductId()));

        });
        bill.setProductItems(productItems);
        return bill;
    }
}
