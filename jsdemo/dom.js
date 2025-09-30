function myFunction(){
    var element = document.getElementsByTagName("p");
    element[0].style.backgroundColor = "Yellow";
    element[0].innerHTML = "<h1>This is the first paragraph.</h1>";
    element[0].setAttribute("title","My Title");
    element[1].style.backgroundColor = "blue";
}