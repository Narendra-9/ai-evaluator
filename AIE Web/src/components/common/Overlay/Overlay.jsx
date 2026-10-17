import React from 'react'

const Overlay = ({ visible, onClick }) => {
    if (!visible) return null;
  return (
    <div
      onClick={onClick}
      style={{
        position: 'fixed',
        top: 0,
        left: 0,
        width: '100vw',
        height: '100vh',
        backgroundColor: 'rgba(0, 0, 0, 0.4)', // light black with transparency
        zIndex: 9999,
        backdropFilter: 'blur(2px)', // optional: soft blur effect
      }}
    />
  );
};

export default Overlay