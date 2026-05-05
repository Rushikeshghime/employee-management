import React, { useState } from "react";
import EmployeeService from "../services/EmployeeService";
import { useNavigate } from "react-router-dom";

function AddEmployee() {
  const [employee, setEmployee] = useState({
    name: "",
    email: "",
    department: ""
  });

  const navigate = useNavigate();

  const handleChange = (e) => {
    setEmployee({ ...employee, [e.target.name]: e.target.value });
  };

  const saveEmployee = (e) => {
    e.preventDefault();
    EmployeeService.createEmployee(employee).then(() => {
      navigate("/");
    });
  };

  return (
    <div className="container">
      <h2>Add Employee</h2>
      <div className="form-card">
      <form onSubmit={saveEmployee}>
        <input name="name" placeholder="Name" onChange={handleChange} />
        <input name="email" placeholder="Email" onChange={handleChange} />
        <input name="department" placeholder="Department" onChange={handleChange} />
        <button type="submit">Save</button>
      </form>
    </div>
    </div>
  );
}

export default AddEmployee;