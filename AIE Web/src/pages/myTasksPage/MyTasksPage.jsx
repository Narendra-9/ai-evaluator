import styles from "./MyTasksPage.module.css";
import { EyeIcon } from "../../assets/icons/EyeIcon";
import { labels } from "../../constants/labelConfig";
import { useNavigate } from "react-router-dom";
import { useEffect, useState } from "react";
import axios from "axios";
import { useUser } from "../../context/UserContext";
import { formatDateTime } from "../../utils/formatDateTime";
const MyTasksPage = () => {
  const navigate = useNavigate();
  const [tableData, setTableData] = useState([]);
  const { user } = useUser();
  console.log(user);
 
  const handleViewUploadTask = (id) => {
    navigate("/upload-Task", { state: { id } });
  };
 
  useEffect(() => {
    if (user) {
      const fetchUserTasks = async () => {
        await axios
          .get(
            `${import.meta.env.VITE_API_BASE_URL}/tasks/employee/${user?.id}`
          )
          .then((res) => {
            setTableData(res.data);
          })
          .catch((err) => {
            console.log(err.data);
          });
      };
      fetchUserTasks();
    }
  }, [user]);
 
  return (
    <div className={styles.taskMainPage}>
      <div className={styles.tasksMainParent}>
        <h4>{labels.My_Task_Labels.LABEL_HEADING}</h4>
        <table className={`${styles.taskTable} table `}>
          <thead>
            <tr>
              <th>{labels.My_Task_Labels.LABEL_TASK_ID} </th>
              <th>{labels.My_Task_Labels.LABEL_TITLE}</th>
              <th>{labels.My_Task_Labels.LABEL_CREATED_DATE}</th>
              <th>{labels.My_Task_Labels.LABEL_DUE_DATE}</th>
              <th>{labels.My_Task_Labels.LABEL_STATUS}</th>
              <th>{labels.My_Task_Labels.LABEL_VIEW}</th>
            </tr>
          </thead>
          <tbody>
            {tableData.map((task) => (
              <tr key={task?.id}>
                <td>{task?.taskId}</td>
                <td>{task?.title}</td>
                <td>{formatDateTime(task?.createdDate)}</td>
                <td>
                  {task?.status === "SUBMITTED" ? (
                    <p>{formatDateTime(task?.dueDate)}</p>
                  ) : (
                    <p
                      style={{
                        color:
                          task?.dueDate && new Date(task.dueDate) < new Date()
                            ? "red"
                            : "black",
                      }}
                    >
                      {formatDateTime(task?.dueDate)}
                    </p>
                  )}
                </td>
 
                {task.status === "SUBMITTED" ? (
                  <td>
                    <p className={styles.submittedStatus}>{task?.status}</p>
                  </td>
                ) : (
                  <td>
                    <p className={styles.pendingStatus}>{task?.status}</p>
                  </td>
                )}
                <td key={task?.taskId}>
                  <EyeIcon onClick={() => handleViewUploadTask(task?.taskId)} />
                </td>
              </tr>
            ))}
          </tbody>
        </table>
      </div>
    </div>
  );
};
 
export default MyTasksPage;
 