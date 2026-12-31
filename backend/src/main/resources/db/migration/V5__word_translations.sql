-- Traduções cadastradas pelo painel; complementam o glossary.json.
create table word_translation (
    word        varchar(60) primary key,
    translation varchar(100) not null
);
