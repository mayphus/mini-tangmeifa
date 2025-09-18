import type { Config } from 'tailwindcss'
import { getIconCollections, iconsPlugin } from '@egoist/tailwindcss-icons'

export default <Config>{
  content: [
    // Add the directories that should be scanned for Tailwind classes
    'src/**/*.{wxml,js,ts}',
  ],
  theme: {
    extend: {},
  },
  plugins: [
    iconsPlugin({
      collections: getIconCollections(['mdi']),
    }),
  ],
  corePlugins: {
    // Mini programs do not need preflight or container; if you target both mini programs and web (H5), wrap this in env-specific config
    preflight: false,
    container: false,
  },
}
