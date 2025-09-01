import React from 'react';
import { NavLink, useNavigate } from 'react-router-dom';
import ApiService from '../../service/ApiService';
import RoomSearch from './RoomSearch';

function Navbar() {
    const isAuthenticated = ApiService.isAuthenticated();
    const isAdmin = ApiService.isAdmin();
    const isUser = ApiService.isUser();
    const navigate = useNavigate();

    const handleLogout = () => {
        const isLogout = window.confirm('Are you sure you want to logout this user?');
        if (isLogout) {
            ApiService.logout();
            navigate('/home');
        }
    };

    const getLinkClass = ({ isActive }) => (isActive ? 'active' : '');
console.log("Auth:", isAuthenticated, "User:", isUser, "Admin:", isAdmin);

    return (
        <nav className="navbar">
            <div className="navbar-brand">
                <NavLink to="/home" className={getLinkClass}>Prasad Hotel</NavLink>
            </div>
            <ul className="navbar-ul">
                <li><NavLink to="/home" className={getLinkClass}>Home</NavLink></li>
                <li><NavLink to="/rooms" className={getLinkClass}>Rooms</NavLink></li>
                <li><NavLink to="/find-booking" className={getLinkClass}>Find my Booking</NavLink></li>

                {isUser && (
                    <li>
                        <NavLink to="/profile" className={getLinkClass}>Profile</NavLink>
                    </li>
                )}
                {isAdmin && (
                    <li>
                        <NavLink to="/admin" className={getLinkClass}>Admin</NavLink>
                    </li>
                )}

                {!isAuthenticated && (
                    <>
                        <li><NavLink to="/login" className={getLinkClass}>Login</NavLink></li>
                        <li><NavLink to="/register" className={getLinkClass}>Register</NavLink></li>
                    </>
                )}

                {isAuthenticated && (
                    <li>
                        <button onClick={handleLogout} className="logout-btn">Logout</button>
                    </li>
                )}
            </ul>
        </nav>
    );
}

export default Navbar;
