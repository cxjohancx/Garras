import React from 'react'
import { Link } from 'react-router-dom'
import "../styles/sidebar.css"

const Sidebar = () => {
  return (
    <nav>
        <ul>
          <li><Link to={"/home"}>Home</Link></li>
            
            <li><Link to={"/cargos"}>Cargos</Link></li>
            <li><Link to={"/personas"}>Personas</Link></li>
            <li><Link to={"/usuarios"}>Usuarios</Link></li>

        </ul>
      </nav>
  )
}

export default Sidebar
