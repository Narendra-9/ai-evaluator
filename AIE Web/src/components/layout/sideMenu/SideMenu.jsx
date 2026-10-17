import React from 'react'
import styles from "./SideMenu.module.css"
import ListTasksIcon from '../../../assets/icons/ListTasksIcon'
import { MdAssignmentAdd } from "react-icons/md";
import { GrScorecard } from "react-icons/gr";
import BootStrapTooltip from '../../common/bootstrapToolTip/ToolTip'
import { Link } from 'react-router-dom';
import { useUser } from '../../../context/UserContext';

const SideMenu = () => {
  const {user} = useUser();
  return (
    <div className={styles.sideMenu}>
      <ul className={styles.menus}>

        {user?.role === "MANAGER" && (
          <BootStrapTooltip
            item={
              <Link to="/create-task" className={styles.link}>
                <li className={styles.menu} >
                  <MdAssignmentAdd className={styles.icon} />
                </li>
              </Link>
            }
            text="Add Task"
          />
        )}


        <BootStrapTooltip
          item={
            <Link to={user?.role==="MANAGER" ? "/view-tasks" : "/my-tasks"} className={styles.link}>
              <li className={styles.menu}>
                <ListTasksIcon className={styles.icon} />
              </li>
            </Link>
          }
          text="Tasks"
        />


        {user?.role === "USER" && (
          <BootStrapTooltip
          item={
            <Link to="/my-results" className={styles.link}>
              <li className={styles.menu} >
                <GrScorecard className={styles.icon} />
              </li>
            </Link>
          }
          text="Evaluations"
        />
        )}


      </ul>
    </div>
  );
}

export default SideMenu