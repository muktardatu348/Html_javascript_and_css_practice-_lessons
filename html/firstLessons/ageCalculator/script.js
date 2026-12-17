function CalculateAge(){
    let input = document.getElementById('DOB').value;
    let result = document.getElementById('result');
    let birthDate, today;
    let d1, m1, y1; //birthdate
    let d2, m2, y2; //currentDate
    let d3, m3, y3; //dateDifference

    birthDate = new Date(input);
    today = new Date();

    d1 = birthDate.getDate();
    m1 = birthDate.getMonth() + 1;
    y1 = birthDate.getFullYear();

    d2 = today.getDate();
    m2 = today.getMonth();
    y2 = today.getFullYear();

    //year difference
    y3 = y2 - y1;

    //month difference
    if(m2 >= m1){
        m3 = m2 - m1;
    }else{
        y3--;
        m3 = 12 + m2 - m1;
    }

    //day calculation
    if(d2 > d1){
        d3 = d2 - d1;
    }else{
        m3--;
        d3 = getDaysInMonth(y1, m1) + d2 - d1;
    }

    if(m3 < 0){
        m3 = 11;
        y3--
    }
     
   result.innerHTML = `you are <span>${y3}</span> years, <span>${m3}</span> months and <span>${d3}</span> days old.`
}

function getDaysInMonth(year, month){
    return new Date(year, month, 0).getDate();
}
