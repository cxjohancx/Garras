import React from "react";
import { Route, Routes } from "react-router-dom";
import Login from "../Pages/Login";
import Home from "../Pages/Home"
import Cargos from "../Pages/Cargos";
import Personas from "../Pages/Personas";
import Usuarios from "../Pages/Usuarios";
import Layout from "../Components/Layout";

const AppRoutes = () => {
  return (
    <Routes>
      <Route path="/" element={<Layout><Login /></Layout> } />
      <Route path="/home" element={<Layout><Home /></Layout>} />
      <Route path="/cargos" element={<Layout> <Cargos /></Layout>} />
      <Route path="/personas" element={<Layout> <Personas /></Layout>} />
      <Route path="/usuarios" element={<Layout><Usuarios /></Layout> } />
    </Routes>
  );
};

export default AppRoutes;
