const API=(location.port==='8080')?'':'http://localhost:8080';
const S=sessionStorage;let auth=S.getItem('auth'),me=JSON.parse(S.getItem('me')||'null');
const $=id=>document.getElementById(id),qs=k=>new URLSearchParams(location.search).get(k);
const esc=s=>String(s??'').replace(/[&<>"]/g,c=>({'&':'&amp;','<':'&lt;','>':'&gt;','"':'&quot;'}[c]));
async function api(u,o={}){o.headers=Object.assign({},o.headers,auth?{Authorization:'Basic '+auth}:{});
 if(o.json){o.headers['Content-Type']='application/json';o.body=JSON.stringify(o.json)}
 const r=await fetch(API+u,o);const t=await r.text();let d;try{d=JSON.parse(t)}catch{d=t}
 if(!r.ok){const m=r.status==401?'Invalid credentials / please login':(typeof d==='string'&&d?d:'Error '+r.status);alert(m);throw new Error(m)}return d}
function logout(){S.clear();location='index.html'}
function guard(role){if(!me||(role&&me.role!==role)){location='login.html';return false}return true}
const badge=s=>`<span class="badge bg-${{APPLIED:'secondary',SHORTLISTED:'info',REJECTED:'danger',HIRED:'success'}[s]||'secondary'}">${s}</span>`;
const jobCard=j=>`<div class="col-md-6 col-lg-4 mb-4"><div class="card job-card h-100 p-3"><h5>${esc(j.title)}</h5>
<div class="text-muted mb-2">${esc(j.company)} · 📍${esc(j.location)}</div><p class="small flex-grow-1">${esc((j.description||'').slice(0,110))}...</p>
<a href="job.html?id=${j.id}" class="btn btn-outline-primary btn-sm">View & Apply</a></div></div>`;
document.addEventListener('DOMContentLoaded',()=>{
 const l=(h,t)=>`<li class="nav-item"><a class="nav-link" href="${h}">${t}</a></li>`;
 let m=l('index.html','Home')+l('jobs.html','Browse Jobs');
 if(!me)m+=l('login.html','Login')+l('register.html','Register');
 else if(me.role=='SEEKER')m+=l('seeker-dashboard.html','My Applications');
 else m+=l('recruiter-dashboard.html','Dashboard')+l('post-job.html','Post Job');
 if(me)m+=`<li class="nav-item"><span class="nav-link text-warning">${esc(me.name)} (${me.role})</span></li><li class="nav-item"><a class="nav-link" href="#" onclick="logout()">Logout</a></li>`;
 $('nav').innerHTML=`<nav class="navbar navbar-expand-lg navbar-dark bg-primary"><div class="container"><a class="navbar-brand fw-bold" href="index.html">💼 JobPortal</a>
 <button class="navbar-toggler" data-bs-toggle="collapse" data-bs-target="#m"><span class="navbar-toggler-icon"></span></button>
 <div class="collapse navbar-collapse" id="m"><ul class="navbar-nav ms-auto">${m}</ul></div></div></nav>`;
 if($('foot'))$('foot').innerHTML='<footer class="py-4 mt-5 text-center">© 2026 JobPortal – Java Full Stack Project</footer>';});
