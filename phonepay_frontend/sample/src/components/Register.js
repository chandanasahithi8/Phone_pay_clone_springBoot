import { useState } from "react";
import "./Register.css";
import { registerUser } from "../services/api";
import { useNavigate } from "react-router-dom";

function Register(){
   const navigate = useNavigate();

const[data,SetData]=useState({
    name:"",
    phoneNumber:"",
    upiId:"",
    pin:"",
    confirmPin:""
})

const handleChange=(e)=>{
    SetData({...data,[e.target.name]:e.target.value})
}

const handleSubmit=async(e)=>{
    e.preventDefault();
    

    if(data.pin !== data.confirmPin){
        alert("PINs do not match");
        return;
    }

    try{
        const payload={
            name:data.name,
            phoneNumber:data.phoneNumber,
            upiId:data.upiId,
            pin:data.pin
        }

        const res = await registerUser(payload);
        console.log(res.data);
        alert("User Registered Successfully");
         navigate("/login");
    }catch(err){
        console.log(err);
    }
}

return(
<div className="page">

<div className="card">

<h1 className="title">PhonePay</h1>
<p className="college">Malla Reddy Engineering college for women</p>

<h2>Register</h2>

<form onSubmit={handleSubmit}>

<label>Full Name</label>
<input
type="text"
name="name"
placeholder="Enter your full name"
onChange={handleChange}
/>

<label>Phone Number</label>
<input
type="text"
name="phoneNumber"
placeholder="Enter your phone number"
onChange={handleChange}
/>

<label>UPI ID</label>
<input
type="text"
name="upiId"
placeholder="Enter UPI ID"
onChange={handleChange}
/>

<label>PIN</label>
<input
type="password"
name="pin"
placeholder="Create PIN"
onChange={handleChange}
/>

<label>Confirm PIN</label>
<input
type="password"
name="confirmPin"
placeholder="Confirm PIN"
onChange={handleChange}
/>

<button className="register-btn">Register</button>

</form>
<p
style={{cursor:"pointer",color:"blue",marginTop:"10px"}}
onClick={()=>navigate("/login")}
>
Already have an account? Login here
</p>

</div>
</div>
);
}

export default Register;