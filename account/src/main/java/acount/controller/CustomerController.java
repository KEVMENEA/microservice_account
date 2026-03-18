package acount.controller;

import acount.dto.CustomerDTO;
import acount.entity.Customer;
import acount.mapper.CustomerMapper;
import acount.repository.CustomerRepository;
import acount.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("api/customers")
public class CustomerController {
    private final CustomerService customerService;
    private final CustomerMapper customerMapper;

    @PostMapping
    public ResponseEntity<?> create(@RequestBody CustomerDTO dto) {
        Customer customer = customerMapper.toCustomer(dto);
        Customer save = customerService.save(customer);
        return ResponseEntity.ok(save);

    }
    @GetMapping
    public ResponseEntity<?> getCustomers(){
        return ResponseEntity.ok(customerService.getCustomers());
    }

    @GetMapping("{customerId}")
    public ResponseEntity<?> getCustomers(@PathVariable Long customerId){
        return ResponseEntity.ok(customerService.getById(customerId));
    }
}
