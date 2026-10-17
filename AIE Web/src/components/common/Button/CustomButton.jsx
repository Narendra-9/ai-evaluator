import "./CustomButton.css"
export default function CustomButton({
  type = "Primary",
  onClick,
  text = "Button",
  disabled = false,
  loading = false,
  iconLeft = null,
  iconRight = null,
  className = "",
  style = {},
  id,
  name,
  title,
  ...restProps
}) {
  const baseClass = `button${type}`;

 
  return (
    <button
      id={id}
      name={name}
      title={title || text}
      className={`${baseClass}  ${className}`}
      onClick={onClick}
      disabled={disabled || loading}
      style={style}
      {...restProps}
    >
      {iconLeft && <span className="iconLeft">{iconLeft}</span>}

      {loading ? (
        <span className="loadingSpinner">Loading...</span>
      ) : (
        <span>{text}</span>
      )}

      {iconRight && <span className="iconRight">{iconRight}</span>}
    </button>
  );
}
