const BASE_URL = "http://localhost:8080/api";

async function handleResponse(res, fallbackMsg) {
  if (!res.ok) {
    const detail = await res.text().catch(() => "");
    throw new Error(detail || `${fallbackMsg} (${res.status})`);
  }
  return res.json();
}

export async function listarIncidencias(soloActivas = false) {
  const endpoint = soloActivas ? "/incidencias/activas" : "/incidencias";
  const res = await fetch(`${BASE_URL}${endpoint}`);
  return handleResponse(res, "Error al listar incidencias");
}

export async function crearIncidencia(payload) {
  const res = await fetch(`${BASE_URL}/incidencias`, {
    method: "POST",
    headers: { "Content-Type": "application/json; charset=utf-8" },
    body: JSON.stringify(payload),
  });
  return handleResponse(res, "Error al crear incidencia");
}

export async function enviarMensajeWhatsapp(telefonoRemitente, mensaje) {
  const res = await fetch(`${BASE_URL}/whatsapp/mensaje`, {
    method: "POST",
    headers: { "Content-Type": "application/json; charset=utf-8" },
    body: JSON.stringify({ telefonoRemitente, mensaje }),
  });
  return handleResponse(res, "Error en el webhook de WhatsApp");
}

export async function tomarIncidencia(id, idTecnicoAtendio = 1) {
  const res = await fetch(`${BASE_URL}/incidencias/${id}/tomar`, {
    method: "PATCH",
    headers: { "Content-Type": "application/json; charset=utf-8" },
    body: JSON.stringify({ idTecnicoAtendio }),
  });
  return handleResponse(res, "Error al tomar incidencia");
}

export async function cerrarIncidencia(id, payload) {
  const res = await fetch(`${BASE_URL}/incidencias/${id}/cerrar`, {
    method: "PATCH",
    headers: { "Content-Type": "application/json; charset=utf-8" },
    body: JSON.stringify(payload),
  });
  return handleResponse(res, "Error al cerrar incidencia");
}
