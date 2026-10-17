import React from "react";
import styles from "./Header.module.css";
import { IoIosLogOut } from "react-icons/io";
import { useUser } from "../../../context/UserContext";
import BootStrapTooltip from "../../common/bootstrapToolTip/ToolTip";

const Header = () => {
  const {user,logout} = useUser()
  return (
    <div className={styles.header}>
      <div className={styles.left}>
        <p className={styles.product}>Ai Evaluator</p>
      </div>

      {user && <BootStrapTooltip item={<IoIosLogOut className={styles.logout} onClick={logout}/>} text={"logout"} postiion={"bottom"}/> }
      
      

    </div>
  );
};

export default Header;
