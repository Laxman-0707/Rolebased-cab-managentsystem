import logo from './logo.svg';
import './App.css';
import {BrowserRouter,Routes,Route}from 'react-router-dom'
import Home from './Home';
import Register from './Register';
import Login from './Login';
import HrDashboard from './hr/HrDashboard';
import BookCab from './hr/BookCab';
import DriverDashboard from "./driver/DriverDashboard";
import MyBookings from "./hr/MyBookings";
import AddDriver from "./admin/AddDriver";
import AdminDashboard from './admin/AdminDashboard';
import ViewDrivers from './admin/ViewDrivers'


function App() {
  return (
    <>
    <BrowserRouter>
    <Routes>
      
      <Route path='/' element={<Home/>}/>
      <Route path='/reg' element={<Register/>}/>
      <Route path='/log' element={<Login/>}/>

      {/* Admin Routes */}
        <Route path="/admin-dashboard" element={<AdminDashboard />} />
        <Route path="/admin/add-driver" element={<AddDriver />} />
        <Route path="/admin/view-drivers" element={<ViewDrivers />} />


      {/*hr-routes*/}
      <Route path='/hr-dashboard' element={<HrDashboard/>}/>
      <Route path='/hr/book-cab' element={<BookCab/>}/>
      <Route path="/hr/my-bookings" element={<MyBookings />} />

      
      {/* Driver Routes */}
      <Route path="/driver-dashboard" element={<DriverDashboard />} />


    </Routes>
    </BrowserRouter>
    </>
  );
}

export default App;
