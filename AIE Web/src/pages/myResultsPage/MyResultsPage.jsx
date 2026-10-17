import React, { useEffect, useState } from 'react'
import styles from "./MyResultsPage.module.css"
import { labels } from "../../constants/labelConfig";
import { EyeIcon } from "../../assets/icons/EyeIcon";
import { useNavigate } from 'react-router-dom';
import { useUser } from '../../context/UserContext';
import axios from 'axios';
import { formatDateTime } from '../../utils/formatDateTime';
 
const MyResultsPage = () => {
  const { user } = useUser();
  const navigate = useNavigate();
  const [evaluationResultDtos, setEvaluationResultDtos] = useState([]);
 
  const handleViewResultReport = (id) => {
    navigate("/result-report", {state:id});
  }
 
  useEffect(() => {
    if (user) {
      const handleFetchUserTaskResults = async () => {
        try {
          const response = await axios.get(`${import.meta.env.VITE_API_BASE_URL}/evaluations/employee/${user?.id}`);
          setEvaluationResultDtos(response.data);
        } catch (e) {
          console.log(e);
        }
      };
      handleFetchUserTaskResults()
    }
  }, [user]);
 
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
  }
 
  return (
    <div className={styles.resultsPage}>
      <h4>{labels.My_Results_Labels.LABEL_MY_EVALUATIONS_HEADER}</h4>
      <div>
        <table className={`${styles.resultsTable} table`}>
          <thead>
            <tr>
              <th>{labels.My_Results_Labels.LABEL_S_NO}</th>
              <th>{labels.My_Results_Labels.LABEL_TASK_ID}</th>
              <th>{labels.My_Results_Labels.LABEL_TASK_TITLE}</th>
              <th>{labels.My_Results_Labels.LABEL_TASK_TOTAL}</th>
              <th>{labels.My_Results_Labels.LABEL_MAX_SCORE}</th>
              <th>{labels.My_Results_Labels.LABEL_SUBMITED_DATE}</th>
              <th>{labels.My_Results_Labels.LABEL_TASK_RESULT}</th>
              <th>{labels.My_Results_Labels.LABEL_VIEW_CRITERIA_REPORT}</th>
            </tr>
          </thead>
          <tbody>
            {evaluationResultDtos?.map((evaluationResultDto, index) => {
              const score = evaluationResultDto?.totalScore;
              const maxScore = evaluationResultDto?.taskMaxScore;
              const { label, colorClass } = getResultLabelAndColor(score, maxScore); // Get the label and color
 
              return (
                <tr key={evaluationResultDto?.userProfileId}>
                  <td>{index + 1}</td>
                  <td>{evaluationResultDto?.fkTaskId}</td>
                  <td>{evaluationResultDto?.taskTitle}</td>
                  <td>{score}</td>
                  <td>{maxScore}</td>
                  <td>{formatDateTime(evaluationResultDto?.submitedAt)}</td>
                  <td className={colorClass}>{label}</td> {/* Conditional label with color */}
                  <td><EyeIcon onClick={() => handleViewResultReport(evaluationResultDto?.id)} /></td>
                </tr>
              )
            })}
          </tbody>
        </table>
      </div>
    </div>
  )
}
 
export default MyResultsPage;