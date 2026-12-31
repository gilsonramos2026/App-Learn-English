-- O login passa de telefone para e-mail. Contas criadas por telefone são descartadas.
delete from lesson;
delete from phase_progress;
delete from player;
drop table access_code;

alter table player drop column phone;
alter table player add column email varchar(120) not null;
alter table player add constraint uk_player_email unique (email);
alter table player add column streak integer default 0 not null;
alter table player add column last_study_date date;

create table access_code (
    email      varchar(120) primary key,
    code_hash  varchar(64) not null,
    sent_at    timestamp with time zone not null,
    expires_at timestamp with time zone not null,
    attempts   integer     not null
);

alter table lesson alter column phase_id drop not null;
alter table question add column active boolean default true not null;
create sequence question_seq start with 1000 increment by 1;

create table mistake (
    id          uuid primary key,
    player_id   uuid   not null references player (id),
    question_id bigint not null references question (id),
    constraint uk_mistake unique (player_id, question_id)
);

create table daily_activity (
    id         uuid primary key,
    player_id  uuid    not null references player (id),
    study_date date    not null,
    xp         integer not null,
    version    bigint  not null,
    constraint uk_daily_activity unique (player_id, study_date)
);
create index idx_daily_activity_date on daily_activity (study_date);
