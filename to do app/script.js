alert("hfgd");
let container = document.querySelector(".container");
let taskInput = document.querySelector(".input-task");
let addTask = document.querySelector(".add-task");
let textWrapper = document.querySelector(".text-wrapper");
let dataStatics = document.querySelector(".statics");
let clearTask = document.querySelector(".clear-task");


let count = 0;
addTask.addEventListener("click", function(){

    let inputValue = taskInput.value.trim();

    if (inputValue === "") return;

    count++;

    let para = document.createElement("p")
    para.className = "para-text";

    let completeTask = document.createElement("button")
    completeTask.className = "complete-task"

    let deleteTask = document.createElement("button")
    deleteTask.className = "delete-task"

    para.textContent = inputValue;
    completeTask.textContent = "Complete Task";
    deleteTask.textContent = "Delete Task";

    dataStatics.textContent = "Count: " + count;

    para.appendChild(completeTask);
    para.appendChild(deleteTask);
    textWrapper.appendChild(para);
    container.appendChild(textWrapper);
    container.appendChild(dataStatics);
    container.appendChild(clearTask);

    taskInput.value = ""
})