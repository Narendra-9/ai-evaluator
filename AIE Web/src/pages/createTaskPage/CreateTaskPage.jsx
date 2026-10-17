import React, { useState } from "react";
import styles from "./CreateTaskPage.module.css";
import { labels } from "../../constants/labelConfig";
import CriteriaCard from "../../components/criteriaCard/CriteriaCard";
import axios from "axios";
import Swal from "sweetalert2";

const CreateTaskPage = () => {

  const [taskDefinitionItem, setTaskDefinitionItem] = useState({
    title: "",
    description: "",
    referenceSummary: "",
    dueDate: "",
  });

  const [criteriaInput, setCriteriaInput] = useState({
    criteriaName: "",
    description: "",
    maxScore: "",
  });

  const [rubricItemDtos, setRubricItemDtos] = useState([]);

  const [errors, setErrors] = useState({});
  const [criteriaErrors, setCriteriaErrors] = useState({});

  const handleTaskDefinitionInputChange = (event) => {
    const { name, value } = event.target;

    setTaskDefinitionItem((prev) => ({
      ...prev,
      [name]: value,
    }));

    // Clear the specific error
    setErrors((prev) => ({
      ...prev,
      [name]: "",
    }));
  };

  const handleCriteriaInputChange = (event) => {
    const { name, value } = event.target;
    setCriteriaInput((prev) => ({
      ...prev,
      [name]: value,
    }));

    setErrors((prev) => ({
      ...prev,
      [name]: "",
    }));
  };

  const validateTaskForm = () => {
    const newErrors = {};
    const { title, description, referenceSummary, dueDate } =
      taskDefinitionItem;

    if (!title.trim()) newErrors.title = "Title is required";
    else if (title.trim().length < 5)
      newErrors.title = "Title must be at least 5 characters";

    if (!description.trim()) newErrors.description = "Description is required";
    else if (description.trim().length < 10)
      newErrors.description = "Description must be at least 10 characters";

    if (referenceSummary?.trim() && referenceSummary.trim().length < 10)
      newErrors.referenceSummary =
        "Reference Summary must be at least 10 characters";

    if (!dueDate || !dueDate.trim?.())
      newErrors.dueDate = "Due Date is required";
    else if (new Date(dueDate) < new Date(new Date().toDateString()))
      newErrors.dueDate = "Past Date are not Valid";
    else if (new Date(taskDefinitionItem.dueDate) < new Date()) {
      newErrors.dueDate = "Past date and time are not allowed";
    }
    return newErrors;
  };

  const validateCriteria = () => {
    const newErrors = {};
    const { criteriaName, description, maxScore } = criteriaInput;

    if (!criteriaName.trim())
      newErrors.criteriaName = "Criteria name is required";
    else if (criteriaName.trim().length < 3)
      newErrors.criteriaName = "Must be at least 3 characters";

    if (!description.trim()) newErrors.description = "Description is required";
    else if (description.trim().length < 10)
      newErrors.description = "Must be at least 10 characters";

    const scoreValue = parseInt(maxScore);
    if (!scoreValue || isNaN(scoreValue))
      newErrors.maxScore = "Max score must be a number";
    else if (scoreValue < 1 || scoreValue > 10)
      newErrors.maxScore = "Score must be between 1 and 10";

    return newErrors;
  };

  const addCriteria = () => {
    const validationErrors = validateCriteria();
    if (Object.keys(validationErrors).length > 0) {
      setCriteriaErrors(validationErrors);
      return;
    }

    const cleanedCriteria = {
      criteriaName: criteriaInput.criteriaName.trim(),
      description: criteriaInput.description.trim(),
      maxScore: parseInt(criteriaInput.maxScore),
    };

    setRubricItemDtos([...rubricItemDtos, cleanedCriteria]);
    setCriteriaInput({
      criteriaName: "",
      description: "",
      maxScore: "",
    });
    setCriteriaErrors({});
  };

  const removeCriteria = (indexToRemove) => {
    setRubricItemDtos((prev) =>
      prev.filter((_, index) => index !== indexToRemove)
    );
  };

  const handleCreateTask = async () => {
    const validationErrors = validateTaskForm();
    if (Object.keys(validationErrors).length > 0) {
      setErrors(validationErrors);
      return;
    }

    const taskDefinitionDto = {
      title: taskDefinitionItem.title.trim(),
      description: taskDefinitionItem.description.trim(),
      referenceSummary: taskDefinitionItem.referenceSummary?.trim(),
      dueDate: taskDefinitionItem.dueDate.trim(),
    };

    const taskWithRubricsDto = {
      taskDefinitionDto,
      rubricItemDtos,
    };

    try {
      await axios.post(
        `${import.meta.env.VITE_API_BASE_URL}/tasks`,
        taskWithRubricsDto,
        {
          headers: {
            "Content-Type": "application/json",
          },
        }
      );

      Swal.fire({
        title: "Task Created",
        icon: "success",
      });

      // Reset all state after submission
      setTaskDefinitionItem({
        title: "",
        description: "",
        referenceSummary: "",  
      });

      setRubricItemDtos([]); // Or keep sample criteria if you want to reset to that
      setCriteriaInput({
        criteriaName: "",
        description: "",
        maxScore: "",
      });

      setErrors({});
      setCriteriaErrors({});
    } catch (e) {
      console.log(e.response);
    }
  };

  return (
    <div className={styles.container}>
      <div className="row ">
        <div className="col">
          <h4>{labels.CreateTaskPageLabels.createNewAsssesmentTask}</h4>
        </div>
      </div>

      <div className="row mb-3">
        <div className="col-lg-12 d-flex flex-column ">
          <label className={styles.label}>
            {labels.CreateTaskPageLabels.title}
          </label>
          <input
            name="title"
            type="text"
            className={styles.titleInput}
            value={taskDefinitionItem.title}
            onChange={handleTaskDefinitionInputChange}
          ></input>
          {errors.title && <p className="text-danger">{errors.title}</p>}
        </div>
      </div>

      <div className="row mb-3">
        <div className="col-lg-12 d-flex flex-column ">
          <label className={styles.label}>
            {labels.CreateTaskPageLabels.description}
          </label>
          <textarea
            name="description"
            id="description"
            rows={5}
            className={styles.textArea}
            value={taskDefinitionItem.description}
            onChange={handleTaskDefinitionInputChange}
          ></textarea>
          {errors.description && (
            <p className="text-danger">{errors.description}</p>
          )}
        </div>
      </div>

      <div className="row mb-3">
        <div className="col-lg-12 d-flex flex-column ">
          <label className={styles.label}>
            {labels.CreateTaskPageLabels.referenceSummary}
          </label>
          <textarea
            name="referenceSummary"
            id="description"
            rows={5}
            className={styles.textArea}
            value={taskDefinitionItem.referenceSummary}
            onChange={handleTaskDefinitionInputChange}
          ></textarea>
          {errors.referenceSummary && (
            <p className="text-danger">{errors.referenceSummary}</p>
          )}
        </div>
      </div>

      <div className="row mb-3">
        <div className="col-lg-12 d-flex flex-column ">
          <label className={styles.label}>
            {labels.CreateTaskPageLabels.DueDate}
          </label>
          <input
            type="datetime-local"
            name="dueDate"
            min={new Date().toISOString().slice(0, 16)}
            value={taskDefinitionItem.dueDate || ""}
            className={styles.ceriteriaName}
            onChange={handleTaskDefinitionInputChange}
          />
          {errors.dueDate && <p className="text-danger">{errors.dueDate}</p>}
        </div>
      </div>

      <div className={styles.rubricsSection}>
        <label>{labels.CreateTaskPageLabels.rubricsCriteria}</label>

        <div className={styles.rubrics}>
          <div className={styles.left}>
            <div className={styles.criteriaInputs}>
              <div className={styles.criteriaInput}>
                <label>{labels.CreateTaskPageLabels.criteriaName}</label>
                <input
                  className={styles.ceriteriaName}
                  name="criteriaName"
                  type="text"
                  value={criteriaInput.criteriaName}
                  onChange={handleCriteriaInputChange}
                ></input>
                {criteriaErrors.criteriaName && (
                  <p className="text-danger">{criteriaErrors.criteriaName}</p>
                )}
              </div>

              <div className={styles.criteriaInput}>
                <label>{labels.CreateTaskPageLabels.maxScore}</label>
                <input
                  className={styles.ceriteriaScore}
                  name="maxScore"
                  type="number"
                  min={5}
                  max={10}
                  value={criteriaInput.maxScore}
                  onChange={handleCriteriaInputChange}
                ></input>
                {criteriaErrors.maxScore && (
                  <p className="text-danger">{criteriaErrors.maxScore}</p>
                )}
              </div>
            </div>

            <div className={styles.criteriaDescription}>
              <label>{labels.CreateTaskPageLabels.description}</label>
              <textarea
                id="description"
                rows={5}
                name="description"
                className={styles.rubricDescription}
                value={criteriaInput.description}
                onChange={handleCriteriaInputChange}
              ></textarea>
              {criteriaErrors.description && (
                <p className="text-danger">{criteriaErrors.description}</p>
              )}
            </div>

            <button className={styles.addBtn} onClick={addCriteria}>
              {labels.CreateTaskPageLabels.add}
            </button>
          </div>

          <div className={styles.separator}></div>

          <div className={styles.right}>
            <p>Added Criteria : </p>
            {rubricItemDtos.length > 0 ? (
              rubricItemDtos.map((criteria, index) => (
                <CriteriaCard
                  key={index}
                  criteria={criteria}
                  index={index}
                  removeCriteria={removeCriteria}
                />
              ))
            ) : (
              <p className="mt-2 ">No criteria added yet.</p>
            )}
          </div>
        </div>
      </div>

      <div className="row">
        <div className="col-lg-12">
          <button
            className={`${styles.createBtn} mt-3 mb-5`}
            onClick={handleCreateTask}
          >
            {labels.CreateTaskPageLabels.create}
          </button>
        </div>
      </div>
    </div>
  );
};

export default CreateTaskPage;
