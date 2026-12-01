# ATIVIDADE 24 - Lombok e Log

## Evidência 1 - Código enxugado

```text
 pom.xml                                            | 19 +++++++
 .../ManejoCaatingueiroApplication.java             |  3 ++
 .../controller/ApiController.java                  | 23 +--------
 .../controller/ApiExceptionHandler.java            |  8 ++-
 .../infrastructure/persistence/JdbcAlertaRepository.java | 13 +++-
 .../infrastructure/persistence/JdbcUsuarioRepository.java | 17 +++-
 .../model/AlertaClimatico.java                     | 39 ++---
 .../model/Usuario.java                             | 59 +++---
 .../service/*.java                                 | 84 ++---
 src/main/resources/application.properties          |  2 +
 21 files changed, 146 insertions(+), 145 deletions(-)
```

O projeto não contém classes JPA com `@Entity`; as entidades/persistidos de domínio ficam em `src/main/java/com/manejocaatingueiro/model`. Lombok foi aplicado em `Usuario` e `AlertaClimatico`, sem `@Data`.

## Evidência 2 - Suíte intacta

```text
Tests run: 14, Failures: 0, Errors: 0, Skipped: 0
BUILD SUCCESS
```

Nenhum arquivo em `src/test/` foi alterado.

## Evidência 3 - Sistema sem ruído de console

Aplicação iniciada na porta 3000 e endpoint verificado:

```text
GET http://localhost:3000/api/v1/health
{"java":"Spring Boot","modoOperacao":"H2_PERSISTENTE","status":"OK"}
```

O projeto usa `@Slf4j`, `@RequiredArgsConstructor` e Lombok. Os níveis usados estão em:

- DEBUG: início do registro de usuário.
- INFO: autenticação e cadastro.
- WARN: usuário inexistente e credenciais inválidas.
- ERROR: exceções não tratadas no `ApiExceptionHandler`.

Nenhum log imprime senha ou hash de senha.

## Respostas

- Quantas linhas você apagou? 145 linhas no diff final desta atividade.
- A senha aparece em algum lugar do log? Não.
