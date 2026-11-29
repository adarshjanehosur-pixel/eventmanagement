const API_BASE = "http://localhost:8081/api";
function getToken(){return localStorage.getItem("token");}
function getUser(){try{return JSON.parse(localStorage.getItem("user"));}catch{return null;}}
function isLoggedIn(){return !!getToken() && !!getUser();}
function logout(){localStorage.removeItem("token");localStorage.removeItem("user");window.location.href="login.html";}
async function apiFetch(path, options={}){
 const headers={...(options.body instanceof FormData?{}:{"Content-Type":"application/json"}),...(options.headers||{})};
 const token=getToken(); if(token) headers.Authorization=`Bearer ${token}`;
 let res;
 try { res=await fetch(`${API_BASE}${path}`,{...options,headers}); } catch (err) { throw new Error(`Cannot connect to backend at ${API_BASE}. Start the Spring Boot server and make sure port 8081 is running.`); }
 if(res.status===401){logout();throw new Error("Please login again");}
 const text=await res.text(); let data=null; try{data=text?JSON.parse(text):null;}catch{data=text;}
 if(!res.ok) throw new Error(data?.message || data || `Request failed (${res.status})`);
 return data;
}
function requireLogin(){if(!isLoggedIn()){window.location.href="login.html";return false;}return true;}
function requireAdmin(){const u=getUser();if(!u||String(u.role).toUpperCase()!=="ADMIN"){window.location.href="index.html";return false;}return true;}
function formatDate(v){if(!v)return "-";return new Date(`${v}T00:00:00`).toLocaleDateString("en-IN",{day:"2-digit",month:"short",year:"numeric"});}
function showMessage(message,type="success"){let box=document.getElementById("message");if(!box){box=document.createElement("div");box.id="message";document.body.prepend(box);}box.textContent=message;box.className=`message ${type}`;setTimeout(()=>{if(box)box.textContent="";},3500);}
function escapeHtml(v){return String(v??"").replace(/[&<>'"]/g,c=>({"&":"&amp;","<":"&lt;",">":"&gt;","'":"&#39;","\"":"&quot;"}[c]));}
