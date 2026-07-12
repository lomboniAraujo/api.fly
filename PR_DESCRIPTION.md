# PR: Netlify deploy + CI

Este PR adiciona a configuração necessária para deploy automático no Netlify, um workflow de CI básico e atualiza o `README.md` com badges e um preview.

O que está incluído:

- `netlify.toml` — configuração de build/publish
- `.github/workflows/deploy-netlify.yml` — workflow para build e deploy no Netlify via GitHub Actions
- `.github/workflows/ci.yml` — workflow básico de CI
- `assets/screenshot.svg` — preview mockup para README
- Atualizações em `README.md` com instruções e badges

Passos finais necessários (preencher secrets):

1. No GitHub (repositório): `Settings > Secrets and variables > Actions` adicione:
   - `NETLIFY_AUTH_TOKEN` — token de deploy do Netlify (pode ser gerado em User settings > Applications > Personal access tokens no Netlify)
   - `NETLIFY_SITE_ID` — ID do site Netlify (encontrado na página Site settings > Site information)

2. Atualize o badge Netlify em `README.md` substituindo `YOUR_NETLIFY_BADGE_ID` e `YOUR_NETLIFY_SITE` pelos valores reais fornecidos pelo Netlify.

3. Confirme e mescle o PR. O workflow `deploy-netlify.yml` usará os secrets para publicar automaticamente.

Observações:

- Se preferir usar Vercel ou outro provedor, faça o ajuste no workflow de deploy.
- Caso não queira expôr secrets, conecte o repositório diretamente pelo painel Netlify (Import from Git) e configure build command e publish directory.
