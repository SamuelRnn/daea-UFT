(() => {
  'use strict';

  document.querySelectorAll('.app-alert.alert-success, .app-alert.alert-warning').forEach((alerta) => {
    window.setTimeout(() => {
      if (window.bootstrap) {
        const instancia = bootstrap.Alert.getOrCreateInstance(alerta);
        instancia.close();
      }
    }, 5500);
  });

  if (window.bootstrap) {
    document.querySelectorAll('[data-bs-toggle="tooltip"]').forEach((el) => {
      new bootstrap.Tooltip(el);
    });
  }
})();
