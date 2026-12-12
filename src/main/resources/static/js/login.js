(() => {
  'use strict';

  const root = document.querySelector('.cl-login01');
  if (!root) return;

  const form = root.querySelector('[data-form]');
  const live = root.querySelector('[data-live]');
  if (!form) return;

  const say = (text) => {
    if (!live) return;
    live.textContent = '';
    const p = document.createElement('p');
    p.textContent = text;
    live.append(p);
  };

  const messageFor = (el) => {
    const valor = el.value.trim();
    if (el.required && !valor) return el.dataset.msg || 'Este campo es obligatorio.';
    if (el.minLength > 0 && el.value.length < el.minLength) {
      return `La clave debe tener al menos ${el.minLength} caracteres.`;
    }
    return '';
  };

  const check = (field) => {
    const input = field.querySelector('input');
    const msg = messageFor(input);
    field.querySelector('[data-error]').textContent = msg;
    field.classList.toggle('is-error', !!msg);
    input.setAttribute('aria-invalid', msg ? 'true' : 'false');
    return !msg;
  };

  const fields = Array.from(form.querySelectorAll('[data-field]'));
  fields.forEach((field) => {
    field.addEventListener('focusout', (event) => {
      if (field.contains(event.relatedTarget)) return;
      if (!field.querySelector('input').value && !field.dataset.touched) return;
      field.dataset.touched = '1';
      check(field);
    });
    field.addEventListener('input', () => {
      if (field.dataset.touched) check(field);
    });
  });

  root.querySelectorAll('[data-pw-toggle]').forEach((btn) => {
    const input = document.getElementById(btn.getAttribute('aria-controls'));
    if (!input) return;
    btn.addEventListener('click', () => {
      const mostrar = input.type === 'password';
      input.type = mostrar ? 'text' : 'password';
      btn.setAttribute('aria-pressed', String(mostrar));
    });
  });

  form.addEventListener('submit', (event) => {
    fields.forEach((field) => { field.dataset.touched = '1'; });
    const invalidos = fields.filter((field) => !check(field));
    if (invalidos.length > 0) {
      event.preventDefault();
      say(invalidos.length === 1
        ? 'Revisa el campo resaltado para continuar.'
        : `Revisa los ${invalidos.length} campos resaltados para continuar.`);
      invalidos[0].querySelector('input').focus();
    }
  });
})();
