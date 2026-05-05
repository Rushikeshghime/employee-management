import React, { useEffect, useState } from "react";
import EmployeeService from "../services/EmployeeService";
import { useNavigate, useParams } from "react-router-dom";

function EditEmployee() {
  const [employee, setEmployee] = useState({
    name: "",
    email: "",
    department: ""
  });

  const { id } = useParams();
  const navigate = useNavigate();

  useEffect(() => {
    EmployeeService.getEmployeeById(id).then((res) => {
      setEmployee(res.data);
    });
  }, [id]);

  const handleChange = (e) => {
    setEmployee({ ...employee, [e.target.name]: e.target.value });
  };

  const updateEmployee = (e) => {
    e.preventDefault();
    EmployeeService.updateEmployee(id, employee).then(() => {
      navigate("/");
    });
  };

  return (
    <div className="container">
        <div className="form-card">
      <h2>Edit Employee</h2>
      <form onSubmit={updateEmployee}>
        <input name="name" value={employee.name} onChange={handleChange} />
        <input name="email" value={employee.email} onChange={handleChange} />
        <input name="department" value={employee.department} onChange={handleChange} />
        <button type="submit">Update</button>
      </form>
    </div>
    </div>
  );
}

export default EditEmployee;