-- Write your query below
--select employee_id, salary as bonus from employees where employee_id%2 =1 and name not like 'M%';

SELECT 
    employee_id,
    CASE 
        WHEN employee_id % 2 = 1 AND name NOT LIKE 'M%' THEN salary
        ELSE 0
    END AS bonus
FROM employees
ORDER BY employee_id;