import React from 'react'

const PlusIcon = ({onClick}) => {
  return (
     <svg
      width="24"
      onClick={onClick}
      height="24"
      viewBox="0 0 24 24"
      fill="none"
      xmlns="http://www.w3.org/2000/svg"
    >
      <path
        d="M5.50022 12L5.49987 11.8569L5.50022 12ZM5.50022 12L5.49987 12.1431L5.50022 12ZM3.99991 11.5C4.13771 11.5 4.26168 11.5551 4.35273 11.6458L4.70336 12L4.35274 12.3542C4.26185 12.4447 4.13793 12.4998 3.99991 12.4998C3.7238 12.4998 3.5 12.276 3.5 11.9999C3.5 11.7238 3.7238 11.5 3.99991 11.5Z"
        fill="#ff5640"
        stroke="#ff5640"
      />
      <path
        d="M7 12H20"
        stroke="#ff5640"
        strokeWidth="2"
        strokeLinecap="round"
      />
      <path
        d="M12 4L12 20"
        stroke="#ff5640"
        strokeWidth="2"
        strokeLinecap="round"
      />
    </svg>
  )
}

export default PlusIcon