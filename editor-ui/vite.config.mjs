import { createReadStream } from "node:fs";
import { defineConfig } from "vite";
import react from "@vitejs/plugin-react";

export default defineConfig({
  plugins: [
    react(),
    {
      name: "progressivestages-logo",
      configureServer(server) {
        const logo = new URL("../src/main/resources/progressivestages.png", import.meta.url);
        server.middlewares.use((request, response, next) => {
          if (request.method !== "GET" || request.url !== "/logo.png") return next();
          const stream = createReadStream(logo);
          stream.once("error", next);
          stream.once("open", () => {
            response.setHeader("Content-Type", "image/png");
            stream.pipe(response);
          });
        });
      }
    }
  ],
  base: "/",
  build: {
    outDir: new URL("../src/main/resources/assets/progressivestages/editor", import.meta.url).pathname,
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
