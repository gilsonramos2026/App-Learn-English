create table phase (
    id       bigint primary key,
    level    varchar(15) not null,
    position integer     not null unique,
    title    varchar(60) not null,
    icon     varchar(16) not null
);

create table question (
    id            bigint primary key,
    phase_id      bigint       not null references phase (id),
    type          varchar(10)  not null,
    prompt        varchar(300) not null,
    option_a      varchar(150) not null,
    option_b      varchar(150) not null,
    option_c      varchar(150) not null,
    option_d      varchar(150) not null,
    correct_index integer      not null check (correct_index between 0 and 3),
    full_sentence varchar(300) not null,
    translation   varchar(300) not null,
    explanation   varchar(500) not null
);
create index idx_question_phase on question (phase_id);

create table player (
    id               uuid primary key,
    nickname         varchar(30) not null,
    phone            varchar(16) not null unique,
    token_hash       varchar(64) not null unique,
    token_expires_at timestamp with time zone not null,
    xp               bigint      not null,
    created_at       timestamp with time zone not null,
    version          bigint      not null
);
create index idx_player_ranking on player (xp desc);

create table access_code (
    phone      varchar(16) primary key,
    code_hash  varchar(64) not null,
    sent_at    timestamp with time zone not null,
    expires_at timestamp with time zone not null,
    attempts   integer     not null
);

create table lesson (
    id            uuid primary key,
    player_id     uuid         not null references player (id),
    phase_id      bigint       not null references phase (id),
    question_ids  varchar(200) not null,
    position      integer      not null,
    correct_count integer      not null,
    xp_earned     integer      not null,
    created_at    timestamp with time zone not null,
    version       bigint       not null
);

create table phase_progress (
    id         uuid primary key,
    player_id  uuid    not null references player (id),
    phase_id   bigint  not null references phase (id),
    best_score integer not null,
    version    bigint  not null,
    constraint uk_phase_progress unique (player_id, phase_id)
);
