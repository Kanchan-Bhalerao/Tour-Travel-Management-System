const packages=["Goa","Manali","Kerala"];
const div=document.getElementById("packages");
packages.forEach(p=>{let e=document.createElement("p");e.textContent=p;div.appendChild(e);});
document.getElementById("bookingForm").addEventListener("submit",e=>{
e.preventDefault();
document.getElementById("msg").textContent="Booking stored (DB concept).";
});
