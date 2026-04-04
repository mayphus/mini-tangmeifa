import ci from 'miniprogram-ci';
import path from 'path';
import { fileURLToPath } from 'url';

const __dirname = path.dirname(fileURLToPath(import.meta.url));

const project = new ci.Project({
  appid: 'wxc83ef584aa609be0',
  type: 'miniProgram',
  projectPath: path.join(__dirname, 'dist'),
  privateKeyPath: path.join(__dirname, 'private.key'),
  ignores: ['node_modules/**'],
});

const previewResult = await ci.preview({
  project,
  desc: 'Lisp version preview',
  setting: {
    es6: false,
    minify: true,
  },
  qrcodeFormat: 'image',
  qrcodeOutputDest: path.join(__dirname, 'preview.jpg'),
  onProgressUpdate: console.log,
});

console.log('Preview Result:', previewResult);
