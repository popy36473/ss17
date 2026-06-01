CREATE DATABASE todo_db;
CREATE TABLE tasks (
     id SERIAL PRIMARY KEY,
     task_name VARCHAR(100) NOT NULL,
     status VARCHAR(50) NOT NULL
);

CREATE OR REPLACE PROCEDURE add_task(
    p_task_name VARCHAR,
    p_status VARCHAR
)
    LANGUAGE plpgsql
AS $$
BEGIN
    INSERT INTO tasks(task_name, status)
    VALUES (p_task_name, p_status);
END;
$$;

CREATE OR REPLACE FUNCTION list_tasks()
    RETURNS TABLE (
                      id INT,
                      task_name VARCHAR,
                      status VARCHAR
                  )
    LANGUAGE plpgsql
AS $$
BEGIN
    RETURN QUERY
        SELECT t.id, t.task_name, t.status
        FROM tasks t
        ORDER BY t.id;
END;
$$;

CREATE OR REPLACE PROCEDURE update_task_status(
    p_id INT,
    p_status VARCHAR
)
    LANGUAGE plpgsql
AS $$
BEGIN
    UPDATE tasks
    SET status = p_status
    WHERE id = p_id;
END;
$$;

CREATE OR REPLACE PROCEDURE delete_task(
    p_id INT
)
    LANGUAGE plpgsql
AS $$
BEGIN
    DELETE FROM tasks
    WHERE id = p_id;
END;
$$;

CREATE OR REPLACE FUNCTION search_task_by_name(
    p_task_name VARCHAR
)
    RETURNS TABLE (
                      id INT,
                      task_name VARCHAR,
                      status VARCHAR
                  )
    LANGUAGE plpgsql
AS $$
BEGIN
    RETURN QUERY
        SELECT t.id, t.task_name, t.status
        FROM tasks t
        WHERE LOWER(t.task_name) LIKE LOWER('%' || p_task_name || '%')
        ORDER BY t.id;
END;
$$;

CREATE OR REPLACE FUNCTION task_statistics()
    RETURNS TABLE (
                      status VARCHAR,
                      total BIGINT
                  )
    LANGUAGE plpgsql
AS $$
BEGIN
    RETURN QUERY
        SELECT t.status, COUNT(*) AS total
        FROM tasks t
        GROUP BY t.status
        ORDER BY t.status;
END;
$$;