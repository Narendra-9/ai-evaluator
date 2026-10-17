import React from "react";
import styles from "./CriteriaCard.module.css";
import { IoClose } from "react-icons/io5";

const CriteriaCard = ({criteria,index,removeCriteria}) => {
  return (
    <div className={styles.criteriaCard}>
      <div className={styles.header}>
        <p>
          <strong>{criteria.criteriaName}</strong>
        </p>
        <button
          className={styles.removeBtn}
          onClick={() => removeCriteria(index)}
        >
          <IoClose/>
        </button>
      </div>
      <p>
        <strong>Description:</strong> {criteria.description}
      </p>
      <p>
        <strong>Max Score:</strong> {criteria.maxScore}
      </p>
    </div>
  );
};

export default CriteriaCard;
