#!/usr/bin/env bash
set -euo pipefail

# Script: create-pr.sh
# Cria uma branch, envia para origin e abre um PR usando GitHub CLI (`gh`).

BRANCH="feature/netlify-deploy"
git checkout -b "$BRANCH"
git add .
git commit -m "chore: add Netlify deploy config, CI workflow, README badges and assets" || true
git push -u origin "$BRANCH"

if command -v gh >/dev/null 2>&1; then
  gh pr create --base main --head "$BRANCH" --title "chore: Netlify deploy + CI" --body-file PR_DESCRIPTION.md
  echo "PR criada com sucesso. Revise e preencha os secrets no GitHub."
else
  echo "GitHub CLI (gh) não encontrado. Instale-o e execute:" 
  echo "  gh pr create --base main --head $BRANCH --title 'chore: Netlify deploy + CI' --body-file PR_DESCRIPTION.md"
fi
