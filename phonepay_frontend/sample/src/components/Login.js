import React, { useState } from "react";
import "./Register.css";
import { loginUser } from "../services/api";
import { useNavigate } from "react-router-dom";

function Login(){
 const navigate = useNavigate();
const[data,SetData] = useState({
    upiId:"",
    pin:""
});

const handleChange=(e)=>{
   SetData({...data,[e.target.name]:e.target.value})
}

const handleSubmit=async(e)=>{
   e.preventDefault();

   try{
      const res = await loginUser(data);
      console.log(res.data);
      alert("Login Successful");
       navigate("/dashboard");
   }catch(err){
      alert("Invalid UPI ID or PIN");
   }
}

return(
<div className="page">

<div className="card">

<h1 className="title">PhonePay</h1>
<p className="college">Malla Reddy Engineering college for women</p>

<h2>Login</h2>

<form onSubmit={handleSubmit}>

<label>UPI ID</label>
<input
type="text"
name="upiId"
placeholder="Enter your UPI ID"
onChange={handleChange}
/>

<label>PIN</label>
<input
type="password"
name="pin"
placeholder="Enter your PIN"
onChange={handleChange}
/>

<button className="login-btn">Login</button>

</form>
<p
style={{cursor:"pointer",color:"blue",marginTop:"10px"}}
onClick={()=>navigate("/register")}
>
New user? Register here
</p>

</div>
</div>
);
}

export default Login;