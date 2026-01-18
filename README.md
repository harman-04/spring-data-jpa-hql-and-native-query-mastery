#  Hibernate Query Mastery: HQL vs. Native SQL

## Project Overview
While Spring Data JPA provides automatic query methods (like `findByFirstName`), complex logic often requires manual query writing. This project demonstrates how to use **HQL (Hibernate Query Language)** to query entities and **Native SQL** to query database tables directly.



---

## ️ Technical Concepts

### 1. HQL (Hibernate Query Language)
HQL is an object-oriented query language, similar to SQL, but it operates on **Persistent Objects** and their properties instead of database tables and columns.
* **Database Independent**: Since it's HQL, Hibernate translates it to the specific Dialect (MySQL, PostgreSQL, etc.) for you.
* **Case Sensitivity**: HQL is case-sensitive regarding Java class and property names (`Student` vs `students`).

### 2. Native SQL Queries
Sometimes you need to use database-specific features that HQL doesn't support.
* **`nativeQuery = true`**: This flag in the `@Query` annotation tells Spring to bypass HQL translation and send the string directly to the database.
* **Return Types**: Native queries can still map results back to your Entity classes if the column names match.

### 3. Aggregate Functions & Projections
The project demonstrates how to perform math directly in the database using:
* `AVG()`, `SUM()`, `MAX()`, `MIN()`, and `COUNT()`.
* These return an `Object[]` or a specific wrapper when multiple values are requested.

### 4. DML Operations (@Modifying)
For `UPDATE` and `DELETE` queries, you must use the `@Modifying` annotation.
* This tells Spring Data JPA that the query will modify the data, requiring it to clear the underlying `EntityManager` to avoid stale data issues.



---

##  Component Reference

### `StudentRepository.java`
The core of the project. It showcases:
- **Named Parameters**: Using `:minId` and `@Param` for SQL injection safety.
- **Projections**: `findAllRollNumbers()` fetches only a specific column rather than the whole object.
- **Aggregation**: `getStudentStats()` fetches a summary of all student performance in a single database trip.

### `QueryLearningRunner.java`
A CLI-based executor that:
1. Seeds initial data.
2. Demonstrates **Pagination** using `PageRequest`.
3. Unpacks the `Object[]` array from the aggregate query.
4. Executes the Native SQL search.

---

##  Key Learning Points

| Feature | HQL | Native SQL |
| :--- | :--- | :--- |
| **Target** | Java Class (`Student`) | DB Table (`students`) |
| **Flexibility** | High (Portable) | Highest (DB Specific) |
| **Safety** | Type-safe | Raw Strings |




---

##   Concept Education Table

| Concept | Purpose | Learning Point |
| --- | --- | --- |
| **HQL Clauses** | `FROM`, `SELECT`, `WHERE`, `ORDER BY`. | Operates on Java classes and fields, making queries database-independent. |
| **Native SQL** | `nativeQuery = true`. | Executes raw SQL directly on the database. Best for vendor-specific optimizations. |
| **Pagination** | `setFirstResult`, `setMaxResults`. | Prevents memory overload by loading small "pages" of data rather than the whole table. |
| **Aggregate Methods** | `AVG`, `MAX`, `MIN`, `COUNT`, `SUM`. | Performs math calculations at the database level instead of in Java. |

##  How to Test

1. **Check Logs**: Ensure `spring.jpa.show_sql=true` is enabled in your properties.
2. **Run Application**: Execute the `main` method.
3. **Analyze Console**:
    - Observe how `findStudentAboveId` translates `S.id` into the actual table column name.
    - See the native query executing raw SQL for the `last_name` search.
