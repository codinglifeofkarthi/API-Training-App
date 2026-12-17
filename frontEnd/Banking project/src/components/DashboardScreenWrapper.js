// src/components/DashboardScreenWrapper.js

import React from "react";
import { useParams } from "react-router-dom";
import DashboardScreen from "./DashboardScreen";

const DashboardScreenWrapper = () => {
  const { accountId } = useParams();
  return <DashboardScreen accountId={accountId} />;
};

export default DashboardScreenWrapper;
