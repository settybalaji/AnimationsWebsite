// Theme toggle
const themeToggle = document.getElementById("themeToggle");
themeToggle.addEventListener("click", () => {
  document.body.classList.toggle("light-theme");
});

// Animate dashboard numbers when they enter the viewport.
const counters = document.querySelectorAll("[data-count]");
const countObserver = new IntersectionObserver((entries, observer) => {
  entries.forEach(entry => {
    if (!entry.isIntersecting) return;
    const element = entry.target;
    const target = Number(element.dataset.count);
    const duration = 1100;
    const start = performance.now();

    function update(now) {
      const progress = Math.min((now - start) / duration, 1);
      const eased = 1 - Math.pow(1 - progress, 3);
      element.textContent = Math.round(target * eased).toLocaleString();
      if (progress < 1) requestAnimationFrame(update);
    }
    requestAnimationFrame(update);
    observer.unobserve(element);
  });
}, { threshold: 0.5 });

counters.forEach(counter => countObserver.observe(counter));

// Demo-only login interaction. This does not authenticate or send data.
document.getElementById("demoLogin").addEventListener("click", () => {
  const message = document.getElementById("formMessage");
  message.textContent = "Demo button clicked. Connect this form to your backend for real login.";
});
