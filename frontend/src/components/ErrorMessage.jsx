export default function ErrorMessage({ message, banner = false }) {
  if (!message) return null
  return <p className={banner ? 'error banner' : 'error'} role="alert">{message}</p>
}
