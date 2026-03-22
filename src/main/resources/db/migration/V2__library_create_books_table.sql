SET search_path TO library;

create sequence book_id_seq start with 100 increment by 50;

create table books
(
    id          bigint  not null default nextval('library.book_id_seq'),
    title        text    not null unique,
    author        text    not null,
    price       numeric not null,
    primary key (id)
);
