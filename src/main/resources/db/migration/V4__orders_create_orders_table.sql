SET search_path TO orders;

create sequence order_id_seq start with 1 increment by 1;

create table orders
(
    id               bigint    not null default nextval('orders.order_id_seq'),
    order_number     text      not null unique,
    customer_name    text      not null,
    comments         text,
    created_at       timestamp not null,
    updated_at       timestamp,
    primary key (id)
);
create sequence order_item_id_seq start with 1 increment by 1;
create table order_items
(
    id               bigint    not null default nextval('orders.order_item_id_seq'),
    title     text      not null,
    price    text      not null,
    quantity         int       not null,
    order_id     int  not null,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    primary key (id)
);
SELECT setval('orders.order_item_id_seq', (SELECT COALESCE(MAX(id), 0) + 1 FROM order_items));
SELECT setval('orders.order_id_seq', (SELECT COALESCE(MAX(id), 0) + 1 FROM orders));