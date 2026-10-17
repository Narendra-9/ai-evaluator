import React, { useEffect, useState } from "react";
import styles from "./ResultReport.module.css";
import { labels } from "../../constants/labelConfig";
import PieChart from "../../components/common/pieChart/PieChart";
import { formatDateTime } from "../../utils/formatDateTime";
import axios from "axios";
import { useLocation } from "react-router-dom";

const ResultReport = () => {
  const [taskData, setTaskData] = useState({});
  const location = useLocation();
  const id = location?.state || {};
  
  useEffect(() => {
    if (id) {
      const fetchTaskResult = async () => {
        try {
          const response = await axios.get(
            `${
              import.meta.env.VITE_API_BASE_URL
            }/evaluations/${id}/withCriteria`
          );
          setTaskData(response.data);
        } catch (e) {
          console.log(e);
        }
      };
      fetchTaskResult();
    }
  }, [id]);

  return (
    <div className={styles.myResultReport}>
      <h4>{labels.My_Results_Labels.LABEL_OVERALL_FEEDBACK}</h4>
      <div className={`container ${styles.evaluationWrapper}`}>
        <div className={`${styles.evaluationBlock}`}>
          <div className="d-flex flex-wrap justify-content-between align-items-center mb-3">
            <div className="d-flex align-items-center gap-2">
              <i className="bi  bi-list-task  fs-4"></i>
              <div className={styles.meta}>
                <span className={styles.metaLabel}>Title</span>
                <span className={styles.metaValue}>{taskData?.taskTitle}</span>
              </div>
            </div>
            <div className="d-flex align-items-center gap-2">
              <i className="bi bi-calendar-event-fill  fs-5"></i>
              <div className={styles.meta}>
                <span className={styles.metaLabel}>Submited Date</span>
                <span className={styles.metaValue}>
                  {formatDateTime(taskData?.submitedAt)}
                </span>
              </div>
            </div>
            <div className="d-flex align-items-center gap-2 mt-2 mt-md-0">
              <i className="bi bi-bar-chart-fill text-success fs-5"></i>
              <div className={styles.meta}>
                <span className={styles.metaLabel}>Score</span>
                <span className={styles.score}>
                  {taskData?.totalScore} / {taskData?.taskMaxScore}
                </span>
              </div>
            </div>
          </div>
          <div className="d-flex align-items-start">
            <i className="bi bi-chat-square-quote-fill text-secondary fs-5 me-2 mt-1"></i>
            <div>
              <span className={styles.metaLabel}>Feedback</span>
              <p className={styles.feedback}>{taskData?.aiFeedback}</p>
            </div>
          </div>
        </div>
      </div>
      <div>
        <h4 className={`$text-decoration-underline ${styles.individualRubricScore}`}>Individual Rubric Score</h4>
      </div>

      {taskData?.criteriaScores?.map((rubric,index) => {
        return (
          <div key={index} className={`container ${styles.scoreWrapper}`}>
            <div className={`${styles.scoreBlock}`}>
              <div className="col-2">
                <PieChart score={rubric?.score} maxScore={rubric?.maxScore} />
              </div>
              <div className="d-flex  flex-column w-75">
                <div className="d-flex justify-content-between">
                  <div className={styles.meta}>
                    <span className={styles.CriteriaLabel}>Criteria Name</span>
                    <span className={styles.CriteriaValue}>
                      {rubric?.criteriaName}
                    </span>
                  </div>
                  <div>
                    <div className={styles.meta}>
                      <span className={styles.CriteriaLabel}>Score</span>
                      <span className={styles.CriteriaValue}>
                        {rubric?.score}/ {rubric?.maxScore}
                      </span>
                    </div>
                  </div>
                </div>
                <div className="d-flex align-items-start ">
                  <i className="bi bi-chat-square-quote-fill text-secondary fs-5 me-2 mt-1"></i>
                  <div>
                    <span className={styles.metaLabel}>feedback</span>
                    <p className={styles.feedback}>{rubric?.comment}</p>
                  </div>
                </div>
              </div>
            </div>
          </div>
        );
      })}
    </div>
  );
};

export default ResultReport;
