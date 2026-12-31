import BuildExercise from './BuildExercise'
import ChoiceExercise from './ChoiceExercise'
import ListenExercise from './ListenExercise'
import SpeakExercise from './SpeakExercise'

const BY_MODE = { CHOICE: ChoiceExercise, BUILD: BuildExercise, LISTEN: ListenExercise, SPEAK: SpeakExercise }

export default function Exercise(props) {
  const Current = BY_MODE[props.question.mode] ?? ChoiceExercise
  return <Current {...props} />
}
