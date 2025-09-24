# Data Management System

This project is a web-based data management system designed to manage data augmentation strategies, optimization recommendations, data collection processes, and data annotation tasks. It features a frontend built with HTML and JavaScript (using Bootstrap and jQuery for the user interface) and a backend implemented in Java with MyBatis for database interactions. The system is designed to handle data securely, aligning with privacy-focused principles similar to those of Tuta.

## Project Structure

The project is organized into two main directories:

- **frontend/**: Contains the web interface files for user interaction.
  - `data_augmentation_strategy_management.html`: Interface for creating, editing, and deleting data augmentation strategies.
  - `data_optimization_recommendation.html`: Interface for managing data optimization recommendations.
  - `data_collection.html`: Interface for tracking data collection processes.
  - `data_annotation.html`: Interface for managing data annotation tasks (note: JavaScript logic is incomplete).
- **backend/src/main/java/com/example/datamgmt/**: Contains Java classes for data models, business logic, and database operations.
  - **Entity Classes**: Define data models.
    - `DataAugmentationExecutionEntity.java`: Model for data augmentation execution.
    - `DataCollectionEntity.java`: Model for data collection (incomplete in provided code).
    - `DataOptimizationRecommendationEntity.java`: Model for optimization recommendations (not provided, inferred).
    - `DataAnnotationEntity.java`: Model for data annotation (not provided, inferred).
  - **Business Classes**: Handle business logic.
    - `DataAugmentationExecutionBusiness.java`: Manages augmentation execution logic.
    - Others (incomplete or not provided).
  - **SQL Classes**: Manage database queries using MyBatis.
    - `DataAugmentationExecutionSql.java`: SQL operations for augmentation execution.
    - `DataCollectionSql.java`: SQL operations for data collection.
    - Others (incomplete or not provided).

## Prerequisites

To run this project, ensure you have the following:

- **Frontend**:
  - A web server (e.g., Apache, Nginx) to serve HTML files.
  - Dependencies (loaded via CDN in HTML files):
    - Bootstrap (`bootstrap.min.css`, `bootstrap.min.js`)
    - jQuery (`jquery-1.8.3.min.js`, `jquery-1.7.2.min.js`, `jquery-1.9.1.min.js`)
    - jQuery.twbsPagination (`jquery.twbsPagination.min.js`)
- **Backend**:
  - Java 8 or higher.
  - Maven or Gradle for dependency management.
  - MySQL database (or another compatible database).
  - MyBatis for ORM.
  - Dependencies:
    - `com.alibaba.fastjson` (JSON processing)
    - `com.fasterxml.jackson.core` (JSON databinding)
    - `org.mybatis` (MyBatis)
    - `mysql-connector-java` (MySQL JDBC driver)
- **Database**: A MySQL database with tables matching the entity fields.

## Setup Instructions

1. **Clone the Repository**:
   ```bash
   git clone https://github.com/your-username/data-management-system.git
   cd data-management-system
   ```

2. **Frontend Setup**:
   - Copy the `frontend/` directory to your web server’s root (e.g., `/var/www/html` for Apache).
   - Ensure the `/css/` directory and JavaScript dependencies (specified in HTML files) are accessible.
   - Example: Place `bootstrap.min.css` and `jquery-1.8.3.min.js` in the appropriate paths or update the HTML to use CDNs.

3. **Backend Setup**:
   - Create a Maven project and add the Java files to `backend/src/main/java/com/example/datamgmt/`.
   - Add dependencies to `pom.xml`:
     ```xml
     <dependencies>
         <dependency>
             <groupId>com.alibaba</groupId>
             <artifactId>fastjson</artifactId>
             <version>1.2.83</version>
         </dependency>
         <dependency>
             <groupId>com.fasterxml.jackson.core</groupId>
             <artifactId>jackson-databind</artifactId>
             <version>2.13.0</version>
         </dependency>
         <dependency>
             <groupId>org.mybatis</groupId>
             <artifactId>mybatis</artifactId>
             <version>3.5.9</version>
         </dependency>
         <dependency>
             <groupId>mysql</groupId>
             <artifactId>mysql-connector-java</artifactId>
             <version>8.0.27</version>
         </dependency>
     </dependencies>
     ```
   - Configure the database connection in a `Configure.java` file (referenced in SQL classes but not provided). Example:
     ```java
     import java.sql.Connection;
     import java.sql.DriverManager;
     import java.sql.SQLException;

     public class Configure {
         public static Connection conn;
         static {
             try {
                 conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/your_database", "your_user", "your_password");
             } catch (SQLException e) {
                 e.printStackTrace();
             }
         }
     }
     ```
   - Store credentials in a `.env` file or environment variables, not in source code.

4. **Database Setup**:
   - Create a MySQL database and tables based on the fields in the entity classes. Example for `dataaugmentationexecution`:
     ```sql
     CREATE TABLE dataaugmentationexecution (
         enable_pos_filtering TINYINT,
         output_data_path VARCHAR(255),
         language VARCHAR(50),
         task_id VARCHAR(50) PRIMARY KEY,
         execution_timestamp TIMESTAMP,
         status TEXT,
         augmentation_method DOUBLE,
         augmentation_scale BOOLEAN,
         original_data_path VARCHAR(255),
         pos_tags_to_keep VARCHAR(255)
     );
     ```
   - Create similar tables for `datacollection`, `dataoptimizationrecommendation`, and `dataannotation` based on their respective entity fields.

5. **Run the Application**:
   - Deploy the backend using a Java application server (e.g., Spring Boot, Tomcat).
   - Start the web server and access the frontend interfaces (e.g., `http://localhost/frontend/data_augmentation_strategy_management.html`).
   - Ensure the backend API endpoints (e.g., `/dataaugmentationstrategymanagement/dataaugmentationstrategymanagement_query`) are running and accessible.

## Usage

- **Data Augmentation Strategy Management** (`data_augmentation_strategy_management.html`):
  - Create, edit, or delete data augmentation strategies.
  - Search strategies by fields like `strategy_id`, `description`, or `data_type`.
- **Data Optimization Recommendations** (`data_optimization_recommendation.html`):
  - Manage optimization suggestions with fields like `priority`, `status`, and `description`.
- **Data Collection** (`data_collection.html`):
  - Track data collection processes with details like `collection_method`, `data_size`, and `responsible_person`.
- **Data Annotation** (`data_annotation.html`):
  - Manage annotation tasks (incomplete JavaScript; requires implementation similar to other HTML files).

## Security Best Practices

- **Secure Database Credentials**: Store credentials in a `.env` file or environment variables. Example `.env`:
  ```plaintext
  DB_URL=jdbc:mysql://localhost:3306/your_database
  DB_USER=your_user
  DB_PASSWORD=your_secure_password
  ```
  Load in Java using a library like `dotenv-java`.
- **Protect API Endpoints**: Secure endpoints (e.g., `/dataaugmentationstrategymanagement/`) with authentication (e.g., JWT, OAuth) and HTTPS.
- **Sanitize Inputs**: Validate and sanitize user inputs in HTML forms to prevent SQL injection and XSS attacks.
- **Private Repository**: Keep the GitHub repository private to protect sensitive SQL queries and endpoint details.
- **Remove Hardcoded Paths**: Replace hardcoded paths (e.g., `/dataaugmentationstrategymanagement/`) with configurable variables.

## Known Issues and Fixes

1. **Java Syntax Errors**:
   - In `DataAugmentationExecutionEntity.java`, `string` should be `String`, and some types (e.g., `Date` for `language`) are incorrect. Example fix:
     ```java
     private String task_id; // Changed from string
     private String language; // Changed from Date
     ```
   - Similar issues in other Java files (e.g., incorrect SQL types like `varchar` in method signatures).

2. **JavaScript Errors**:
   - HTML files use `$.getJson` (should be `$.getJSON`) and have undefined variables (e.g., `dataaugmentationstrategymanagement` in `dataaugmentationstrategymanagementExtract`).
   - Fix example for `data_augmentation_strategy_management.html`:
     ```javascript
     $.getJSON('/dataaugmentationstrategymanagement/dataaugmentationstrategymanagementExtract?strategy_id=' + id, function(val) {
         if (val.code == 200) {
             let data = val.data; // Use actual response data
             $('#strategy_id').val(data.strategy_id);
             // ... other fields
         }
     });
     ```

3. **Incomplete JavaScript**:
   - `data_annotation.html` lacks its JavaScript section. Implement it following the pattern of other HTML files (e.g., `data_collection.html`).

4. **Database Connection**:
   - The `Configure.conn` reference in SQL classes is undefined. Implement `Configure.java` as shown above.
   - Close database connections properly to avoid leaks.

5. **Security Risks**:
   - SQL queries in `DataAugmentationExecutionSql.java` and `DataCollectionSql.java` concatenate strings, risking SQL injection. Use parameterized queries:
     ```java
     String sql = "SELECT COUNT(*) FROM dataaugmentationexecution WHERE enable_pos_filtering = ?";
     ps = conn.prepareStatement(sql);
     ps.setInt(1, enable_pos_filtering);
     ```

## Contributing

Contributions are welcome! Please:
- Submit pull requests for bug fixes or enhancements.
- Open issues for bugs, feature requests, or security concerns.
- Follow coding standards and include tests for backend changes.

## License

[Specify your license here, e.g., MIT, Apache 2.0, or proprietary]

---

*This project emphasizes secure data management, inspired by privacy-focused services like Tuta, ensuring robust encryption and minimal data exposure.*
