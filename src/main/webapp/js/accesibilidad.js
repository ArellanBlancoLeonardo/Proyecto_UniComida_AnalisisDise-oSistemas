(function () {
  const btn = document.getElementById("btnAccesibilidad");
  const live = document.getElementById("estadoAccesibilidad");

  function aplicarEstado(activo) {
    document.body.classList.toggle("modo-accesible", activo);
    if (btn) {
      btn.setAttribute("aria-pressed", String(activo));
    }
    if (live) {
      live.textContent = activo
        ? "Modo de alto contraste y texto grande activado."
        : "Modo visual estándar activado.";
    }
  }

  const guardado = localStorage.getItem("unicomida_accesible") === "true";
  aplicarEstado(guardado);

  if (btn) {
    btn.addEventListener("click", function () {
      const nuevoEstado = !document.body.classList.contains("modo-accesible");
      localStorage.setItem("unicomida_accesible", String(nuevoEstado));
      aplicarEstado(nuevoEstado);
    });
  }
})();
