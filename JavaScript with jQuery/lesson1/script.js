
// var em = $(".logList:even");
// el.text("hello")
// el.css("background", "pink")
// el.css("color", "white")
$(".container").css(background, "white");
var el = $(".logUl");
el.css({
    background:"gray",
    color: "white",
    display: "grid",
    "grid-template-columns": "1fr",
    height: "100vh"
});

// el.css("background", "green")
// el[2].textContent = "Numan Mohammednur Datu";
// el[2].remove();
// el.eq(2).html("Hello");
// el.after("<h1>Numan</h1>")
// el.append("<h1>Numan</h1>")
// el.before("<h1>Numan</h1>")
// el.prepend("<h1>Newa</h1>")

$(".navbar-toggler-icon").click(1000, function(){
    $(".logDiv2").fadeIn();
});