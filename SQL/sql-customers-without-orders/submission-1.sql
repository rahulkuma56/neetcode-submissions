-- Write your query below
--select name from customers where id  not in (select customer_id from orders)

--Select name from customers  left join orders  on customers.id = orders.customer_id   where customer_id = null;

SELECT customers.name
FROM customers
LEFT JOIN orders ON customers.id = orders.customer_id
WHERE orders.customer_id IS NULL;