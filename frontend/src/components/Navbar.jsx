
import React from 'react';
import { Link } from 'react-router-dom';
import './Navbar.css';

function Navbar() {
    return (
        <nav className="navbar">

            <div className="logo">
                NEXUX
            </div>

            <div className="nav-links">
                <Link to="/">Home</Link>
                <a href="#explore">Explore</a>
                <a href="#categories">Categories</a>
                <a href="#about">About Us</a>
            </div>

            <div className="nav-buttons">
                <Link to="/login">
                    <button className="login-btn">Login</button>
                </Link>

                <button className="signup-btn">Sign Up</button>
            </div>

        </nav>
    );
}

export default Navbar;
