// // promise object well explained HTMLAreaElement
// let myPromise = new Promise((resolve, reject)=>{
//     let success = true;
//     if(success){
//         resolve("Operation fulfilled successfully!")
//     }else{
//         reject("operation rejected")
//     }
// });
// myPromise.then(function(result){
//     console.log(result)
// }).catch(error=>console.log(error))

// // callback function explained below

// function greet(name, callback){
//     console.log(`Hello ${name}!`);
//     callback()
// }
// function welcome(){
//     console.log("Hey guys!")
// }
// greet("John", welcome)


// function printInfo(name, callback){
//     setTimeout(function(){
//         console.log(`Hello ${name}!, 3rd`);

//         callback("John, 5th")

//         setTimeout(function(){
//             callback("John, 5th")
//         }, 3000);
        
//     }, 2000);
//     callback(" Sara  ,2nd");
// }
// function display(msg){
//     // console.log("1st: Hey guys!")
//     console.log(`Hello ${msg}`)

// }
// printInfo("John", display)





// function fetchUserData(userId, callback){

//     const users = {
//         1: {id: 1, name: "John"},
//         2: {id: 2, name: "James"},
//         3: {id: 3, name: "Marx"}
//     };

//     const user = users[userId];
//     if(user){
//         callback(null, user)
//     }else{
//         callback("user not found!", null)
//     }
// }

// function handleUserData(error, user){
//     if(error){
//         console.log(`Error: ${error}`)
//     }else{
//         console.log(`User:`, user)
//     }
// }
// fetchUserData(4, handleUserData);
 




 function fetchUserData(userId){
    return new Promise((resolve, reject)=>{

        const users = {
        1: {id: 1, name: "John"},
        2: {id: 2, name: "James"},
        3: {id: 3, name: "Marx"}
        };

        const currentUser = users[userId];

        if(currentUser){
            resolve(currentUser)
        }else{
            reject("Error found")
        }

    })
 }

 function userHandler(userId){

    fetchUserData(userId)
    .then(currentUser=> {
        console.log("user", currentUser)
    })
    .catch(error=>{
        console.log("Error", error)
 });

 }
 userHandler(3);