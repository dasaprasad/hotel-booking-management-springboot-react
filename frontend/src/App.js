import React from 'react';
import './index.css';
import './App.css';
import { BrowserRouter, Routes, Route, Navigate } from 'react-router-dom';
import Navbar from './component/common/Navbar';
import FooterComponent from './component/common/Footer';
import HomePage from './component/home/HomePage';
import AllRoomsPage from './component/booking_rooms/AllRoomsPage';
import FindBookingPage from './component/booking_rooms/FindBookingPage';
import RoomDetailsPage from './component/booking_rooms/RoomDetailsPage';
import LoginPage from './component/auth/LoginPage';
import RegisterPage from './component/auth/RegisterPage';
import ProfilePage from './component/profile/ProfilePage';
import EditProfilePage from './component/profile/EditProfilePage';
import { ProtectedRoute, AdminRoute } from './service/guard';
import EditBookingPage from './component/admin/EditBookingPage';
import ManageBookingsPage from './component/admin/ManageBookingsPage';
import AddRoomPage from './component/admin/AddRoomPage';
import EditRoomPage from './component/admin/EditRoomPage';
import ManageRoomPage from './component/admin/ManageRoomPage';
import AdminPage from './component/admin/AdminPage';

function App() {
  return (
    <BrowserRouter>
      <div className="App">
        <Navbar />
        <div className="content">
          <Routes>
            {/* Public Routes */}
            <Route exact path="/home" element={<HomePage />} />
            <Route exact path="/login" element={<LoginPage />} />
            <Route exact path="/register" element={<RegisterPage />} />
            <Route exact path="/rooms" element={<AllRoomsPage />} />
            <Route exact path="/find-booking" element={<FindBookingPage />} />

            {/* Protected Routes */}
            <Route exact path="/room-details-book/:roomId"
              element={<ProtectedRoute> <RoomDetailsPage /></ProtectedRoute>}
            />
            <Route path="/profile" element={<ProtectedRoute><ProfilePage /></ProtectedRoute>} />
            <Route path="/edit-profile" element={<ProtectedRoute><EditProfilePage /></ProtectedRoute>} />
            {/* ADMIN ROUTES */}
            <Route path="/admin" element={<AdminRoute><AdminPage /></AdminRoute>} />
            <Route path="/admin/manage-rooms" element={<AdminRoute><ManageRoomPage /></AdminRoute>} />
            <Route path="/admin/edit-room/:roomId" element={<AdminRoute><EditRoomPage /></AdminRoute>} />
            <Route path="/admin/add-room" element={<AdminRoute><AddRoomPage /></AdminRoute>} />
            <Route path="/admin/manage-bookings" element={<AdminRoute><ManageBookingsPage /></AdminRoute>} />
            <Route path="/admin/edit-booking/:bookingCode" element={<AdminRoute><EditBookingPage /></AdminRoute>} />

            {/* Fallback Route */}
            <Route exact path="*" element={<Navigate to="/login" />} />
          </Routes>
        </div>
        <FooterComponent />
      </div>
    </BrowserRouter>
  );
}

export default App;
