import { useEffect, useRef, useState } from "react";
import PlusIcon from "../../assets/icons/PlusIcon";
import styles from "./UploadTask.module.css";
import CustomButton from "../../components/common/Button/CustomButton";
import { RxCross2 } from "react-icons/rx";
import toast from "react-hot-toast";
import ProgressBar from "react-bootstrap/ProgressBar";
import Overlay from "../../components/common/Overlay/Overlay";
import Modal from "../../components/common/Modal/Modal";
import axios from "axios";
import Swal from "sweetalert2";
import { useLocation, useNavigate } from "react-router-dom";
import { useUser } from "../../context/UserContext";
import { formatDateTime } from "../../utils/formatDateTime";
const UploadTask = () => {
  const inputRef = useRef();
  const [fileName, setFileName] = useState("");
  const [taskDetails, setTaskDetails] = useState({});
  const [loading, setLoading] = useState(false);
  const [progress, setProgress] = useState(0);
  const location = useLocation();
  const { id } = location?.state || {};
  const { user } = useUser();
  const navigate = useNavigate();
 
  useEffect(() => {
    let interval;
    if (loading) {
      setProgress(0);
      interval = setInterval(() => {
        setProgress((prev) => {
          if (prev >= 90) return prev; // don't go past 90 until backend responds
          return prev + Math.floor(Math.random() * 5) + 1; // increase slowly
        });
      }, 300);
    }
    return () => clearInterval(interval);
  }, [loading]);
  const progressRef = useRef(0);
  const intervalRef = useRef(null);
  useEffect(() => {
    if (id) {
      const getTaskWithRubric = async () => {
        try {
          const response = await axios.get(
            `${import.meta.env.VITE_API_BASE_URL}/tasks/${id}`
          );
          setTaskDetails(response.data);
        } catch (e) {
          console.log(e);
        }
      };
 
      getTaskWithRubric();
    }
  }, [id]);
 
  const handleIconClick = () => {
    inputRef.current.click();
  };
 
  const handleFileChange = (e) => {
    const file = e.target.files[0];
    if (file) {
      setFileName(file.name);
    }
  };
 
  const handleRemoveFile = (e) => {
    e.stopPropagation();
    inputRef.current.value = "";
    setFileName("");
  };
 
  const handleUpload = async (e) => {
    e.stopPropagation();
 
    if (!fileName) {
      toast.error("Upload file");
      return;
    }
 
    setLoading(true);
    const formData = new FormData();
    formData.append("file", inputRef.current.files[0]);
 
    // Smooth progress
 
    const startFakeProgress = () => {
      intervalRef.current = setInterval(() => {
        setProgress((prev) => {
          const next = prev + 1;
          if (next < 90) {
            progressRef.current = next;
            return next;
          } else {
            clearInterval(intervalRef.current);
            return prev;
          }
        });
      }, 50); // Change 50ms for speed (lower = faster)
    };
 
    startFakeProgress();
 
    try {
      await axios.post(
        `${
          import.meta.env.VITE_API_BASE_URL
        }/evaluate/upload?taskId=${id}&empId=${user?.id}`,
        formData,
        {
          headers: { "Content-Type": "multipart/form-data" },
          onUploadProgress: (event) => {
            const realPercent = Math.round((event.loaded * 100) / event.total);
            if (realPercent > progressRef.current && realPercent < 90) {
              setProgress(realPercent);
              progressRef.current = realPercent;
            }
          },
        }
      );
 
      clearInterval(intervalRef.current);
      setProgress(100);
      setLoading(false);
 
      setTimeout(() => {
        setProgress(0);
      }, 1000);
 
      Swal.fire({
        title: "Evaluation Completed",
        text: "Task Evaluated Successfully. Check Score.",
        icon: "success",
        confirmButtonText: "View Score",
      }).then((result) => {
        if (result.isConfirmed) {
          navigate("/my-results");
        }
      });
    } catch (error) {
      clearInterval(intervalRef.current);
      console.error("Upload failed", error);
      setLoading(false);
      setProgress(0);
    }
  };
 
  return (
    <div className={styles.taskUploadContainer}>
      <div className={styles.taskpreview}>
        <div className={styles.taskHeader}>
          <div className={styles.taskId}>
            <p>Task-{taskDetails?.id}</p>
          </div>
          <div className={styles.title}>
            <h6>{taskDetails?.title}</h6>
          </div>
        </div>
        <div className={styles.taskContent}>
          <h6>
            <strong>Description : </strong>
            <span className={styles.taskContentData}>
              {taskDetails?.description}
            </span>
          </h6>
 
          {taskDetails?.referenceSummary && (
            <h6>
              <strong>Reference Summary : </strong>
              <span className={styles.taskContentData}>
                {taskDetails?.referenceSummary}
              </span>
            </h6>
          )}
 
          <h6>
            <strong> Created Date : </strong>
            <span className={styles.taskContentData}>
              {formatDateTime(taskDetails?.createdDate)}
            </span>
          </h6>
          <h6>
            <strong> Due Date : </strong>
            <span className={styles.taskContentData}>
              {formatDateTime(taskDetails?.dueDate)}
            </span>
          </h6>
          <div className={styles.rubickTask}>
            <h6>
              <strong> Rubrics :</strong>
            </h6>
 
            <div className="ps-3">
              {taskDetails?.rubricItemDtos?.map((rubic, index) => {
                return (
                  <div key={index}>
                    <p className={styles.rubricsHeaders}>
                      {rubic?.criteriaName} ({rubic?.maxScore} Marks)
                    </p>
                    <ul>
                      <li className={styles.listItems}>{rubic?.description}</li>
                    </ul>
                  </div>
                );
              })}
            </div>
          </div>
        </div>
      </div>
      {/* <Overlay visible={true} /> */}
      <div className={styles.uploadFileSection}>
        <div className={styles.uploadFiletitle}>
          <h6>Upload task</h6>
        </div>
        <div className={styles.taskFileUpload}>
          <input
            type="file"
            ref={inputRef}
            style={{ display: "none" }}
            onChange={handleFileChange}
            accept=".zip"
          />
          <div>
            {new Date(taskDetails?.dueDate) < new Date() ? (
              <p className={styles.overDueTask}> Sorry, Due Date Passed 😢</p>
            ) : (
              <>
                {!fileName && (
                  <div
                    onClick={handleIconClick}
                    className={styles.taskUploadSection}
                  >
                    <PlusIcon onClick={handleIconClick} />
                    <p>Only Zip Allowed</p>
                  </div>
                )}
              </>
            )}
 
            
              {fileName && (
                <div className={styles.selectedFile}>
                <p>
                  Selected File: <strong>{fileName}</strong>
                </p>

                <RxCross2
                  onClick={handleRemoveFile}
                  style={{
                    fontSize: "1.8rem",
                    marginLeft: "0.2rem",
                    paddingBottom:"0.3rem",
                    color: "#A72925",
                    cursor: "pointer",
                  }}
                />
                </div>
              )}

          </div>
        </div>
 
       {new Date(taskDetails?.dueDate) < new Date() ? "":
 
        <div className="p-1 d-flex justify-content-end">
          <CustomButton
            text="Upload"
            onClick={handleUpload}
            className="w-25 m-3"
          />
        </div>}
      </div>
 
      <Overlay visible={loading}></Overlay>
 
      <Modal open={loading}>
        <div className={styles.container}>
          <img
            className={styles.modalGifContent}
            src="https://gifdb.com/images/high/pudgy-penguin-exhibiting-metrics-g6eco3ypiuyxqv9r.gif"
          />
          <div className={styles.progressBar}>
            <ProgressBar animated now={progress} />
            <p>Evaluating... {progress}%</p>
          </div>
        </div>
      </Modal>
    </div>
  );
};
 
export default UploadTask;