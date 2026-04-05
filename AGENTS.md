# Repository Guidelines

## Project Structure & Module Organization

```
src/
  tangmeifa_mini/  # ClojureScript source files (shadow-cljs)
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
src/static/              # Repo-local static assets copied into dist during postbuild
  app.json               # WeChat Mini Program configuration source
  sitemap.json           # Sitemap configuration source
  theme.json             # Theme configuration source
  pages/profile/
    avatar.png           # Profile avatar asset
src/tangmeifa_mini/pages/profile/page.cljc  # Lisp page definition rendered into WXML during postbuild
```

- **Lisp-First**: All logic must be written in ClojureScript within `src/tangmeifa_mini/`.
- **Interoperability**: Use `clj->js` to convert Clojure data structures for WeChat APIs (`App`, `Page`, `wx.*`).
- **Static Assets**: Keep Mini Program JSON files and images under `src/static/`; postbuild copies them into `dist`.
- **Template Source**: Define page structure in Lisp data under `src/tangmeifa_mini/.../*.cljc`; postbuild renders that into WXML artifacts.
- **Post-Processing**: The WeChat environment requires `App()` and `Page()` to be at the top level. Our build script automatically strips the Shadow-CLJS IIFE wrapper and patches generated WXSS for Mini Program compatibility.

## Build, Test, and Development Commands

- `pnpm dev` – start the Shadow-CLJS watcher for development.
- `pnpm build` – release build including ClojureScript compilation, Tailwind CSS generation, and the JS/CSS compatibility patches.
- `pnpm preview` – run `miniprogram-ci` to upload a preview and generate a QR code (`preview.jpg`).
- `pnpm postinstall` – apply the `weapp-tailwindcss` patch to `node_modules`.

## Coding Style & Naming Conventions

- **Language**: ClojureScript. Use hyphens for names in Lisp (`handle-action`) and underscores for directory names (`tangmeifa_mini`).
- **Styling**: Tailwind CSS with `weapp-tailwindcss` for Mini Program compatibility. Avoid illegal characters in class names (use `_` instead of `.` for fractions).
- **Naming**: Follow Conventional Commits (`feat:`, `fix:`, `chore:`, `docs:`, `ci:`).

## Deployment & Preview

- **AppID**: `wxc83ef584aa609be0`.
- **Private Key**: Required for `pnpm preview`. Store it as `private.key` in the root (ignored by git).
- **CI**: Uses `miniprogram-ci` for headless previews and uploads.

## Documentation Practices

- Keep `AGENTS.md` updated with any changes to the build pipeline or architectural shifts.
- Treat the `dist` folder as a volatile output; never edit files directly in `dist`.
