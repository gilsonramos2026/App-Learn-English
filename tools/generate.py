"""Gera V2__content.sql e glossary.json. Falha se faltar traducao de alguma palavra em ingles."""
import json, pathlib, re, sys
sys.dont_write_bytecode = True
from content import PHASES
from glossary import GLOSSARY

ROOT = pathlib.Path(__file__).resolve().parent.parent / "backend/src/main/resources"
words = lambda s: [w.lower() for w in re.findall(r"[A-Za-z]+(?:'[A-Za-z]+)?", s)]
q = lambda s: "'" + s.replace("'", "''") + "'"

from content_extra import EXTRA

phases, used = [], set()


def build(position, level, kind, items, qid):
    """Devolve as linhas SQL de uma fase, numerando a partir de qid + 1."""
    result = []
    pool = [item[1].replace("-", " ") for item in items] if kind == "PICTURE" else []
    for i, item in enumerate(items):
        qid += 1
        if kind == "PICTURE":
            emoji, word, pt = item
            word = word.replace("-", " ")
            prompt, correct = emoji, word
            wrong = [pool[(i + d) % 10] for d in (1, 4, 7)]
            article = "" if word in ("milk", "rice", "meat", "fire") else ("an " if word[0] in "aeio" else "a ")
            if word == "moon":
                article = "the "
            sentence, translation = f"It is {article}{word}.", f"É {pt}."
            explanation = f"{word.capitalize()}: {pt}."
            english = [sentence]
        elif kind == "COMPLETE":
            prompt, correct, *wrong, translation, explanation = item
            sentence = prompt.replace("___", correct)
            sentence = sentence[0].upper() + sentence[1:]
            english = [prompt, correct, *wrong]
        else:
            prompt, correct, *wrong, explanation = item
            sentence, translation = prompt, correct
            english = [prompt]
        options = list(wrong)
        index = (qid * 3 + qid // 4) % 4
        options.insert(index, correct)
        assert len(wrong) == 3 and len(set(options)) == 4, prompt
        for text in english:
            used.update(words(text))
        result.append(f"({qid},{position},{q(kind)},{q(prompt)},{','.join(map(q, options))},{index},{q(sentence)},{q(translation)},{q(explanation)})")
    return result


questions, extra = [], []
assert len(EXTRA) == len(PHASES)
for position, (level, title, icon, kind, items) in enumerate(PHASES, 1):
    assert len(items) == 10 and len(EXTRA[position - 1]) == 10, title
    phases.append(f"({position},{q(level)},{position},{q(title)},{q(icon)})")
    questions += build(position, level, kind, items, len(questions))
    extra += build(position, level, kind, EXTRA[position - 1], 180 + len(extra))

table = dict(line.split("=", 1) for line in re.split(r"[|\n]", GLOSSARY) if "=" in line)
missing = sorted(used - table.keys())
if missing:
    sys.exit("sem traducao: " + " ".join(missing))

sql = ("insert into phase (id, level, position, title, icon) values\n" + ",\n".join(phases) + ";\n\n"
       "insert into question (id, phase_id, type, prompt, option_a, option_b, option_c, option_d,\n"
       "                      correct_index, full_sentence, translation, explanation) values\n" + ",\n".join(questions) + ";\n")
(ROOT / "db/migration").mkdir(parents=True, exist_ok=True)
(ROOT / "db/migration/V2__content.sql").write_text(sql, encoding="utf-8")
columns = ("insert into question (id, phase_id, type, prompt, option_a, option_b, option_c, option_d,\n"
           "                      correct_index, full_sentence, translation, explanation) values\n")
(ROOT / "db/migration/V4__more_questions.sql").write_text(columns + ",\n".join(extra) + ";\n", encoding="utf-8")
(ROOT / "glossary.json").write_text(json.dumps({w: table[w] for w in sorted(used)}, ensure_ascii=False, indent=1), encoding="utf-8")
print(f"{len(phases)} fases, {len(questions) + len(extra)} perguntas, {len(used)} palavras")
