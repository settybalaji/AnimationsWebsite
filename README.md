# Animation Starter Pack

This starter pack contains separate HTML, CSS, JavaScript and Java examples.

## Folder structure

- `frontend/index.html` — landing page and UI demo
- `frontend/css/style.css` — all page styling and CSS keyframe animations
- `frontend/js/app.js` — theme toggle, animated counters and demo login interaction
- `java/BouncingBall.java` — standalone Java Swing bouncing-ball animation

## Run the web demo

1. Open `frontend/index.html` in a browser, or open the project folder in VS Code.
2. For a local development server, from the `frontend` folder run:
   `python3 -m http.server 8000`
3. Visit `http://localhost:8000`.

## Run the Java animation

Requires a JDK.

From the `java` folder:

```bash
javac BouncingBall.java
java BouncingBall
```

## Notes

- The login is only a front-end demonstration. It does not authenticate users or send credentials.
- Java Swing is a desktop UI toolkit; it is separate from browser HTML/CSS/JavaScript animations.
- To use the web animations in an existing project, copy the HTML section you need and link the CSS and JavaScript files.
- The examples respect the user's reduced-motion accessibility preference.
# AnimationsWebsite
