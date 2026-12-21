import { useEffect, useMemo, useState } from "react";
import {
  cerrarIncidencia,
  crearIncidencia,
  enviarMensajeWhatsapp,
  listarIncidencias,
  tomarIncidencia,
} from "./services/api";
import "./App.css";

const ESTADOS = ["TODAS", "ACTIVAS", "REPORTADO", "EN_ATENCION", "RESUELTO"];

export default function App() {
  const [incidencias, setIncidencias] = useState([]);
  const [filtro, setFiltro] = useState("TODAS");
  const [busqueda, setBusqueda] = useState("");
  const [cargando, setCargando] = useState(false);
  const [error, setError] = useState("");
  const [aviso, setAviso] = useState("");

  const [wspTelefono, setWspTelefono] = useState("51999999999");
  const [wspMensaje, setWspMensaje] = useState("A22 proyector no da imagen");
  const [wspRespuesta, setWspRespuesta] = useState("");

  const [mostrarManual, setMostrarManual] = useState(false);
  const [codigoTicket, setCodigoTicket] = useState("");
  const [origen, setOrigen] = useState("LLAMADA");
  const [codigoSalon, setCodigoSalon] = useState("A22");
  const [idCategoriaCrear, setIdCategoriaCrear] = useState("");
  const [descripcionInicial, setDescripcionInicial] = useState("");

  const [idTecnico, setIdTecnico] = useState("1");
  const [ticketCerrar, setTicketCerrar] = useState(null);
  const [solucionDetalle, setSolucionDetalle] = useState("");
  const [idCategoriaCerrar, setIdCategoriaCerrar] = useState("");

  async function cargarDatos(filtroActual = filtro) {
    setCargando(true);
    setError("");
    try {
      const data = await listarIncidencias(filtroActual === "ACTIVAS");
      setIncidencias(Array.isArray(data) ? data : []);
    } catch (err) {
      setError(err.message || "No se pudieron cargar las incidencias");
    } finally {
      setCargando(false);
    }
  }

  useEffect(() => {
    cargarDatos(filtro);
    // eslint-disable-next-line react-hooks/exhaustive-deps
  }, [filtro]);

  const incidenciasFiltradas = useMemo(() => {
    return incidencias.filter((item) => {
      const coincideEstado =
        filtro === "TODAS" || filtro === "ACTIVAS" || item.estado === filtro;
      const q = busqueda.trim().toLowerCase();
      if (!q) return coincideEstado;
      const texto = [
        item.codigoTicket,
        item.salon?.codigo,
        item.categoria?.nombre,
        item.descripcionInicial,
        item.tecnicoDefecto,
        item.tecnicoAtendio?.nombre,
      ]
        .filter(Boolean)
        .join(" ")
        .toLowerCase();
      return coincideEstado && texto.includes(q);
    });
  }, [incidencias, filtro, busqueda]);

  async function handleEnviarWhatsapp(e) {
    e.preventDefault();
    setError("");
    setAviso("");
    setWspRespuesta("");
    try {
      const data = await enviarMensajeWhatsapp(wspTelefono.trim(), wspMensaje.trim());
      setWspRespuesta(data.respuestaWhatsapp || JSON.stringify(data));
      setAviso("Ticket registrado vía WhatsApp.");
      await cargarDatos(filtro);
    } catch (err) {
      setError(err.message || "Error al enviar mensaje de WhatsApp");
    }
  }

  async function handleCrearManual(e) {
    e.preventDefault();
    setError("");
    setAviso("");
    try {
      const payload = {
        codigoTicket: codigoTicket.trim() || undefined,
        origen,
        codigoSalon: codigoSalon.trim(),
        idCategoria: idCategoriaCrear ? Number(idCategoriaCrear) : null,
        descripcionInicial: descripcionInicial.trim(),
      };
      const creada = await crearIncidencia(payload);
      setAviso(`Incidencia ${creada.codigoTicket || ""} creada.`);
      setCodigoTicket("");
      setDescripcionInicial("");
      setIdCategoriaCrear("");
      setMostrarManual(false);
      await cargarDatos(filtro);
    } catch (err) {
      setError(err.message || "Error al crear incidencia");
    }
  }

  async function handleTomar(id) {
    setError("");
    setAviso("");
    const tecnicoNum = Number(idTecnico);
    if (!tecnicoNum) {
      setError("Ingresa un ID de técnico válido antes de tomar el ticket.");
      return;
    }
    try {
      await tomarIncidencia(id, tecnicoNum);
      setAviso(`Incidencia #${id} asignada al técnico ${tecnicoNum}.`);
      await cargarDatos(filtro);
    } catch (err) {
      setError(err.message || "Error al tomar incidencia");
    }
  }

  function abrirModalCerrar(item) {
    setTicketCerrar(item);
    setSolucionDetalle(item.solucionDetalle || "");
    setIdCategoriaCerrar(item.categoria?.idCategoria ? String(item.categoria.idCategoria) : "");
  }

  async function handleConfirmarCerrar(e) {
    e.preventDefault();
    if (!ticketCerrar) return;
    setError("");
    setAviso("");
    try {
      await cerrarIncidencia(ticketCerrar.idIncidencia, {
        idCategoria: idCategoriaCerrar ? Number(idCategoriaCerrar) : null,
        solucionDetalle: solucionDetalle.trim(),
      });
      setAviso(`Incidencia ${ticketCerrar.codigoTicket} cerrada.`);
      setTicketCerrar(null);
      setSolucionDetalle("");
      setIdCategoriaCerrar("");
      await cargarDatos(filtro);
    } catch (err) {
      setError(err.message || "Error al cerrar incidencia");
    }
  }

  return (
    <div className="app-shell">
      <header className="topbar">
        <div>
          <h1>Hum_Incidencias</h1>
          <p className="subtitle">Tablero de soporte TI y simulador de reportes</p>
        </div>
        <div className="topbar-controls">
          <label className="inline-field">
            ID Técnico
            <input
              type="number"
              min="1"
              value={idTecnico}
              onChange={(e) => setIdTecnico(e.target.value)}
            />
          </label>
          <button type="button" onClick={() => setMostrarManual((v) => !v)}>
            {mostrarManual ? "Ocultar manual" : "Nueva incidencia"}
          </button>
          <button type="button" onClick={() => cargarDatos(filtro)} disabled={cargando}>
            {cargando ? "Actualizando..." : "Refrescar"}
          </button>
        </div>
      </header>

      {error && <div className="alert error">{error}</div>}
      {aviso && <div className="alert ok">{aviso}</div>}

      <section className="panel-grid">
        <form className="card" onSubmit={handleEnviarWhatsapp}>
          <h2>Simulador WhatsApp</h2>
          <div className="form-row">
            <label>
              Teléfono remitente
              <input
                value={wspTelefono}
                onChange={(e) => setWspTelefono(e.target.value)}
                required
              />
            </label>
            <label>
              Mensaje
              <input
                value={wspMensaje}
                onChange={(e) => setWspMensaje(e.target.value)}
                required
              />
            </label>
          </div>
          <button type="submit" className="primary">
            Enviar al webhook
          </button>
          {wspRespuesta && <p className="wsp-reply">{wspRespuesta}</p>}
        </form>

        {mostrarManual && (
          <form className="card" onSubmit={handleCrearManual}>
            <h2>Registro manual</h2>
            <div className="form-row">
              <label>
                Código ticket (opcional)
                <input
                  value={codigoTicket}
                  onChange={(e) => setCodigoTicket(e.target.value)}
                  placeholder="TKT-2026-01"
                />
              </label>
              <label>
                Origen
                <select value={origen} onChange={(e) => setOrigen(e.target.value)}>
                  <option value="LLAMADA">LLAMADA</option>
                  <option value="WSP">WSP</option>
                </select>
              </label>
              <label>
                Salón
                <input
                  value={codigoSalon}
                  onChange={(e) => setCodigoSalon(e.target.value)}
                  required
                />
              </label>
              <label>
                ID Categoría (opcional)
                <input
                  type="number"
                  min="1"
                  value={idCategoriaCrear}
                  onChange={(e) => setIdCategoriaCrear(e.target.value)}
                />
              </label>
            </div>
            <label>
              Descripción inicial
              <input
                value={descripcionInicial}
                onChange={(e) => setDescripcionInicial(e.target.value)}
                required
              />
            </label>
            <button type="submit" className="primary">
              Guardar incidencia
            </button>
          </form>
        )}
      </section>

      <section className="toolbar">
        <div className="chips">
          {ESTADOS.map((estado) => (
            <button
              key={estado}
              type="button"
              className={filtro === estado ? "chip active" : "chip"}
              onClick={() => setFiltro(estado)}
            >
              {estado}
            </button>
          ))}
        </div>
        <input
          className="search-input"
          placeholder="Buscar por ticket, salón, categoría o técnico..."
          value={busqueda}
          onChange={(e) => setBusqueda(e.target.value)}
        />
      </section>

      <section className="tickets-grid">
        {incidenciasFiltradas.map((item) => (
          <article key={item.idIncidencia} className="ticket-card">
            <div className="ticket-head">
              <span className="ticket-code">{item.codigoTicket}</span>
              <span className={`badge status-${(item.estado || "").toLowerCase()}`}>
                {item.estado}
              </span>
            </div>

            <p className="ticket-desc">{item.descripcionInicial}</p>

            <dl className="meta">
              <div>
                <dt>Salón</dt>
                <dd>{item.salon?.codigo || "-"}</dd>
              </div>
              <div>
                <dt>Categoría</dt>
                <dd>{item.categoria?.nombre || "Sin asignar"}</dd>
              </div>
              <div>
                <dt>Origen</dt>
                <dd>{item.origen || "-"}</dd>
              </div>
              <div>
                <dt>Técnico</dt>
                <dd>{item.tecnicoAtendio?.nombre || item.tecnicoDefecto || "Soporte TI"}</dd>
              </div>
            </dl>

            {item.solucionDetalle && (
              <p className="solution">
                <strong>Solución:</strong> {item.solucionDetalle}
              </p>
            )}

            <div className="ticket-actions">
              {item.estado === "REPORTADO" && (
                <button
                  type="button"
                  className="primary"
                  onClick={() => handleTomar(item.idIncidencia)}
                >
                  Tomar ticket
                </button>
              )}
              {item.estado !== "RESUELTO" && (
                <button type="button" onClick={() => abrirModalCerrar(item)}>
                  Cerrar
                </button>
              )}
            </div>
          </article>
        ))}

        {!cargando && incidenciasFiltradas.length === 0 && (
          <p className="empty">No hay incidencias para este filtro.</p>
        )}
      </section>

      {ticketCerrar && (
        <div className="modal-backdrop" onClick={() => setTicketCerrar(null)}>
          <form
            className="modal card"
            onClick={(e) => e.stopPropagation()}
            onSubmit={handleConfirmarCerrar}
          >
            <h2>Cerrar {ticketCerrar.codigoTicket}</h2>
            <label>
              ID Categoría (opcional)
              <input
                type="number"
                min="1"
                value={idCategoriaCerrar}
                onChange={(e) => setIdCategoriaCerrar(e.target.value)}
              />
            </label>
            <label>
              Detalle de solución
              <textarea
                rows="3"
                value={solucionDetalle}
                onChange={(e) => setSolucionDetalle(e.target.value)}
                placeholder="Ej. Se reajustó cable HDMI y se reinició el proyector"
                required
              />
            </label>
            <div className="ticket-actions">
              <button type="submit" className="primary">
                Confirmar cierre
              </button>
              <button type="button" onClick={() => setTicketCerrar(null)}>
                Cancelar
              </button>
            </div>
          </form>
        </div>
      )}
    </div>
  );
}
