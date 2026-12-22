package app.db2.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import app.db2.entity.BookEntity;

@Repository
public interface BookRepo extends JpaRepository<BookEntity,Integer> {
}
