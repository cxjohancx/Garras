import React, { useState } from 'react'
import axios from 'axios'
import { useNavigate } from 'react-router-dom'

const Login = () => {
  const urlBase = "http://localhost:8080/garras/usuarios"
  const navigate = useNavigate()

  const [usuario, setUsuario] = useState({
    correo: "",
    contraseña: ""
  })

  const onInputChange = (e) => {
    setUsuario({
      ...usuario,
      [e.target.name]: e.target.value
    })
  }

  const loginUsuario = async () => {
    try {
      // Enviar usuario y contraseña en el body (post)
      const response = await axios.post(`${urlBase}/login`, usuario)

      console.log("Respuesta: ", response)
      
      if(response.data === true) {
        navigate('/home') // o la ruta que quieras
      } else {
        alert("Usuario o contraseña incorrectos")
      }
    } catch (error) {
      setError("Error en la conexión con el servidor")
      console.error(error)
    }
  }

  return (
    <div>
      <h1>Login</h1>
      <input 
        type="text" 
        name="correo" 
        placeholder="Correo"
        value={usuario.correo}
        onChange={onInputChange}
      />
      <input 
        type="password" 
        name="contraseña" 
        placeholder="Contraseña"
        value={usuario.contraseña}
        onChange={onInputChange}
      />
      <button onClick={loginUsuario}>Enviar</button>
    </div>
  )
}

export default Login
