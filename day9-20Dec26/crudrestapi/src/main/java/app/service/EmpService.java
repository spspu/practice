package app.service;

import app.entity.EmpEntity;
import org.hibernate.boot.internal.Abstract;

import java.util.List;

public interface EmpService {

    EmpEntity insertEmp(EmpEntity emp);
    EmpEntity readEmpById(Long id);
    List<EmpEntity> readEmp();
    EmpEntity updateEmp(Long id, EmpEntity emp);
    void deleteEmp(Long id);
}
