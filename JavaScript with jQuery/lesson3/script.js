$(".p1").click(function(){
    $(".p1").animate({
        width: "500px",
        height: "+=20px"
    }, 1000)

    $(".p1").show().animate({"font-size" : "30px"}, 3000);
    $(".p2").toggle().animate({opacity: "1"}, 3000).fadeOut();

    $("button").click(function(){
        $(".p1").animate().stop();  
        //  $("div").animate().toggle();
    });
})