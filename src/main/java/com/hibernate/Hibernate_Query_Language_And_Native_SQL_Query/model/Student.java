// This line defines the "package" where this file belongs.
// A package is like a folder that groups related files together.
// Here, the package is called "com.hibernate.Hibernate_Query_Language_And_Native_SQL_Query.model".
package com.hibernate.Hibernate_Query_Language_And_Native_SQL_Query.model;

import jakarta.persistence.*; // Importing JPA annotations.
import lombok.AllArgsConstructor; // Lombok annotation → generates constructor with all fields.
import lombok.Data;              // Lombok annotation → generates getters, setters, toString, equals, hashCode.
import lombok.NoArgsConstructor; // Lombok annotation → generates default no-args constructor.

// @Entity → Marks this class as a JPA entity.
// Hibernate will map this class to a database table.
@Entity

// @Data (from Lombok) automatically generates:
// - Getters and setters for all fields
// - toString(), equals(), and hashCode() methods
// This saves boilerplate code.
@Data

// @NoArgsConstructor → Generates a default constructor (required by JPA).
@NoArgsConstructor

// @AllArgsConstructor → Generates a constructor with all fields as parameters.
@AllArgsConstructor

// @Table(name="students") → Maps this entity to the "students" table in the database.
@Table(name="students")
public class Student {

    // @Id → Marks this field as the primary key of the table.
    @Id

    // @GeneratedValue(strategy = GenerationType.IDENTITY) →
    // Auto-generates the primary key using the database’s identity column.
    // Each new student record will get a unique ID automatically.
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    // Student’s first name.
    private String firstName;

    // Student’s last name.
    private String lastName;

    // Roll number (unique identifier within the class).
    private int roll;

    // Marks scored by the student.
    private double marks;
}