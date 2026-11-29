async function loadEvents(){
 const container=document.getElementById("eventsContainer"); if(!container)return;
 try{const events=await apiFetch("/events"); container.innerHTML=events.length?events.map(e=>`<article class="event-card"><div class="event-badge">${escapeHtml(e.status||"UPCOMING")}</div><h2>${escapeHtml(e.eventName)}</h2><p>${escapeHtml(e.description||"No description")}</p><div class="event-meta"><span>📅 ${formatDate(e.eventDate)}</span><span>💰 ₹${Number(e.price||0).toFixed(2)}</span></div><button onclick="viewEvent(${e.eventId})">View Details</button></article>`).join(""):"<div class='empty'>No events available.</div>";}catch(err){container.innerHTML=`<div class="empty">Unable to load events: ${escapeHtml(err.message)}</div>`;}}
function viewEvent(id){window.location.href=`event-details.html?id=${id}`;}
loadEvents();
