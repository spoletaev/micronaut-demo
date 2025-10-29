create table users (
    id uuid primary key,
    username varchar(50) not null unique,
    password varchar(255) not null,
    email varchar(100) not null unique,
    created_at timestamptz not null,
    updated_at timestamptz  null
)