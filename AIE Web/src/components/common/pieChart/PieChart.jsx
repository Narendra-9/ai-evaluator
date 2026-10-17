import React from "react";
import {
  Chart as ChartJS,
  ArcElement,
  Tooltip,
  Legend,
} from "chart.js";
import { Pie } from "react-chartjs-2";

ChartJS.register(ArcElement, Tooltip, Legend);

const PieChart = ({ score, maxScore }) => {

  const data = {
    labels: ["User Score","Max Score"],
    datasets: [
      {
        data: [score,maxScore],
        backgroundColor: ["#ff5640"," #192b37"],
        borderWidth: 1,
      },
    ],
  };

  const options = {
    responsive: true,
    plugins: {
      legend: {
        position: "bottom",
      },
    },
  };

  return (
    <div style={{ width: "200px", height: "9rem" }}>
      <Pie data={data} options={options} />
    </div>
  );
};

export default PieChart;
