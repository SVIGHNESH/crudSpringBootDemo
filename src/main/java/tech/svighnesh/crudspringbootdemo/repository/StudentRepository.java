package tech.svighnesh.crudspringbootdemo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import tech.svighnesh.crudspringbootdemo.entity.Student;

import java.util.List;
import java.util.Optional;

@Repository
public interface  StudentRepository extends JpaRepository<Student, Long> {


    List<Student> id(Long id);
    Optional<Student> findByIdAndDeletedIsFalse(Long id);
    List<Student> findByDeletedIsFalse(Boolean deleted);

    Boolean existsByIdAndDeletedIsFalse(long id);



    void deleteAllByDeletedIsFalse();

    @Modifying
    @Transactional
    @Query("UPDATE Student s SET s.deleted = true WHERE s.deleted = false")
    void softDeleteAll();
}
