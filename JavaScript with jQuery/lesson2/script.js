$(document).ready(function(){
    $("#p1").hover(function(){
        $(this).hide();
    })
    
    $("#p2").click(function(){
        $(this).hide();
    })
    
    $("#p3").dblclick(function(){
        $(this).hide();
    })

    $("#p4").on("mouseout", function(){
        $(this).hide();
    })

    var menutrigger = false;
    $(document).keypress(function(e){
        if(e.which == 13){
            if(menutrigger === false){
                $("nav").fadeIn(500);
                menutrigger = true;
            }else if(menutrigger === true){
                $('nav').fadeOut(500);
                menutrigger = false;
            }
        }
    })

     $("#p5").hover(function(){
        $(this).hide();
    })
})

