const MAX_STARS = 3

export default function Stars({ count, big = false }) {
  return (
    <span className={big ? 'stars big-stars' : 'stars'} role="img" aria-label={`${count} de ${MAX_STARS} estrelas`}>
      {'★'.repeat(count)}<span>{'★'.repeat(MAX_STARS - count)}</span>
    </span>
  )
}