---
## Output of console
```shell
Hibernate: 
    create table students (
        id integer not null auto_increment,
        first_name varchar(255),
        last_name varchar(255),
        marks float(53) not null,
        roll integer not null,
        primary key (id)
    ) engine=InnoDB
2026-01-18T12:56:20.547+05:30  INFO 15164 --- [Hibernate-Query-Language-And-Native-SQL-Query] [           main] j.LocalContainerEntityManagerFactoryBean : Initialized JPA EntityManagerFactory for persistence unit 'default'
2026-01-18T12:56:20.892+05:30  INFO 15164 --- [Hibernate-Query-Language-And-Native-SQL-Query] [           main] o.s.d.j.r.query.QueryEnhancerFactories   : Hibernate is in classpath; If applicable, HQL parser will be used.
2026-01-18T12:56:23.210+05:30  WARN 15164 --- [Hibernate-Query-Language-And-Native-SQL-Query] [           main] JpaBaseConfiguration$JpaWebConfiguration : spring.jpa.open-in-view is enabled by default. Therefore, database queries may be performed during view rendering. Explicitly configure spring.jpa.open-in-view to disable this warning
2026-01-18T12:56:24.012+05:30  INFO 15164 --- [Hibernate-Query-Language-And-Native-SQL-Query] [           main] o.s.boot.tomcat.TomcatWebServer          : Tomcat started on port 8080 (http) with context path '/'
2026-01-18T12:56:24.040+05:30  INFO 15164 --- [Hibernate-Query-Language-And-Native-SQL-Query] [           main] ueryLanguageAndNativeSqlQueryApplication : Started HibernateQueryLanguageAndNativeSqlQueryApplication in 22.123 seconds (process running for 23.101)
Hibernate: 
    insert 
    into
        students
        (first_name, last_name, marks, roll) 
    values
        (?, ?, ?, ?)
Hibernate: 
    insert 
    into
        students
        (first_name, last_name, marks, roll) 
    values
        (?, ?, ?, ?)
Hibernate: 
    insert 
    into
        students
        (first_name, last_name, marks, roll) 
    values
        (?, ?, ?, ?)
Hibernate: 
    insert 
    into
        students
        (first_name, last_name, marks, roll) 
    values
        (?, ?, ?, ?)
Hibernate: 
    insert 
    into
        students
        (first_name, last_name, marks, roll) 
    values
        (?, ?, ?, ?)
Hibernate: 
    insert 
    into
        students
        (first_name, last_name, marks, roll) 
    values
        (?, ?, ?, ?)
Hibernate: 
    insert 
    into
        students
        (first_name, last_name, marks, roll) 
    values
        (?, ?, ?, ?)
Hibernate: 
    insert 
    into
        students
        (first_name, last_name, marks, roll) 
    values
        (?, ?, ?, ?)
Hibernate: 
    insert 
    into
        students
        (first_name, last_name, marks, roll) 
    values
        (?, ?, ?, ?)
Hibernate: 
    insert 
    into
        students
        (first_name, last_name, marks, roll) 
    values
        (?, ?, ?, ?)
Hibernate: 
    insert 
    into
        students
        (first_name, last_name, marks, roll) 
    values
        (?, ?, ?, ?)
Hibernate: 
    insert 
    into
        students
        (first_name, last_name, marks, roll) 
    values
        (?, ?, ?, ?)
Hibernate: 
    insert 
    into
        students
        (first_name, last_name, marks, roll) 
    values
        (?, ?, ?, ?)
Hibernate: 
    insert 
    into
        students
        (first_name, last_name, marks, roll) 
    values
        (?, ?, ?, ?)
Hibernate: 
    insert 
    into
        students
        (first_name, last_name, marks, roll) 
    values
        (?, ?, ?, ?)
Hibernate: 
    insert 
    into
        students
        (first_name, last_name, marks, roll) 
    values
        (?, ?, ?, ?)
Hibernate: 
    insert 
    into
        students
        (first_name, last_name, marks, roll) 
    values
        (?, ?, ?, ?)
Hibernate: 
    insert 
    into
        students
        (first_name, last_name, marks, roll) 
    values
        (?, ?, ?, ?)
Hibernate: 
    insert 
    into
        students
        (first_name, last_name, marks, roll) 
    values
        (?, ?, ?, ?)
Hibernate: 
    insert 
    into
        students
        (first_name, last_name, marks, roll) 
    values
        (?, ?, ?, ?)
Hibernate: 
    insert 
    into
        students
        (first_name, last_name, marks, roll) 
    values
        (?, ?, ?, ?)
Hibernate: 
    insert 
    into
        students
        (first_name, last_name, marks, roll) 
    values
        (?, ?, ?, ?)
Hibernate: 
    select
        s1_0.id,
        s1_0.first_name,
        s1_0.last_name,
        s1_0.marks,
        s1_0.roll 
    from
        students s1_0 
    limit
        ?, ?
Hibernate: 
    select
        count(s1_0.id) 
    from
        students s1_0
Fetched 10 via pagination.
Hibernate: 
    select
        avg(s1_0.marks),
        max(s1_0.marks),
        min(s1_0.marks),
        count(s1_0.id),
        sum(s1_0.marks) 
    from
        students s1_0
Average marks: 84.27272727272727
Max marks: 97.8
Min marks: 65.8
Total students count: 22
Sum marks: 1854.0
Hibernate: 
    select
        s1_0.roll 
    from
        students s1_0
All Roll Numbers: [101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122]
Hibernate: 
    select
        s1_0.id,
        s1_0.first_name,
        s1_0.last_name,
        s1_0.marks,
        s1_0.roll 
    from
        students s1_0 
    where
        s1_0.id>? 
    order by
        s1_0.id desc
[Student(id=22, firstName=Emily, lastName=Lee, roll=122, marks=94.1), Student(id=21, firstName=Abigail, lastName=Martin, roll=121, marks=87.3), Student(id=20, firstName=Evelyn, lastName=Jackson, roll=120, marks=79.9), Student(id=19, firstName=Harper, lastName=Moore, roll=119, marks=65.8), Student(id=18, firstName=Amelia, lastName=Taylor, roll=118, marks=90.5), Student(id=17, firstName=Charlotte, lastName=Thomas, roll=117, marks=88.2), Student(id=16, firstName=Sophia, lastName=Anderson, roll=116, marks=76.4), Student(id=15, firstName=Emma, lastName=Wilson, roll=115, marks=81.0), Student(id=14, firstName=Olivia, lastName=Gonzalez, roll=114, marks=97.8), Student(id=13, firstName=Mia, lastName=Lopez, roll=113, marks=84.6), Student(id=12, firstName=Theodore, lastName=Hernandez, roll=112, marks=70.2), Student(id=11, firstName=Benjamin, lastName=Martinez, roll=111, marks=93.5), Student(id=10, firstName=Lucas, lastName=Rodriguez, roll=110, marks=89.0), Student(id=9, firstName=Henry, lastName=Davis, roll=109, marks=74.8), Student(id=8, firstName=William, lastName=Miller, roll=108, marks=91.3), Student(id=7, firstName=Elijah, lastName=Garcia, roll=107, marks=82.1), Student(id=6, firstName=James, lastName=Jones, roll=106, marks=67.5)]
Hibernate: 
    SELECT
        * 
    FROM
        students 
    WHERE
        last_name = ?
Native SQL found: 1 records.
Hibernate: 
    update
        students s1_0 
    set
        first_name=? 
    where
        s1_0.roll=?
Update Student Name : 1
Hibernate: 
    delete s1_0 
    from
        students s1_0 
    where
        s1_0.id=?
```