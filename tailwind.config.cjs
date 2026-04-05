/** @type {import('tailwindcss').Config} */
module.exports = {
  content: ["./src/tangmeifa_mini/**/*.{clj,cljc,cljs}"],
  theme: {
    extend: {},
  },
  plugins: [],
  corePlugins: {
    preflight: false,
  },
  // Add separator configuration to avoid illegal characters in WXSS selectors
  separator: '_',
};
