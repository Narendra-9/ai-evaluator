import React, { useEffect, useState } from "react";
import axios from "axios";
import styles from "./ViewTaskDefination.module.css";
import { labels } from "../../../constants/labelConfig";
import { formatDateTime } from "../../../utils/formatDateTime";
import { EyeIcon } from "../../../assets/icons/EyeIcon";
import { useNavigate } from "react-router-dom";
const ViewTaskDefination = () => {
  const [taskDefinitionDto, setTaskDefinitionDto] = useState([]);
  const navigate = useNavigate();
  useEffect(() => {
    const handletaskEvaluationOverview = async () => {
      try {
        const response = await axios.get(
          `${import.meta.env.VITE_API_BASE_URL}/tasks`
        );
        setTaskDefinitionDto(response?.data);
      } catch (e) {
        console.log(e);
      }
    };
    handletaskEvaluationOverview();
  }, []);

  const handleViewEmployeeTaskScores = (id) => {
    navigate("/employee-results", { state: { id } });
  };

  return (
    <div className={styles.viewTasks}>
      <h4>Tasks</h4>

      <table className={`${styles.taskTable} table `}>
        <thead>
          <tr>
            <th>{labels.My_Task_Labels.LABEL_TASK_ID} </th>
            <th>{labels.My_Task_Labels.LABEL_TITLE}</th>
            <th>{labels.My_Task_Labels.LABEL_CREATED_DATE}</th>
            <th>{labels.My_Task_Labels.LABEL_DUE_DATE}</th>
            <th>{labels.My_Results_Labels.LABEL_MAX_SCORE}</th>
            <th>{labels.My_Task_Labels.LABEL_VIEW}</th>
          </tr>
        </thead>
        <tbody>
          {taskDefinitionDto?.map((task) => {
            return (
              <tr key={task?.id}>
                <td>{task?.id}</td>
                <td>{task?.title}</td>
                <td>{formatDateTime(task?.createdDate)}</td>
                <td>{formatDateTime(task?.dueDate)}</td>
                <td>{task?.taskMaxScore}</td>
                <td key={task?.id}>
                  <EyeIcon
                    onClick={() => handleViewEmployeeTaskScores(task?.id)}
                  />
                </td>
              </tr>
            );
          })}
        </tbody>
      </table>
    </div>
  );
};

export default ViewTaskDefination;
