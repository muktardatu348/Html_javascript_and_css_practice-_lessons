let button = document.getElementById("btn");
let name = document.getElementById("name");
let email = document.getElementById("email");

button.addEventListener("click", ()=>{
    if(email.value === "" || name.value === ""){
        alert("please fill all required part")
        return;
    }
    alert("Your form submitted successfully.");
});