package app.service;

import app.entity.EmpEntity;
import app.repo.EmpRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmpServiceImpl implements EmpService{
    @Autowired
    private EmpRepo repo;

    @Override
    public EmpEntity insertEmp(EmpEntity emp) {
        return repo.save(emp);
    }

    @Override
    public EmpEntity readEmpById(Long id) {
        return repo.findById(id).orElseThrow(() -> new RuntimeException("Employee not found with id: "+id));
    }

    @Override
    public List<EmpEntity> readEmp() {
        return repo.findAll();
    }

    @Override
    public EmpEntity updateEmp(Long id, EmpEntity emp) {
        EmpEntity emp1 = readEmpById(id);
        emp1.setName(emp.getName());
        emp1.setEmail(emp.getEmail());
        emp1.setDepartment(emp.getDepartment());
        return repo.save(emp1);
    }

    @Override
    public void deleteEmp(Long id) {
        repo.deleteById(id);
    }
}
