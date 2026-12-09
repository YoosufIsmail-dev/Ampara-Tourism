/*
 * Ampara Tourism — shared UI shell, i18n and light UX motion.
 */
(function () {
  'use strict';

  /* ───────────── Config ───────────── */
  const SUPPORTED = ['en', 'ta', 'si'];
  const DEFAULT_LANG = 'en';
  const LABELS = { en: 'English', ta: 'தமிழ்', si: 'සිංහල' };
  const PAGES = [
    { href: '/map.html', key: 'nav.places', fallback: 'Explore' },
    { href: '/town.html?town=Pottuvil', key: 'nav.townGuide', fallback: 'Town Guide' },
    { href: '/events.html', key: 'nav.events', fallback: 'Events' },
    { href: '/analytics.html', key: 'nav.analytics', fallback: 'Analytics' },
  ];

  const I18N_ATTRS = ['placeholder', 'title', 'aria-label'];
  const I18N_SELECTOR = ['[data-i18n]', ...I18N_ATTRS.map((a) => `[data-i18n-${a}]`)].join(',');
  const REVEAL_SELECTOR = '.item,.card,.stat,.chart-box,.section-head';
  const CACHE_PREFIX = 'ampara:i18n:v3:';

  const reduceMotion = window.matchMedia('(prefers-reduced-motion: reduce)');

  /* ───────────── Safe storage ───────────── */
  const store = {
    get(key) { try { return localStorage.getItem(key); } catch { return null; } },
    set(key, value) { try { localStorage.setItem(key, value); } catch { /* ignore */ } },
  };

  /* ───────────── Language ───────────── */
  function detectLang() {
    const prefs = navigator.languages && navigator.languages.length ? navigator.languages : [navigator.language];
    for (const tag of prefs) {
      const base = String(tag || '').toLowerCase().split('-')[0];
      if (SUPPORTED.includes(base)) return base;
    }
    return DEFAULT_LANG;
  }

  function currentLang() {
    const saved = store.get('lang');
    return SUPPORTED.includes(saved) ? saved : detectLang();
  }

  /* ───────────── Dictionary ───────────── */
  let dict = {};
  let requestToken = 0;
  let inflight = null;

  function readCache(lang) {
    try { return JSON.parse(store.get(CACHE_PREFIX + lang)) || null; } catch { return null; }
  }

  async function fetchDict(lang, signal) {
    const res = await fetch('/api/i18n/' + encodeURIComponent(lang) + '?t=' + Date.now(), { signal });
    if (!res.ok) throw new Error('i18n request failed: ' + res.status);
    return res.json();
  }

  function lookup(key, fallback) {
    const value = dict[key];
    return typeof value === 'string' && value ? value : fallback;
  }

  async function applyTranslations() {
    const lang = currentLang();
    const token = ++requestToken;

    document.documentElement.lang = lang;
    markLangButtons(lang);

    const cached = readCache(lang);
    if (cached) { dict = cached; translate(document); }

    if (inflight) inflight.abort();
    inflight = new AbortController();

    try {
      const fresh = await fetchDict(lang, inflight.signal);
      if (token !== requestToken) return false;
      const changed = !cached || JSON.stringify(fresh) !== JSON.stringify(cached);
      dict = fresh;
      store.set(CACHE_PREFIX + lang, JSON.stringify(fresh));
      if (changed) translate(document);
      return true;
    } catch (err) {
      if (err.name === 'AbortError' || token !== requestToken) return false;
      if (!cached) { dict = {}; translate(document); }
      return true;
    }
  }

  async function setLang(lang) {
    if (!SUPPORTED.includes(lang)) return;
    if (store.get('lang') === lang) return;
    store.set('lang', lang);
    window.location.reload();
  }

  function markLangButtons(lang) {
    document.querySelectorAll('.lang-btn').forEach((btn) => {
      const on = btn.dataset.lang === lang;
      btn.classList.toggle('active', on);
      btn.setAttribute('aria-pressed', String(on));
    });
  }

  /* ───────────── DOM translation ───────────── */
  const originals = new WeakMap();

  function translateEl(el) {
    let saved = originals.get(el);
    if (!saved) originals.set(el, (saved = {}));

    const textKey = el.getAttribute('data-i18n');
    if (textKey) {
      if (saved.text === undefined) saved.text = el.textContent;
      const next = lookup(textKey, saved.text);
      if (el.textContent !== next) el.textContent = next;
    }
    for (const attr of I18N_ATTRS) {
      const key = el.getAttribute('data-i18n-' + attr);
      if (!key) continue;
      if (saved[attr] === undefined) saved[attr] = el.getAttribute(attr) || '';
      const next = lookup(key, saved[attr]);
      if (el.getAttribute(attr) !== next) el.setAttribute(attr, next);
    }
  }

  function translate(root = document) {
    if (!root || !root.querySelectorAll) return;
    if (root.matches && root.matches(I18N_SELECTOR)) translateEl(root);
    root.querySelectorAll(I18N_SELECTOR).forEach(translateEl);
  }

  /* ───────────── Navigation ───────────── */
  function h(tag, props, ...children) {
    const node = document.createElement(tag);
    for (const [name, value] of Object.entries(props || {})) {
      if (value == null || value === false) continue;
      if (name === 'class') node.className = value;
      else node.setAttribute(name, value === true ? '' : value);
    }
    node.append(...children);
    return node;
  }

  function pathOf(href) {
    try { return new URL(href, location.origin).pathname; } catch { return href; }
  }

  // ⭐ இந்தப் புதிய ஃபங்ஷன் தான் CSS பிழைகளைச் சரிசெய்யும்
  function injectGlobalNavFixes() {
    if (document.getElementById('nav-fix-styles')) return;
    const style = document.createElement('style');
    style.id = 'nav-fix-styles';
    style.innerHTML = `
      /* 🌴 எமோஜியை மறைக்க */
      .brand::before, .brand::after, 
      #app-nav::before, #app-nav::after, 
      .nav-links::before, .nav-links::after { 
          content: none !important; 
          display: none !important; 
      }
      /* லோகோ மற்றும் எழுத்துக்களை சரியாக அலைன் செய்ய */
      .brand {
          display: flex !important;
          align-items: center !important;
          gap: 12px !important;
          text-decoration: none !important;
      }
      .brand img {
          width: 42px !important;
          height: 42px !important;
          border-radius: 8px !important;
          object-fit: cover !important;
          margin-right: 0 !important;
      }
    `;
    document.head.appendChild(style);
  }

  function renderNav(activeHref) {
    injectGlobalNavFixes(); // ⭐ CSS பிக்ஸ் இங்கே இயங்கும்

    const nav = document.getElementById('app-nav');
    if (!nav) return;

    const lang = currentLang();
    const activePath = pathOf(activeHref || location.pathname);

    if (nav.tagName !== 'NAV') nav.setAttribute('role', 'navigation');
    nav.setAttribute('aria-label', 'Main');
    nav.setAttribute('data-i18n-aria-label', 'nav.label');

    // Logo படம்
    const brandImg = document.createElement('img');
    brandImg.src = '/images/logo.png';
    brandImg.alt = 'Ampara Tourism Logo';
    brandImg.onerror = function() { this.style.display = 'none'; };

    const brandText = h('span', { 
        style: 'font-family: "Poppins", sans-serif; font-weight: 600; font-size: 1.3rem; letter-spacing: 0.5px; color: #fff;'
    }, 'Ampara Tourism');

    const brand = h('div', { class: 'brand' }, brandImg, brandText);

    const links = h('div', { class: 'nav-links' }, ...PAGES.map((page) => {
      const active = pathOf(page.href) === activePath;
      return h('a', {
        href: page.href,
        'data-i18n': page.key,
        class: active ? 'active' : null,
        'aria-current': active ? 'page' : null,
      }, page.fallback);
    }));

    const switcher = h('div', { class: 'lang-switcher', role: 'group', 'aria-label': 'Language', 'data-i18n-aria-label': 'nav.language' },
      ...SUPPORTED.map((code) => {
        const on = code === lang;
        const btn = h('button', {
          type: 'button',
          class: 'lang-btn' + (on ? ' active' : ''),
          'data-lang': code,
          lang: code,
          'aria-pressed': String(on),
        }, LABELS[code]);
        btn.addEventListener('click', () => setLang(code));
        return btn;
      }));

    nav.replaceChildren(brand, links, switcher);
    translate(nav);
    ensureSkipLink();
    trackNavHeight(nav);
  }

  function ensureSkipLink() {
    if (document.querySelector('.skip-link')) return;
    const main = document.querySelector('main, [role="main"], .page-shell, .town-shell, #layout');
    if (!main) return;
    if (!main.id) main.id = 'main-content';
    if (!main.hasAttribute('tabindex')) main.setAttribute('tabindex', '-1');
    const link = h('a', { class: 'skip-link', href: '#' + main.id, 'data-i18n': 'a11y.skipToContent' }, 'Skip to content');
    document.body.prepend(link);
    translate(link);
  }

  let navObserver = null;
  function trackNavHeight(nav) {
    const write = () => document.documentElement.style.setProperty('--nav-h', nav.offsetHeight + 'px');
    write();
    if (!navObserver && 'ResizeObserver' in window) {
      navObserver = new ResizeObserver(write);
      navObserver.observe(nav);
    }
  }

  /* ───────────── Scroll reveal ───────────── */
  let revealObserver = null;

  function onReveal(entries) {
    let order = 0;
    for (const entry of entries) {
      if (!entry.isIntersecting) continue;
      entry.target.style.setProperty('--reveal-delay', Math.min(order++, 6) * 60 + 'ms');
      entry.target.classList.add('in-view');
      revealObserver.unobserve(entry.target);
    }
  }

  function observeReveal(root = document) {
    if (reduceMotion.matches || !('IntersectionObserver' in window) || !root.querySelectorAll) return;
    revealObserver = revealObserver || new IntersectionObserver(onReveal, { rootMargin: '0px 0px -8% 0px' });

    const targets = Array.from(root.querySelectorAll(REVEAL_SELECTOR));
    if (root.matches && root.matches(REVEAL_SELECTOR)) targets.unshift(root);
    for (const el of targets) {
      if (el.classList.contains('reveal')) continue;
      el.classList.add('reveal');
      revealObserver.observe(el);
    }
  }

  /* ───────────── Dynamic content ───────────── */
  const nodeHooks = [translate, observeReveal];
  let booted = false;
  function onNodesAdded(fn) {
    nodeHooks.push(fn);
    if (booted) fn(document);
  }

  function watchDom() {
    if (!('MutationObserver' in window)) return;
    const pending = new Set();
    let scheduled = false;

    const flush = () => {
      scheduled = false;
      pending.forEach((node) => {
        if (node.isConnected) nodeHooks.forEach((fn) => fn(node));
      });
      pending.clear();
    };

    new MutationObserver((mutations) => {
      for (const m of mutations) {
        m.addedNodes.forEach((n) => { if (n.nodeType === 1) pending.add(n); });
      }
      if (pending.size && !scheduled) {
        scheduled = true;
        requestAnimationFrame(flush);
      }
    }).observe(document.body, { childList: true, subtree: true });
  }

  /* ───────────── Boot ───────────── */
  function init() {
    applyTranslations();
    nodeHooks.forEach((fn) => fn(document));
    booted = true;
    watchDom();
  }

  window.addEventListener('storage', (e) => {
    if (e.key !== 'lang') return;
    applyTranslations().then((latest) => {
      if (latest) document.dispatchEvent(new CustomEvent('ampara:langchange', { detail: currentLang() }));
    });
  });

  window.AmparaCommon = {
    currentLang,
    setLang,
    applyTranslations,
    renderNav,
    t: (key, fallback) => lookup(key, fallback),
    translate,
    observeReveal,
    onNodesAdded,
  };

  if (document.readyState === 'loading') document.addEventListener('DOMContentLoaded', init);
  else init();
})();