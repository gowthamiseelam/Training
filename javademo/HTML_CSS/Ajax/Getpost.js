//console.log("Within Get post.js");

function fetchPosts(callback){
    var xmlHttpReq=new XMLHttpRequest(); //responsible for making Ajax requests
    xmlHttpReq.open("GET","https://jsonplaceholder.typicode.com/posts");
    xmlHttpReq.onreadystatechange=function(){
        if(xmlHttpReq.readyState == 4 && xmlHttpReq.status == 200){
           callback(xmlHttpReq.responseText,null);
        }else if(xmlHttpReq.readyState ==4 && xmlHttpReq.status==404){
            callback(null,"Something went wrong");
        }
    }
    xmlHttpReq.send();//Actual async call is made by send func value 
//promise are sent synchronously to html page and html observes and 2 possible resolve and reject


    
}