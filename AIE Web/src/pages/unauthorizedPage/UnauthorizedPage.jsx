import React from 'react';

const UnauthorizedPage = () => {
  return (
    <div style={styles.container}>
      <div style={styles.content}>
        <h1 style={styles.title}>Unauthorized Access</h1>
        <p style={styles.message}>You do not have permission to view this page.</p>
        <p style={styles.subMessage}>Please contact your administrator if you believe this is a mistake.</p>
      </div>
    </div>
  );
};

const styles = {
  container: {
    display: 'flex',
    justifyContent: 'center',
    alignItems: 'center',
    height: '100vh',
    backgroundColor: '#f8f9fa',
    margin: 0,
    padding: 0,
  },
  content: {
    textAlign: 'center',
    backgroundColor: '#ffffff',
    padding: '40px',
    borderRadius: '8px',
    boxShadow: '0 4px 8px rgba(0, 0, 0, 0.1)',
    maxWidth: '500px',
    width: '100%',
  },
  title: {
    fontSize: '50px',
    color: '#dc3545', // Red for emphasis
  },
  message: {
    fontSize: '18px',
    color: '#343a40',
  },
  subMessage: {
    fontSize: '14px',
    color: '#6c757d',
  },
};

export default UnauthorizedPage;
