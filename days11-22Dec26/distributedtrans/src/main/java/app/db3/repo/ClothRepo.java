package app.db3.repo;

import app.db3.entity.ClothEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ClothRepo extends JpaRepository<ClothEntity,Integer> {
}
