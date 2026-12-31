import { canSpeak, speak } from '../../speech'
import Sentence from '../Sentence'

export default function ChoiceExercise({ question, feedback, choice, disabled, onAnswer }) {
  return (
    <>
      {question.type === 'PICTURE' ? (
        <p className="picture" role="img" aria-label="Figura da pergunta">{question.prompt}</p>
      ) : (
        <Sentence sentence={question.prompt} glossary={question.glossary} />
      )}
      <ul className="options">
        {question.options.map((option, i) => {
          const state = !feedback ? '' : i === feedback.correctIndex ? 'correct' : i === choice ? 'wrong' : ''
          return (
            <li key={option}>
              <button type="button" className={`option ${state}`} disabled={disabled}
                onClick={() => onAnswer({ optionIndex: i })}>
                {option}
              </button>
              {question.type !== 'TRANSLATE' && canSpeak && (
                <button type="button" className="chip" aria-label={`Ouvir ${option}`} onClick={() => speak(option)}>🔊</button>
              )}
            </li>
          )
        })}
      </ul>
    </>
  )
}
