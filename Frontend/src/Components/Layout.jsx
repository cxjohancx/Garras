import React from 'react'
import Header from './Header'
import Footer from './Footer'
import Sidebar from './Sidebar'
import "../styles/layout.css"

const Layout = ({children}) => {
  return (
    <>
      <Header />
      <div className='main' style={{ display: 'flex', minHeight: '80vh' }}>
        <Sidebar />
        <main>
          {children}
        </main>
      </div>
      <Footer />
    </>
  )
}

export default Layout
