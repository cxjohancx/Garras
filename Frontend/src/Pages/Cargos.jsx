import axios from "axios";
import React, { useEffect, useState } from "react";

const Cargos = () => {
  const urlBase = "http://localhost:8080/garras/tipos";

  const [cargos, setCargos] = useState([]);

  useEffect(() => {
    const cargarTipos = async () => {
      try {
        const response = await axios.get(urlBase);
        console.log(response.data);
        setCargos(response.data);
      } catch (error) {
        alert("Error al cargar");
      }
    };
    cargarTipos();
  }, []);
  return (
    <>
      <h2>Lista de cargos</h2>

      <table>
        <thead>
          <tr>
            <th>Id Cargo</th>
            <th>Nombre Cargo</th>
          </tr>
        </thead>
        <tbody>
          {cargos.map((e) => (
            <tr key={e.idTipo}>
              <td>{e.idTipo}</td>
              <td>{e.cargo}</td>
            </tr>
          ))}
        </tbody>
      </table>
    </>
  );
};

export default Cargos;
