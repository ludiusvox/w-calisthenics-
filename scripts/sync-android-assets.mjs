// Copies the Vite production build into the Android asset folder so the
// WebView shell (file:///android_asset/index.html) serves the current web app.
// Run after any change under src/: npm run sync:android
import { cpSync, mkdirSync, rmSync } from 'node:fs';
import { resolve, dirname } from 'node:path';
import { fileURLToPath } from 'node:url';

const root = resolve(dirname(fileURLToPath(import.meta.url)), '..');
const dist = resolve(root, 'dist');
const assets = resolve(root, 'app', 'src', 'main', 'assets');

rmSync(resolve(assets, 'assets'), { recursive: true, force: true });
mkdirSync(resolve(assets, 'assets'), { recursive: true });
cpSync(resolve(dist, 'index.html'), resolve(assets, 'index.html'));
cpSync(resolve(dist, 'assets'), resolve(assets, 'assets'), { recursive: true });

console.log('Synced dist/ -> app/src/main/assets/');