# Repository Guidelines

## Project Structure & Module Organization

```
src/
  mini_tangmeifa_lisp/  # ClojureScript source files (shadow-cljs)
    app.cljs             # Application entry point
    core.cljs            # Shared core logic
    pages/
      profile/
        index.cljs       # Profile page logic
  app.scss               # Main Tailwind CSS source
dist/                    # Output directory for WeChat DevTools (ignored)
  app.js                 # Compiled and patched application logic
  app.json               # WeChat Mini Program configuration
  app.wxss               # Compiled and patched Tailwind styles
  pages/
    profile/
      index.js           # Compiled and patched page logic
      index.wxml         # Page structure (copied from original)
      index.wxss         # Page styles
```

- **Lisp-First**: All logic must be written in ClojureScript within `src/mini_tangmeifa_lisp/`.
- **Interoperability**: Use `clj->js` to convert Clojure data structures for WeChat APIs (`App`, `Page`, `wx.*`).
- **Post-Processing**: The WeChat environment requires `App()` and `Page()` to be at the top level. Our build script automatically strips the Shadow-CLJS IIFE wrapper.

## Build, Test, and Development Commands

- `pnpm dev` – start the Shadow-CLJS watcher for development.
- `pnpm build` – release build including ClojureScript compilation, Tailwind CSS generation, and the JS/CSS compatibility patches.
- `pnpm preview` – run `miniprogram-ci` to upload a preview and generate a QR code (`preview.jpg`).
- `pnpm postinstall` – apply the `weapp-tailwindcss` patch to `node_modules`.

## Coding Style & Naming Conventions

- **Language**: ClojureScript. Use hyphens for names in Lisp (`handle-action`) and underscores for directory names (`mini_tangmeifa_lisp`).
- **Styling**: Tailwind CSS with `weapp-tailwindcss` for Mini Program compatibility. Avoid illegal characters in class names (use `_` instead of `.` for fractions).
- **Naming**: Follow Conventional Commits (`feat:`, `fix:`, `chore:`, `docs:`, `ci:`).

## Deployment & Preview

- **AppID**: `wxc83ef584aa609be0`.
- **Private Key**: Required for `pnpm preview`. Store it as `private.key` in the root (ignored by git).
- **CI**: Uses `miniprogram-ci` for headless previews and uploads.

## Documentation Practices

- Keep `AGENTS.md` updated with any changes to the build pipeline or architectural shifts.
- Treat the `dist` folder as a volatile output; never edit files directly in `dist`.
