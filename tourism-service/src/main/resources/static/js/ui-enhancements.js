/* Tap feedback: a brief press animation on buttons.
 * Uses the Web Animations API — no class toggling and no forced reflow
 * (the old `void b.offsetWidth` trick), and it never leaves state behind. */
(function () {
  'use strict';

  const reduceMotion = window.matchMedia('(prefers-reduced-motion: reduce)');
  const PRESSABLE = 'button, .btn, .primary-btn, .ghost-btn, [role="button"]';
  const KEYFRAMES = [
    { transform: 'scale(1)' },
    { transform: 'scale(0.96)' },
    { transform: 'scale(1)' },
  ];

  document.addEventListener('click', (event) => {
    if (reduceMotion.matches) return;

    const el = event.target instanceof Element ? event.target.closest(PRESSABLE) : null;
    if (!el || el.disabled || el.getAttribute('aria-disabled') === 'true') return;
    if (typeof el.animate !== 'function') return;

    el.animate(KEYFRAMES, { duration: 240, easing: 'ease-out' });
  });
})();
