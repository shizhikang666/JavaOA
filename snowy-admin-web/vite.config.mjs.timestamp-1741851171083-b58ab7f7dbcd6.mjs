// vite.config.mjs
import { resolve } from "path";
import { defineConfig, loadEnv } from "file:///E:/workspace/oa-core/snowy/snowy-admin-web/node_modules/vite/dist/node/index.js";
import vue from "file:///E:/workspace/oa-core/snowy/snowy-admin-web/node_modules/@vitejs/plugin-vue/dist/index.mjs";
import Components from "file:///E:/workspace/oa-core/snowy/snowy-admin-web/node_modules/unplugin-vue-components/dist/vite.js";
import VueJSX from "file:///E:/workspace/oa-core/snowy/snowy-admin-web/node_modules/@vitejs/plugin-vue-jsx/dist/index.mjs";
import AutoImport from "file:///E:/workspace/oa-core/snowy/snowy-admin-web/node_modules/unplugin-auto-import/dist/vite.js";
import vueSetupExtend from "file:///E:/workspace/oa-core/snowy/snowy-admin-web/node_modules/vite-plugin-vue-setup-extend/dist/index.mjs";
import { visualizer } from "file:///E:/workspace/oa-core/snowy/snowy-admin-web/node_modules/rollup-plugin-visualizer/dist/plugin/index.js";
import Less2CssVariablePlugin from "file:///E:/workspace/oa-core/snowy/snowy-admin-web/node_modules/antd-less-to-css-variable/dist/index.js";
import viteCompression from "file:///E:/workspace/oa-core/snowy/snowy-admin-web/node_modules/vite-plugin-compression/dist/index.mjs";
import { theme } from "file:///E:/workspace/oa-core/snowy/snowy-admin-web/node_modules/ant-design-vue/lib/index.js";
import convertLegacyToken from "file:///E:/workspace/oa-core/snowy/snowy-admin-web/node_modules/ant-design-vue/lib/theme/convertLegacyToken.js";
import workerPlugin from "file:///E:/workspace/oa-core/snowy/snowy-admin-web/node_modules/worker-plugin/dist/worker-plugin.js";
var __vite_injected_original_dirname = "E:\\workspace\\oa-core\\snowy\\snowy-admin-web";
var { defaultAlgorithm, defaultSeed } = theme;
var mapToken = defaultAlgorithm(defaultSeed);
var v3Token = convertLegacyToken.default(mapToken);
var r = (...args) => resolve(__vite_injected_original_dirname, ".", ...args);
var vite_config_default = defineConfig(({ command, mode }) => {
  const envConfig = loadEnv(mode, "./");
  const alias = {
    "~": `${resolve(__vite_injected_original_dirname, "./")}`,
    "@/": `${resolve(__vite_injected_original_dirname, "src")}/`
  };
  return {
    server: {
      port: envConfig.VITE_PORT,
      proxy: {
        "/api/backend/": {
          target: envConfig.VITE_API_BASEURL,
          ws: false,
          changeOrigin: true,
          rewrite: (path) => path.replace(/^\/api/, "")
        }
      }
    },
    resolve: {
      alias
    },
    // 解决警告You are running the esm-bundler build of vue-i18n.
    define: {
      __VUE_I18N_FULL_INSTALL__: true,
      __VUE_I18N_LEGACY_API__: true,
      __VUE_I18N_PROD_DEVTOOLS__: true,
      __VUE_PROD_HYDRATION_MISMATCH_DETAILS__: true,
      __dirname: JSON.stringify(process.cwd())
    },
    build: {
      sourcemap: false,
      manifest: true,
      brotliSize: false,
      rollupOptions: {
        output: {
          manualChunks: {
            echarts: ["echarts"],
            "ant-design-vue": ["ant-design-vue"],
            vue: ["vue", "vue-router", "pinia", "vue-i18n"]
          }
        }
      },
      chunkSizeWarningLimit: 1e3
    },
    plugins: [
      vue({
        script: {
          refTransform: true,
          defineModel: true
        }
      }),
      viteCompression(),
      vueSetupExtend(),
      VueJSX(),
      AutoImport({
        imports: ["vue"],
        dirs: ["./src/utils/permission"],
        dts: r("src/auto-imports.d.ts")
      }),
      // 组件按需引入
      Components({
        dirs: [r("src/components")],
        dts: false,
        resolvers: []
      }),
      visualizer(),
      //使用worker插件
      workerPlugin()
    ],
    css: {
      preprocessorOptions: {
        less: {
          javascriptEnabled: true,
          plugins: [
            new Less2CssVariablePlugin({
              // TODO：有必要用的情况下，是否需要传入 variables，可能会造成重复引用
              variables: { ...v3Token }
            })
          ],
          modifyVars: v3Token
        }
      }
    },
    optimizeDeps: {}
  };
});
export {
  vite_config_default as default,
  r
};
//# sourceMappingURL=data:application/json;base64,ewogICJ2ZXJzaW9uIjogMywKICAic291cmNlcyI6IFsidml0ZS5jb25maWcubWpzIl0sCiAgInNvdXJjZXNDb250ZW50IjogWyJjb25zdCBfX3ZpdGVfaW5qZWN0ZWRfb3JpZ2luYWxfZGlybmFtZSA9IFwiRTpcXFxcd29ya3NwYWNlXFxcXG9hLWNvcmVcXFxcc25vd3lcXFxcc25vd3ktYWRtaW4td2ViXCI7Y29uc3QgX192aXRlX2luamVjdGVkX29yaWdpbmFsX2ZpbGVuYW1lID0gXCJFOlxcXFx3b3Jrc3BhY2VcXFxcb2EtY29yZVxcXFxzbm93eVxcXFxzbm93eS1hZG1pbi13ZWJcXFxcdml0ZS5jb25maWcubWpzXCI7Y29uc3QgX192aXRlX2luamVjdGVkX29yaWdpbmFsX2ltcG9ydF9tZXRhX3VybCA9IFwiZmlsZTovLy9FOi93b3Jrc3BhY2Uvb2EtY29yZS9zbm93eS9zbm93eS1hZG1pbi13ZWIvdml0ZS5jb25maWcubWpzXCI7LyoqXG4gKiAgQ29weXJpZ2h0IFsyMDIyXSBbaHR0cHM6Ly93d3cueGlhb251by52aXBdXG4gKlx0U25vd3lcdTkxQzdcdTc1MjhBUEFDSEUgTElDRU5TRSAyLjBcdTVGMDBcdTZFOTBcdTUzNEZcdThCQUVcdUZGMENcdTYwQThcdTU3MjhcdTRGN0ZcdTc1MjhcdThGQzdcdTdBMEJcdTRFMkRcdUZGMENcdTk3MDBcdTg5ODFcdTZDRThcdTYxMEZcdTRFRTVcdTRFMEJcdTUxRTBcdTcwQjlcdUZGMUFcbiAqXHQxLlx1OEJGN1x1NEUwRFx1ODk4MVx1NTIyMFx1OTY2NFx1NTQ4Q1x1NEZFRVx1NjUzOVx1NjgzOVx1NzZFRVx1NUY1NVx1NEUwQlx1NzY4NExJQ0VOU0VcdTY1ODdcdTRFRjZcdTMwMDJcbiAqXHQyLlx1OEJGN1x1NEUwRFx1ODk4MVx1NTIyMFx1OTY2NFx1NTQ4Q1x1NEZFRVx1NjUzOVNub3d5XHU2RTkwXHU3ODAxXHU1OTM0XHU5MEU4XHU3Njg0XHU3MjQ4XHU2NzQzXHU1OEYwXHU2NjBFXHUzMDAyXG4gKlx0My5cdTY3MkNcdTk4NzlcdTc2RUVcdTRFRTNcdTc4MDFcdTUzRUZcdTUxNERcdThEMzlcdTU1NDZcdTRFMUFcdTRGN0ZcdTc1MjhcdUZGMENcdTU1NDZcdTRFMUFcdTRGN0ZcdTc1MjhcdThCRjdcdTRGRERcdTc1NTlcdTZFOTBcdTc4MDFcdTU0OENcdTc2RjhcdTUxNzNcdTYzQ0ZcdThGRjBcdTY1ODdcdTRFRjZcdTc2ODRcdTk4NzlcdTc2RUVcdTUxRkFcdTU5MDRcdUZGMENcdTRGNUNcdTgwMDVcdTU4RjBcdTY2MEVcdTdCNDlcdTMwMDJcbiAqXHQ0Llx1NTIwNlx1NTNEMVx1NkU5MFx1NzgwMVx1NjVGNlx1NTAxOVx1RkYwQ1x1OEJGN1x1NkNFOFx1NjYwRVx1OEY2Rlx1NEVGNlx1NTFGQVx1NTkwNCBodHRwczovL3d3dy54aWFvbnVvLnZpcFxuICpcdDUuXHU0RTBEXHU1M0VGXHU0RThDXHU2QjIxXHU1MjA2XHU1M0QxXHU1RjAwXHU2RTkwXHU1M0MyXHU0RTBFXHU1NDBDXHU3QzdCXHU3QURFXHU1NEMxXHVGRjBDXHU1OTgyXHU2NzA5XHU2MEYzXHU2Q0Q1XHU1M0VGXHU4MDU0XHU3Q0ZCXHU1NkUyXHU5NjFGeGlhb251b2Jhc2VAcXEuY29tXHU1NTQ2XHU4QkFFXHU1NDA4XHU0RjVDXHUzMDAyXG4gKlx0Ni5cdTgyRTVcdTYwQThcdTc2ODRcdTk4NzlcdTc2RUVcdTY1RTBcdTZDRDVcdTZFRTFcdThEQjNcdTRFRTVcdTRFMEFcdTUxRTBcdTcwQjlcdUZGMENcdTk3MDBcdTg5ODFcdTY2RjRcdTU5MUFcdTUyOUZcdTgwRkRcdTRFRTNcdTc4MDFcdUZGMENcdTgzQjdcdTUzRDZTbm93eVx1NTU0Nlx1NEUxQVx1NjM4OFx1Njc0M1x1OEJCOFx1NTNFRlx1RkYwQ1x1OEJGN1x1NTcyOFx1NUI5OFx1N0Y1MVx1OEQyRFx1NEU3MFx1NjM4OFx1Njc0M1x1RkYwQ1x1NTczMFx1NTc0MFx1NEUzQSBodHRwczovL3d3dy54aWFvbnVvLnZpcFxuICovXG5pbXBvcnQgeyByZXNvbHZlIH0gZnJvbSAncGF0aCdcbmltcG9ydCB7IGRlZmluZUNvbmZpZywgbG9hZEVudiB9IGZyb20gJ3ZpdGUnXG5pbXBvcnQgdnVlIGZyb20gJ0B2aXRlanMvcGx1Z2luLXZ1ZSdcbmltcG9ydCBDb21wb25lbnRzIGZyb20gJ3VucGx1Z2luLXZ1ZS1jb21wb25lbnRzL3ZpdGUnXG5pbXBvcnQgVnVlSlNYIGZyb20gJ0B2aXRlanMvcGx1Z2luLXZ1ZS1qc3gnXG5pbXBvcnQgQXV0b0ltcG9ydCBmcm9tICd1bnBsdWdpbi1hdXRvLWltcG9ydC92aXRlJ1xuaW1wb3J0IHZ1ZVNldHVwRXh0ZW5kIGZyb20gJ3ZpdGUtcGx1Z2luLXZ1ZS1zZXR1cC1leHRlbmQnXG5pbXBvcnQgeyB2aXN1YWxpemVyIH0gZnJvbSAncm9sbHVwLXBsdWdpbi12aXN1YWxpemVyJ1xuaW1wb3J0IExlc3MyQ3NzVmFyaWFibGVQbHVnaW4gZnJvbSAnYW50ZC1sZXNzLXRvLWNzcy12YXJpYWJsZSdcbmltcG9ydCB2aXRlQ29tcHJlc3Npb24gZnJvbSAndml0ZS1wbHVnaW4tY29tcHJlc3Npb24nXG5cbi8vICBhbnQtZGVzaWduLXZ1ZSBcdTc2ODQgbGVzcyBcdTUzRDhcdTkxQ0ZcdUZGMENcdTkwMUFcdThGQzdcdTUxN0NcdTVCQjlcdTUzMDVcdTVDMDYgdjQgXHU1M0Q4XHU5MUNGXHU4RjZDXHU4QkQxXHU2MjEwIHYzIFx1NzI0OFx1NjcyQ1x1RkYwQ1x1NUU3Nlx1OTAxQVx1OEZDNyBsZXNzLWxvYWRlciBcdTZDRThcdTUxNjVcbmltcG9ydCB7IHRoZW1lIH0gZnJvbSAnYW50LWRlc2lnbi12dWUvbGliJ1xuaW1wb3J0IGNvbnZlcnRMZWdhY3lUb2tlbiBmcm9tICdhbnQtZGVzaWduLXZ1ZS9saWIvdGhlbWUvY29udmVydExlZ2FjeVRva2VuJ1xuaW1wb3J0IHdvcmtlclBsdWdpbiBmcm9tICd3b3JrZXItcGx1Z2luJ1xuXG5jb25zdCB7IGRlZmF1bHRBbGdvcml0aG0sIGRlZmF1bHRTZWVkIH0gPSB0aGVtZVxuY29uc3QgbWFwVG9rZW4gPSBkZWZhdWx0QWxnb3JpdGhtKGRlZmF1bHRTZWVkKVxuY29uc3QgdjNUb2tlbiA9IGNvbnZlcnRMZWdhY3lUb2tlbi5kZWZhdWx0KG1hcFRva2VuKVxuXG5leHBvcnQgY29uc3QgciA9ICguLi5hcmdzKSA9PiByZXNvbHZlKF9fZGlybmFtZSwgJy4nLCAuLi5hcmdzKVxuXG5leHBvcnQgZGVmYXVsdCBkZWZpbmVDb25maWcoKHsgY29tbWFuZCwgbW9kZSB9KSA9PiB7XG5cdGNvbnN0IGVudkNvbmZpZyA9IGxvYWRFbnYobW9kZSwgJy4vJylcblx0Y29uc3QgYWxpYXMgPSB7XG5cdFx0J34nOiBgJHtyZXNvbHZlKF9fZGlybmFtZSwgJy4vJyl9YCxcblx0XHQnQC8nOiBgJHtyZXNvbHZlKF9fZGlybmFtZSwgJ3NyYycpfS9gXG5cdH1cblx0cmV0dXJuIHtcblx0XHRzZXJ2ZXI6IHtcblx0XHRcdHBvcnQ6IGVudkNvbmZpZy5WSVRFX1BPUlQsXG5cdFx0XHRwcm94eToge1xuXHRcdFx0XHQnL2FwaS9iYWNrZW5kLyc6IHtcblx0XHRcdFx0XHR0YXJnZXQ6IGVudkNvbmZpZy5WSVRFX0FQSV9CQVNFVVJMLFxuXHRcdFx0XHRcdHdzOiBmYWxzZSxcblx0XHRcdFx0XHRjaGFuZ2VPcmlnaW46IHRydWUsXG5cdFx0XHRcdFx0cmV3cml0ZTogKHBhdGgpID0+IHBhdGgucmVwbGFjZSgvXlxcL2FwaS8sICcnKVxuXHRcdFx0XHR9XG5cdFx0XHR9XG5cdFx0fSxcblx0XHRyZXNvbHZlOiB7XG5cdFx0XHRhbGlhc1xuXHRcdH0sXG5cdFx0Ly8gXHU4OUUzXHU1MUIzXHU4QjY2XHU1NDRBWW91IGFyZSBydW5uaW5nIHRoZSBlc20tYnVuZGxlciBidWlsZCBvZiB2dWUtaTE4bi5cblx0XHRkZWZpbmU6IHtcblx0XHRcdF9fVlVFX0kxOE5fRlVMTF9JTlNUQUxMX186IHRydWUsXG5cdFx0XHRfX1ZVRV9JMThOX0xFR0FDWV9BUElfXzogdHJ1ZSxcblx0XHRcdF9fVlVFX0kxOE5fUFJPRF9ERVZUT09MU19fOiB0cnVlLFxuXHRcdFx0X19WVUVfUFJPRF9IWURSQVRJT05fTUlTTUFUQ0hfREVUQUlMU19fOiB0cnVlLFxuXHRcdFx0X19kaXJuYW1lOiBKU09OLnN0cmluZ2lmeShwcm9jZXNzLmN3ZCgpKVxuXHRcdH0sXG5cdFx0YnVpbGQ6IHtcblx0XHRcdHNvdXJjZW1hcDogZmFsc2UsXG5cdFx0XHRtYW5pZmVzdDogdHJ1ZSxcblx0XHRcdGJyb3RsaVNpemU6IGZhbHNlLFxuXHRcdFx0cm9sbHVwT3B0aW9uczoge1xuXHRcdFx0XHRvdXRwdXQ6IHtcblx0XHRcdFx0XHRtYW51YWxDaHVua3M6IHtcblx0XHRcdFx0XHRcdGVjaGFydHM6IFsnZWNoYXJ0cyddLFxuXHRcdFx0XHRcdFx0J2FudC1kZXNpZ24tdnVlJzogWydhbnQtZGVzaWduLXZ1ZSddLFxuXHRcdFx0XHRcdFx0dnVlOiBbJ3Z1ZScsICd2dWUtcm91dGVyJywgJ3BpbmlhJywgJ3Z1ZS1pMThuJ11cblx0XHRcdFx0XHR9XG5cdFx0XHRcdH1cblx0XHRcdH0sXG5cdFx0XHRjaHVua1NpemVXYXJuaW5nTGltaXQ6IDEwMDBcblx0XHR9LFxuXHRcdHBsdWdpbnM6IFtcblx0XHRcdHZ1ZSh7XG5cdFx0XHRcdHNjcmlwdDoge1xuXHRcdFx0XHRcdHJlZlRyYW5zZm9ybTogdHJ1ZSxcblx0XHRcdFx0XHRkZWZpbmVNb2RlbDogdHJ1ZVxuXHRcdFx0XHR9XG5cdFx0XHR9KSxcblx0XHRcdHZpdGVDb21wcmVzc2lvbigpLFxuXHRcdFx0dnVlU2V0dXBFeHRlbmQoKSxcblx0XHRcdFZ1ZUpTWCgpLFxuXHRcdFx0QXV0b0ltcG9ydCh7XG5cdFx0XHRcdGltcG9ydHM6IFsndnVlJ10sXG5cdFx0XHRcdGRpcnM6IFsnLi9zcmMvdXRpbHMvcGVybWlzc2lvbiddLFxuXHRcdFx0XHRkdHM6IHIoJ3NyYy9hdXRvLWltcG9ydHMuZC50cycpXG5cdFx0XHR9KSxcblx0XHRcdC8vIFx1N0VDNFx1NEVGNlx1NjMwOVx1OTcwMFx1NUYxNVx1NTE2NVxuXHRcdFx0Q29tcG9uZW50cyh7XG5cdFx0XHRcdGRpcnM6IFtyKCdzcmMvY29tcG9uZW50cycpXSxcblx0XHRcdFx0ZHRzOiBmYWxzZSxcblx0XHRcdFx0cmVzb2x2ZXJzOiBbXVxuXHRcdFx0fSksXG5cdFx0XHR2aXN1YWxpemVyKCksXG5cdFx0XHQvL1x1NEY3Rlx1NzUyOHdvcmtlclx1NjNEMlx1NEVGNlxuXHRcdFx0d29ya2VyUGx1Z2luKClcblx0XHRdLFxuXHRcdGNzczoge1xuXHRcdFx0cHJlcHJvY2Vzc29yT3B0aW9uczoge1xuXHRcdFx0XHRsZXNzOiB7XG5cdFx0XHRcdFx0amF2YXNjcmlwdEVuYWJsZWQ6IHRydWUsXG5cdFx0XHRcdFx0cGx1Z2luczogW1xuXHRcdFx0XHRcdFx0bmV3IExlc3MyQ3NzVmFyaWFibGVQbHVnaW4oe1xuXHRcdFx0XHRcdFx0XHQvLyBUT0RPXHVGRjFBXHU2NzA5XHU1RkM1XHU4OTgxXHU3NTI4XHU3Njg0XHU2MEM1XHU1MUI1XHU0RTBCXHVGRjBDXHU2NjJGXHU1NDI2XHU5NzAwXHU4OTgxXHU0RjIwXHU1MTY1IHZhcmlhYmxlc1x1RkYwQ1x1NTNFRlx1ODBGRFx1NEYxQVx1OTAyMFx1NjIxMFx1OTFDRFx1NTkwRFx1NUYxNVx1NzUyOFxuXHRcdFx0XHRcdFx0XHR2YXJpYWJsZXM6IHsgLi4udjNUb2tlbiB9XG5cdFx0XHRcdFx0XHR9KVxuXHRcdFx0XHRcdF0sXG5cdFx0XHRcdFx0bW9kaWZ5VmFyczogdjNUb2tlblxuXHRcdFx0XHR9XG5cdFx0XHR9XG5cdFx0fSxcblx0XHRvcHRpbWl6ZURlcHM6IHt9XG5cdH1cbn0pXG4iXSwKICAibWFwcGluZ3MiOiAiO0FBVUEsU0FBUyxlQUFlO0FBQ3hCLFNBQVMsY0FBYyxlQUFlO0FBQ3RDLE9BQU8sU0FBUztBQUNoQixPQUFPLGdCQUFnQjtBQUN2QixPQUFPLFlBQVk7QUFDbkIsT0FBTyxnQkFBZ0I7QUFDdkIsT0FBTyxvQkFBb0I7QUFDM0IsU0FBUyxrQkFBa0I7QUFDM0IsT0FBTyw0QkFBNEI7QUFDbkMsT0FBTyxxQkFBcUI7QUFHNUIsU0FBUyxhQUFhO0FBQ3RCLE9BQU8sd0JBQXdCO0FBQy9CLE9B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
