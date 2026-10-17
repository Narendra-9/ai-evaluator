-- Set the schema to "development"
SET search_path TO development;

-- Insert data into user_profile table
INSERT INTO user_profile (name, email, password, role) 
VALUES
    ('Aarav Mehta', 'aarav.mehta@example.com', '12345', 'USER'),
    ('Diya Nair', 'diya.nair@example.com', '12345', 'MANAGER'),
    ('Rohan Kulkarni', 'rohan.kulkarni@example.com', '12345', 'MANAGER'),
    ('Ananya Iyer', 'ananya.iyer@example.com', '12345', 'MANAGER'),
    ('Kabir Malhotra', 'kabir.malhotra@example.com', '12345', 'MANAGER'),
    ('Meera Pillai', 'meera.pillai@example.com', '12345', 'MANAGER'),
    ('Arjun Deshmukh', 'arjun.deshmukh@example.com', '12345', 'USER'),
    ('Isha Banerjee', 'isha.banerjee@example.com', '12345', 'USER'),
    ('Vikram Rao', 'vikram.rao@example.com', '12345', 'USER');

-- Insert data into task_definition table for Online Exam Portal
INSERT INTO task_definition (title, description, reference_summary, created_date, due_date, task_max_score)
VALUES
    ('Online Exam Portal', 
        'Create a system for students to register, take exams, and view scores. Backend should be in Spring Boot, frontend in React.',
        'The solution must include: Exam and student APIs, Exam submission and score calculation logic, React interface with routing and conditional rendering, Frontend validation and result display',
        CURRENT_TIMESTAMP,
        CURRENT_TIMESTAMP + INTERVAL '5 hours',
        50
    );

-- Insert data into rubric_item table for Online Exam Portal (Task ID 2)
INSERT INTO rubric_item (fk_task_id, criteria_name, description, max_score)
VALUES
    (1, 'Student Registration', 'User should be able to register as a student with validation.', 10),
    (1, 'Exam Functionality', 'Students can start, submit, and receive exam results.', 10),
    (1, 'Score Handling', 'Backend calculates and stores exam scores accurately.', 10),
    (1, 'UI Responsiveness', 'Frontend displays results clearly and reacts to user flow.', 10),
    (1, 'Security & Validation', 'Prevent cheating, validate input, and restrict unauthorized access.', 10);

-- Insert data into task_definition table for Library Management System
INSERT INTO task_definition (title, description, reference_summary, created_date, due_date, task_max_score)
VALUES
    ('Library Management System', 
        'Build a full-stack web application to manage books, users, and borrow/return transactions in a library. The backend should be in Spring Boot and frontend in React.',
        'The ideal solution should:- Implement REST APIs for managing books, members, and transactions- Include borrowing and returning book functionality, Provide a React UI with forms, data tables, and alerts- Include validation, clean error handling, and consistent design across components',
        CURRENT_TIMESTAMP,
        CURRENT_TIMESTAMP + INTERVAL '5 hours',
        50
    );

-- Insert data into rubric_item table for Library Management System (Task ID 3)
INSERT INTO rubric_item (fk_task_id, criteria_name, description, max_score)
VALUES
    (2, 'Book Management APIs', 'Implement CRUD APIs to add, update, delete, and view books using RESTful design.', 10),
    (2, 'Borrow/Return Logic', 'Implement borrowing and returning of books with proper status tracking and edge-case handling.', 10),
    (2, 'Frontend Design', 'Build a clean and responsive React UI with book listings, borrow/return forms, and navigation.', 10),
    (2, 'Validation', 'Validate all input data both on frontend (React) and backend (Spring Boot).', 10),
    (2, 'Error Handling & Feedback', 'Handle exceptions gracefully and show clear error/success messages in UI.', 10),
    (2, 'Authentication (Bonus)', 'Secure access with login and role-based views (admin vs user).', 5);
