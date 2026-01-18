// This line defines the "package" where this file belongs.
// A package is like a folder that groups related files together.
// Here, the package is called "com.hibernate.Hibernate_Query_Language_And_Native_SQL_Query.repository".
package com.hibernate.Hibernate_Query_Language_And_Native_SQL_Query.repository;

import com.hibernate.Hibernate_Query_Language_And_Native_SQL_Query.model.Student; // Importing the Student entity.
import org.springframework.data.jpa.repository.JpaRepository;   // Base repository interface for CRUD operations.
import org.springframework.data.jpa.repository.Modifying;       // Marks queries that modify data (UPDATE/DELETE).
import org.springframework.data.jpa.repository.Query;           // Allows writing custom HQL/SQL queries.
import org.springframework.data.repository.query.Param;         // Used to bind method parameters to query parameters.
import org.springframework.transaction.annotation.Transactional; // Ensures modifying queries run inside a transaction.

import java.util.List; // Importing List to return multiple results.

// StudentRepository → Interface for Student entity database operations.
// Extends JpaRepository<Student, Integer>:
// - Student → Entity type
// - Integer → Primary key type (id)
public interface StudentRepository extends JpaRepository<Student, Integer> {

    // ================================
    // Example 1: Simple HQL Query
    // ================================
    // @Query("SELECT S.roll FROM Student S")
    // - HQL (Hibernate Query Language) query.
    // - Selects only the roll numbers of all students.
    // - Returns a List of Integer values.
    @Query("SELECT S.roll FROM Student S")
    List<Integer> findAllRollNumbers();

    // ================================
    // Example 2: Conditional HQL Query
    // ================================
    // @Query("FROM Student S WHERE S.id > :minId ORDER BY S.id DESC")
    // - Finds all students whose ID is greater than the given minId.
    // - Results are ordered in descending order by ID.
    // - Uses @Param("minId") to bind method parameter to query variable.
    @Query("FROM Student S WHERE S.id > :minId ORDER BY S.id DESC")
    List<Student> findStudentAboveId(@Param("minId") int minId);

    // ================================
    // Example 3: Update Query
    // ================================
    // @Modifying → Marks this query as an UPDATE operation.
    // @Transactional → Ensures the update runs inside a transaction.
    // @Query("UPDATE Student set firstName = :name WHERE roll = :roll")
    // - Updates the firstName of a student based on their roll number.
    // - Returns the number of rows affected.
    @Modifying
    @Transactional
    @Query("UPDATE Student set firstName = :name WHERE roll = :roll")
    int updateStudentName(@Param("name") String name, @Param("roll") int roll);

    // ================================
    // Example 4: Delete Query
    // ================================
    // @Modifying → Marks this query as a DELETE operation.
    // @Transactional → Ensures the delete runs inside a transaction.
    // @Query("DELETE FROM Student WHERE id = :id")
    // - Deletes a student record based on their ID.
    @Modifying
    @Transactional
    @Query("DELETE FROM Student WHERE id = :id")
    void deleteStudentById(@Param("id") int id);

    // ================================
    // Example 5: Aggregate Functions
    // ================================
    // @Query("SELECT AVG(S.marks), MAX(S.marks), MIN(S.marks), COUNT(S.id), SUM(S.marks) FROM Student S")
    // - Uses aggregate functions in HQL:
    //   AVG → Average marks
    //   MAX → Highest marks
    //   MIN → Lowest marks
    //   COUNT → Number of students
    //   SUM → Total marks
    // - Returns an Object (array of values).
    @Query("SELECT AVG(S.marks), MAX(S.marks), MIN(S.marks), COUNT(S.id), SUM(S.marks) FROM Student S")
    Object getStudentStats();

    // ================================
    // Example 6: Native SQL Query
    // ================================
    // @Query(value = "SELECT * FROM students WHERE last_name = :lName", nativeQuery = true)
    // - Executes a raw SQL query directly on the database.
    // - Finds students by last name.
    // - nativeQuery = true → Tells Spring Data JPA this is raw SQL, not HQL.
    // - Returns a List of Student entities.
    @Query(value = "SELECT * FROM students WHERE last_name = :lName", nativeQuery = true)
    List<Student> findByLastNameNative(@Param("lName") String lName);
}