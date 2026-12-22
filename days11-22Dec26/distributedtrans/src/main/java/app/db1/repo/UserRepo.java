package app.db1.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import app.db1.entity.UserEntity;

@Repository
public interface UserRepo extends JpaRepository<UserEntity,Integer> {
}
