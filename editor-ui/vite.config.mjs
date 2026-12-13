import { readFile } from "node:fs/promises";
import { fileURLToPath } from "node:url";
import { defineConfig } from "vite";
import react from "@vitejs/plugin-react";

export default defineConfig({
  plugins: [
    react(),
    {
      name: "progressivestages-logo",
      async configureServer(server) {
        const logo = await readFile(new URL("../src/main/resources/progressivestages.png", import.meta.url));
        server.middlewares.use((request, response, next) => {
          const path = request.url?.split("?", 1)[0];
          if (path !== "/logo.png" || (request.method !== "GET" && request.method !== "HEAD")) return next();
          response.setHeader("Content-Type", "image/png");
          response.setHeader("Content-Length", logo.length);
          response.end(request.method === "HEAD" ? undefined : logo);
        });
      }
    }
  ],
  base: "/",
  build: {
    outDir: fileURLToPath(new URL("../src/main/resources/assets/progressivestages/editor", import.meta.url)),
    emptyOutDir: true,
    sourcemap: false,
    cssCodeSplit: false,
    rollupOptions: {
      output: {
        entryFileNames: "app.js",
        assetFileNames: asset => asset.name?.endsWith(".css") ? "app.css" : "asset.[ext]",
        chunkFileNames: "chunk.[hash].js"
      }
    }
  }
});
