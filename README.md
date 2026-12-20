# hibernate-many-to-many-mapping
# Hibernate Many-to-Many Mapping (`hibernateday06`)

A Java and Hibernate ORM console application demonstrating **bidirectional `@ManyToMany` entity mapping** between `Question` and `Answers` entities using **Oracle Database XE**, **Jakarta Persistence**, and **Project Lombok**.

## Features
- Bidirectional `@ManyToMany` relationship using a join table (`question_answer`)
- Owner side (`Question` → `que_value`) and Inverse side (`Answers` → `ans_value`)
- Cascade persistence (`CascadeType.ALL`) to automatically save associated records
- Lombok `@Data` with `@ToString.Exclude` to avoid `StackOverflowError` in bidirectional links
- Automatic schema creation and updates via `hbm2ddl.auto=update`

## Tech Stack
- **Language:** Java 17
- **ORM:** Hibernate Core (`7.3.11.Final`) / Jakarta Persistence
- **Database:** Oracle Database XE (`ojdbc8` `23.8.0.25.04`)
- **Build Tool:** Maven
- **Utilities:** Project Lombok (`1.18.48`)
- **IDE:** Eclipse IDE


## How to Run
1. **Clone the repository:**
   ```bash
   git clone [https://github.com/Utkarsh-FSD/hibernate-many-to-many-mapping.git](https://github.com/Utkarsh-FSD/hibernate-many-to-many-mapping.git)
