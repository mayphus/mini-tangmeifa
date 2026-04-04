/** @type {import('tailwindcss').Config} */
module.exports = {
  content: ["./dist/**/*.wxml"],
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
