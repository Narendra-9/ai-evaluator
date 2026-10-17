import React, { useState } from "react";
import styles from "./LoginPage.module.css";
import { labels } from "../../constants/labelConfig";
import CustomButton from "../../components/common/Button/CustomButton";
import ErrorIcon from "../../assets/icons/ErrorIcon";
import axios from "axios";
import toast from "react-hot-toast";
import { useUser } from "../../context/UserContext";

const LoginPage = () => {
  const [formState, setFormState] = useState({
    email: "",
    password: "",
  });

  const [formErrors, setFormErrors] = useState({ email: "", password: "" });

  const {login} = useUser();

  const handleChange = (e) => {
    const { id, value } = e.target;
    setFormState((prev) => ({ ...prev, [id]: value }));
    setFormErrors((prev) => ({ ...prev, [id]: "" }));
  };

  const validate = () => {
    let isValid = true;
    const errors = { email: "", password: "" };

    if (!formState.email.trim()) {
      errors.email = "Email is required";
      isValid = false;
    } else if (!/^[\w-.]+@([\w-]+\.)+[\w-]{2,4}$/.test(formState.email)) {
      errors.email = "Invalid email format";
      isValid = false;
    }

    if (!formState.password.trim()) {
      errors.password = "Password is required";
      isValid = false;
    }

    setFormErrors(errors);
    return isValid;
  };

  const handleLogin = async (e) => {
    e.preventDefault();

    if (!validate()) return;

    await axios
      .post("http://localhost:8085/api/user/login", formState)
      .then((res) => {
        toast.success(res?.data.message);
        login(res.data.data)
      })
      .catch((err) => {
        toast.error(<ErrorIcon /> + err.body?.data);
      });
  };

  return (
    <div className={styles.containerWrapper}>
      <div className={styles.cardWrapper}>
        <h4 className={styles.heading}>Welcome to AI-Evaluator</h4>
        <form onSubmit={handleLogin}>
          <div className={styles.inputGroup}>
            <label htmlFor="email" className={styles.label}>
              Email<strong className={styles.warning}>*</strong>
            </label>
            <div className={styles.inputWrapper}>
              <i className="bi bi-envelope-fill"></i>
              <input
                type="email"
                id="email"
                className={styles.inputField}
                value={formState.email}
                onChange={handleChange}
                placeholder="Enter Email"
              />
            </div>
            {formErrors.email && (
              <p className={styles.error}>
                <ErrorIcon /> {formErrors.email}
              </p>
            )}
          </div>
          <div className={styles.inputGroup}>
            <label htmlFor="password" className={styles.label}>
              Password<strong className={styles.warning}>*</strong>
            </label>
            <div className={styles.inputWrapper}>
              <i className="bi bi-lock-fill"></i>
              <input
                type="password"
                id="password"
                className={styles.inputField}
                value={formState.password}
                onChange={handleChange}
                placeholder="Enter Password"
              />
            </div>
            {formErrors.password && (
              <p className={styles.error}>
                <ErrorIcon /> {formErrors.password}
              </p>
            )}
          </div>
          <CustomButton text={labels.Login_labels.LABEL_LOGIN} />
        </form>
      </div>
    </div>
  );
};

export default LoginPage;
