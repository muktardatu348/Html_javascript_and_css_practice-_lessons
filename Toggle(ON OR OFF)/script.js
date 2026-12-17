let container = document.querySelector(".container");
let heading = document.querySelector("h1");
let btnSection = document.querySelector("button");

btnSection.addEventListener("click", function(){
    if(heading.innerHTML === "OFF"){
        heading.textContent = "ON";
        heading.style.color = "green";
        btnSection.style.background = "green";
        btnSection.style.color = "white";
        container.style.borderColor = "green";
        container.style.boxShadow = "0 0 5px green, 0 0 25px green,  0 0 50px green,  0 0 100px green";
    }else{
        heading.innerHTML = "OFF";
         heading.style.color = "black";
         btnSection.style.background = "black";
         container.style.borderColor = "black";
         container.style.boxShadow = "0 0 5px gray, 0 0 25px gray, 0 0 50px gray, 0 0 100px gray";
         btnSection.style.boxShadow = "0 0 5px gray, 0 0 25px gray, 0 0 50px gray, 0 0 100px gray";
    }
})
