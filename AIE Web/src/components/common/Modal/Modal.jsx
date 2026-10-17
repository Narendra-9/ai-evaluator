import React, { useEffect } from 'react'

const Modal = ({onClose,open,children}) => {

    
  useEffect(() => {
    if (open) {
      document.body.style.overflow = 'hidden';
    } else {
      document.body.style.overflow = '';
    }
    return () => {
      document.body.style.overflow = '';
    };
  }, [open]);

  if (!open) return null;
  return (
    <>
    <div
        onClick={onClose}
        style={{
          position: 'fixed',
          top: 0,
          left: 0,
          width: '100vw',
          height: '100vh',
          backgroundColor: 'rgba(0, 0, 0, 0.4)',
          zIndex: 9999,
        }}
      />

     
      <div
        onClick={(e) => e.stopPropagation()}
        style={{
          position: 'fixed',
          top: '50%',
          left: '50%',
          transform: 'translate(-50%, -50%)',
          backgroundColor: 'white',
          padding: '0.1rem',
          borderRadius: '5px',
          zIndex: 10000,
          width:"auto",
          boxShadow: '0 4px 12px rgba(0, 0, 0, 0.2)',
        }}
      >
        {children}
      </div>
      </>   
  )
}

export default Modal