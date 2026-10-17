SET search_path TO development;

-- Create table for user profile
CREATE TABLE user_profile (
    id INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    name TEXT NOT NULL,
    email TEXT UNIQUE NOT NULL,
    password TEXT NOT NULL,
    role TEXT NOT NULL
);

-- Create table for task definition
CREATE TABLE task_definition (
    id INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    title TEXT NOT NULL,
    description TEXT NOT NULL,
    reference_summary TEXT,
    created_date TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    due_date TIMESTAMP NOT NULL,
    task_max_score BIGINT NOT NULL DEFAULT 0
);

-- Create table for rubric item
CREATE TABLE rubric_item (
    id INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    fk_task_id INTEGER NOT NULL,
    criteria_name TEXT NOT NULL,
    description TEXT NOT NULL,
    max_score INTEGER NOT NULL,
    FOREIGN KEY (fk_task_id) REFERENCES task_definition(id)
);

-- Create table for evaluation result
CREATE TABLE evaluation_result (
    id SERIAL PRIMARY KEY,
    fk_emp_id INTEGER NOT NULL,
    fk_task_id INTEGER NOT NULL,
    submited_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    total_score NUMERIC(5,2),
    ai_feedback TEXT,
    FOREIGN KEY (fk_emp_id) REFERENCES user_profile(id),
    FOREIGN KEY (fk_task_id) REFERENCES task_definition(id)
);

-- Create table for criteria score
CREATE TABLE criteria_score (
    id SERIAL PRIMARY KEY,
    fk_result_id INTEGER NOT NULL,
    criteria_name TEXT NOT NULL,
    score NUMERIC(5,2) NOT NULL,
    comment TEXT NOT NULL,
    max_score BIGINT NOT NULL DEFAULT 10,
    FOREIGN KEY (fk_result_id) REFERENCES evaluation_result(id)
);
