function Member(id, name, team, score){
    this.id = id;
    this.name = name;
    this.team = team;
    this.score = score;
    this.introduce = function(){
        console.log(`i am ${this.name} form ${this.team}`)
    }
}
const m1 = new Member(1, "john", "DevA3", 90)
const m2 = new Member(2, "mark", "DevA2", 99)
const m3 = new Member(3, "tohn", "DevA1", 30)

const Members = [m1, m2, m3];
Members.forEach(member => {
    console.log(member)
});