# TechMarket - Projeto Integrado (Faculdade)

Conteúdo:
- Step 1: documento explicando diferença entre escalonamento vertical e horizontal e proposta de arquitetura.
- Step 2: API REST em Spring Boot para transferências (validação de saldo, registro, código único).
- Step 3: Frontend responsivo (extrato) para mobile, destaque transações > R$5.000.
- Step 4: Procedure MySQL para calcular saldo e listar últimas 10 transações com filtro por período.
- Step 5: Validações JS (CPF, data nascimento, telefone).

## Como rodar (backend)
1. Configure `application.properties` com dados do seu MySQL.
2. `mvn clean package`
3. `java -jar target/techmarket-0.0.1-SNAPSHOT.jar`

## Como testar (frontend)
- Abra `frontend/extrato/index.html` no navegador (pode usar live-server).
- Abra `frontend/form-validations/cadastro.html` para testar validações.

## Git (criar repo e subir)
```bash
git init
git add .
git commit -m "Projeto Integrado TechMarket - entrega"
# crie repositório no GitHub e depois:
git remote add origin git@github.com:SEU_USUARIO/techmarket-projeto-integrado.git
git branch -M main
git push -u origin main