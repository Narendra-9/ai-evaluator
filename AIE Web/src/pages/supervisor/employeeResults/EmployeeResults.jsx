import axios from "axios";
import React, { useEffect, useState } from "react";
import { useLocation } from "react-router-dom";
import styles from "./EmployeeResults.module.css";
import { formatDateTime } from "../../../utils/formatDateTime";
import { labels } from "../../../constants/labelConfig";
const EmployeeResults = () => {
  const location = useLocation();
  const { id } = location?.state || {};

  const [taskEvaluationOverviewDTO, setTaskEvaluationOverviewDTO] = useState(
    []
  );

  useEffect(() => {
    if (id) {
      const fetchEmployeeResults = async () => {
        try {
          const response = await axios.get(
            `${import.meta.env.VITE_API_BASE_URL}/evaluations/task/${id}`
          );
          setTaskEvaluationOverviewDTO(response.data);
        } catch (e) {
          console.log(e);
        }
      };
      fetchEmployeeResults();
    }
  }, [id]);

  // Function to determine the result label and color based on the score percentage
  const getResultLabelAndColor = (score, maxScore) => {
    const percentage = (score / maxScore) * 100;

    if (percentage >= 75) {
      return { label: "Excellent", colorClass: styles.excellent }; // Green for Excellent
    } else if (percentage >= 60) {
      return { label: "Good", colorClass: styles.good }; // Yellow for Good
    } else if (percentage >= 50) {
      return { label: "Moderate", colorClass: styles.moderate }; // Orange for Moderate
    } else {
      return { label: "Poor", colorClass: styles.poor }; // Red for Poor
    }
  };

  return (
    <div className={styles.employeeResults}>
      <h4>Employee Results</h4>
      <table className={`${styles.taskTable} table `}>
        <thead>
          <tr>
            <th>{labels.Employee_Results.LABEL_EMPLOYEE_NAME} </th>
            <th>{labels.Employee_Results.LABEL_SUBMITED_DATE}</th>
            <th>{labels.CreateTaskPageLabels.maxScore}</th>
            <th>{labels.Employee_Results.LABELS_USER_SCORE}</th>
            <th>{labels.My_Results_Labels.LABEL_TASK_RESULT}</th>
          </tr>
        </thead>
        <tbody>
          {taskEvaluationOverviewDTO?.map((result) => {
            const score = result?.totalScore;
            const maxScore = result?.taskMaxScore;
            const { label, colorClass } = getResultLabelAndColor(
              score,
              maxScore
            ); // Get the label and color

            return (
              <tr key={result?.userName}>
                <td>{result?.userName}</td>
                <td>{formatDateTime(result?.submittedAt)}</td>
                <td>{result?.taskMaxScore}</td>
                <td>{result?.totalScore}</td>
                <td className={colorClass}>{label}</td> {/* Conditional label with color */}
              </tr>
            );
          })}
        </tbody>
      </table>
    </div>
  );
};

export default EmployeeResults;
