SET search_path TO library;

create sequence inventory_id_seq start with 100 increment by 50;

create table inventory
(
    id           bigint not null default nextval('library.inventory_id_seq'),
    book_title text   not null unique,
    quantity     bigint not null,
    primary key (id)
);

insert into inventory(book_title, quantity) values
('The Hunger Games', 400),
('To Kill a Mockingbird', 200),
('The Chronicles of Narnia', 300),
('Gone with the Wind', 100),
('The Fault in Our Stars', 40),
('The Giving Tree', 100),
('The Da Vinci Code', 1400),
('The Alchemist', 4200),
('The Little Prince', 430),
('A Thousand Splendid Suns', 405),
('A Game of Thrones', 300),
('The Book Thief', 4100),
('''One Flew Over the Cuckoo''s Nest', 4300),
('Fifty Shades of Grey', 700);
