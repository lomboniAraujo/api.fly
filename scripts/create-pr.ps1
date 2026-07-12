<#
Script: create-pr.ps1
Cria uma branch, envia para origin e abre um PR usando GitHub CLI (`gh`).
#>
$branch = 'feature/netlify-deploy'
git checkout -b $branch
git add .
try {
    git commit -m "chore: add Netlify deploy config, CI workflow, README badges and assets" | Out-Null
} catch {
    Write-Host "Nenhuma alteração para commitar ou commit já realizado."
}
git push -u origin $branch

if (Get-Command gh -ErrorAction SilentlyContinue) {
    gh pr create --base main --head $branch --title "chore: Netlify deploy + CI" --body-file PR_DESCRIPTION.md
    Write-Host "PR criada com sucesso. Revise e preencha os secrets no GitHub."
} else {
    Write-Host "GitHub CLI (gh) não encontrado. Instale-o e execute:"
    Write-Host "  gh pr create --base main --head $branch --title 'chore: Netlify deploy + CI' --body-file PR_DESCRIPTION.md"
}
