SET search_path TO orders;

insert into orders(id, order_number, customer_name, comments, created_at) values
(1, '16f69458-2f65-49ba-8779-bdaeafc7fa70', 'Belgacem' ,null, CURRENT_TIMESTAMP),
(2, '594943a8-d209-40b7-958c-e1efdf72877f', 'Bachir',null, CURRENT_TIMESTAMP),
(3, '748de59b-a4e7-46f1-94aa-f2faba8bb8c3', 'Najia',null, CURRENT_TIMESTAMP)
;
