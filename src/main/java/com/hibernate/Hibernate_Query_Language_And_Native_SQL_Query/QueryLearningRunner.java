// This line defines the "package" where this file belongs.
// A package is like a folder that groups related files together.
// Here, the package is called "com.hibernate.Hibernate_Query_Language_And_Native_SQL_Query".
package com.hibernate.Hibernate_Query_Language_And_Native_SQL_Query;

import com.hibernate.Hibernate_Query_Language_And_Native_SQL_Query.model.Student; // Importing the Student entity.
import com.hibernate.Hibernate_Query_Language_And_Native_SQL_Query.repository.StudentRepository; // Repository for Student.

import org.springframework.beans.factory.annotation.Autowired; // For dependency injection.
import org.springframework.boot.CommandLineRunner;             // Allows running code at startup.
import org.springframework.data.domain.PageRequest;           // Used for pagination.
import org.springframework.stereotype.Component;              // Marks this class as a Spring-managed bean.

import java.util.List; // Importing List to hold multiple students.

// @Component → Marks this class as a Spring Bean.
// Spring will automatically detect it and run it at application startup.
@Component
public class QueryLearningRunner implements CommandLineRunner {

    // @Autowired → Spring automatically injects the StudentRepository bean here.
    // StudentRepository → Handles CRUD operations and custom queries for Student entity.
    @Autowired
    private StudentRepository studentRepository;

    // run() method → Executes automatically when the application starts.
    // CommandLineRunner ensures this method runs after the Spring context is initialized.
    @Override
    public void run(String... args) {

        // Step 1: Insert sample student records into the database.
        studentRepository.save(new Student(0, "John", "Doe", 101, 85.5));
        studentRepository.save(new Student(0, "Jane", "Smith", 102, 92.0));

        // Step 2: Demonstrate pagination.
        // PageRequest.of(0,10) → Fetches the first page (index 0) with 10 records.
        List<Student> pagedStudents = studentRepository.findAll(PageRequest.of(0, 10)).getContent();
        System.out.println("Fetched " + pagedStudents.size() + " via pagination.");

        // Step 3: Demonstrate aggregate functions.
        // getStudentStats() → Returns AVG, MAX, MIN, COUNT, SUM of marks.
        Object statobject = studentRepository.getStudentStats();
        Object[] stats = (Object[]) statobject;
        System.out.println("Average marks: " + stats[0]);
        System.out.println("Max marks: " + stats[1]);
        System.out.println("Min marks: " + stats[2]);
        System.out.println("Total students count: " + stats[3]);
        System.out.println("Sum marks: " + stats[4]);

        // Step 4: Fetch all roll numbers using HQL.
        List<Integer> allRollNumber = studentRepository.findAllRollNumbers();
        System.out.println("All Roll Numbers: " + allRollNumber);

        // Step 5: Find students above a certain ID using HQL.
        List<Student> findAboveId = studentRepository.findStudentAboveId(5);
        System.out.println(findAboveId);

        // Step 6: Demonstrate Native SQL query.
        // Finds students with last name "Smith".
        List<Student> nativeResults = studentRepository.findByLastNameNative("Smith");
        System.out.println("Native SQL found: " + nativeResults.size() + " records.");

        // Step 7: Demonstrate update query.
        // Updates student’s first name to "Sia" where roll = 103.
        int updateStudentName = studentRepository.updateStudentName("Sia", 103);
        System.out.println("Update Student Name : " + updateStudentName);

        // Step 8: Demonstrate delete query.
        // Deletes student with ID = 4.
        studentRepository.deleteStudentById(4);
    }
}