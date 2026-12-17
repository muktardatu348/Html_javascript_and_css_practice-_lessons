
    let viewloginpwd = false;
    function changePwdView(){
        let getPwdView = $(".viewpwdlogin");
        if(!viewloginpwd){
            getPwdView.attr("type", "text");
            viewloginpwd = true;
        }
        else{
            getPwdView.attr("type", "password");
            viewloginpwd = false;
        }
    }
