package app.controller;

import app.entity.EmpEntity;
import app.service.EmpService;
import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/")
public class EmpController {
    @Autowired
    private EmpService service;

    @PostMapping()
    public ResponseEntity<EmpEntity> CreateEmployees(@RequestBody EmpEntity emp) {
        EmpEntity empEntity = service.insertEmp(emp);
        return new ResponseEntity<>(empEntity, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<EmpEntity> getAllEmployeeById(@PathVariable Long id) {
        return ResponseEntity.ok(service.readEmpById(id));
    }

    @GetMapping
    public ResponseEntity<List<EmpEntity>> getAllEmployees() {
        return ResponseEntity.ok(service.readEmp());
    }

    @PutMapping("/{id}")
    public ResponseEntity<EmpEntity> updateEmployee(@PathVariable Long id, @RequestBody EmpEntity emp) {
        return ResponseEntity.ok(service.updateEmp(id, emp));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEmployee(@PathVariable Long id) {
        service.deleteEmp(id);
        return ResponseEntity.noContent().build();
    }

}
