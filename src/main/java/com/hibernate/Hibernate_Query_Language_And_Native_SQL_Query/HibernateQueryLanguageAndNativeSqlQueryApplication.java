// This line defines the "package" where this file belongs.
// A package is like a folder that groups related files together.
// Here, the package is called "com.hibernate.Hibernate_Query_Language_And_Native_SQL_Query".
package com.hibernate.Hibernate_Query_Language_And_Native_SQL_Query;

import org.springframework.boot.SpringApplication;             // Provides a way to launch the Spring Boot application.
import org.springframework.boot.autoconfigure.SpringBootApplication; // Marks this class as the main Spring Boot app.

// @SpringBootApplication → This is a special annotation that combines three important features:
// 1. @Configuration → Allows defining beans and configuration inside this class.
// 2. @EnableAutoConfiguration → Automatically configures Spring Boot based on dependencies (e.g., JPA, Hibernate, Web).
// 3. @ComponentScan → Automatically scans the package and sub-packages for Spring components (@Component, @Service, @Repository, @Controller).
//
// In short: It tells Spring Boot "This is the main application class, start everything from here."
@SpringBootApplication
public class HibernateQueryLanguageAndNativeSqlQueryApplication {

    // main() method → Entry point of the Spring Boot application.
    // When you run this method, Spring Boot starts:
    // - Creates an application context (Spring container).
    // - Configures beans (repositories, services, controllers, etc.).
    // - Starts an embedded server (like Tomcat) if it's a web app.
    public static void main(String[] args) {
        SpringApplication.run(HibernateQueryLanguageAndNativeSqlQueryApplication.class, args);
    }
}