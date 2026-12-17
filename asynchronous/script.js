// const getTodos = (callback)=>{
//     const request = new XMLHttpRequest();

//     request.addEventListener("readystatechange", () => {
//         if (request.readyState === 4 && request.status === 200) {
//             const data = JSON.parse(request.responseText);
//             callback(undefined, data);
//         } else if (request.readyState === 4) {
//               callback("could not fetch data", undefined);
//         }
// });

// request.open("GET", "https://jsonplaceholder.typicode.com/todos/");
// request.send();
// }

// console.log(1);
// console.log(2);
// getTodos((err, data) =>{
//     console.log("callback fired!");
//     if(err){
//         console.log(err)
//     }else{
//         console.log(data)
//     }
// })
// console.log(3);






let pr = new Promise((resolve, reject) => {
    setTimeout(()=>{
        const student = {
            id:1,
            name:"Harley"
        }
        const status = true;
        if(status){
            resolve(student);
        }else{
            reject(new Error("this is Error!"));
        }
     

    }, 3000)
});
// pr.then((result) => console.log(result)).catch((error)=>console.log(error));

async function getStudent(){
    try{
        const data = await pr;
        console.log(data);
    }catch(error){
        console.log(error);
    }
}
getStudent();