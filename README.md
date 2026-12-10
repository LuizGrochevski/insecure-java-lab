# insecure-java-lab 🧪⚠️

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Purpose](https://img.shields.io/badge/Purpose-Vulnerable%20by%20Design-red?style=for-the-badge)
![License](https://img.shields.io/badge/License-Educational-orange?style=for-the-badge)

Coleção de código Java **deliberadamente vulnerável**, usada como alvo de teste em tempo real para o **[javasast-rs](https://github.com/LuizGrochevski/javasast-rs)** (e qualquer outra ferramenta SAST que você queira validar contra padrões conhecidos do OWASP Top 10).

## ⚠️ Aviso importante

**Todo o código aqui é inseguro de propósito.** Senhas, API keys e tokens neste repositório são **fictícios** — nunca foram credenciais reais, nunca deram acesso a nada. Não copie esses padrões para código de produção; é exatamente o oposto do que se espera.

Se o GitHub Secret Scanning ou qualquer outra ferramenta automatizada sinalizar "segredos" aqui, é o comportamento esperado — inclusive serve como demonstração de que esse tipo de scanner funciona.

## 📂 O que tem aqui

| Arquivo | Cobre |
|---|---|
| `VulnerableCode.java` | SQL injection, hardcoded secrets (com uma linha suprimida via `// javasast-ignore` como exemplo), insecure deserialization, weak crypto, path traversal, CORS permissivo, command injection, insecure random, log de dado sensível, SSRF |
| `TrustAllTls.java` | HostnameVerifier e TrustManager que aceitam qualquer certificado (TLS verification desabilitada) |
| `NewBug.java` | Usado para demonstrar o **modo baseline** do javasast-rs — simula uma vulnerabilidade "nova" adicionada depois de um baseline já salvo |

Cada padrão mapeia para uma categoria do OWASP Top 10 — os detalhes de qual regra cobre o quê estão documentados no README do [javasast-rs](https://github.com/LuizGrochevski/javasast-rs#-regras-de-detecção).

## 🚀 Uso

Com o [javasast-rs](https://github.com/LuizGrochevski/javasast-rs) compilado:

```bash
git clone https://github.com/LuizGrochevski/insecure-java-lab.git
javasast-rs --path insecure-java-lab
```

Deve retornar 25 findings cobrindo as 12 regras do javasast-rs.

## 🔁 CI + GitHub Code Scanning

A cada push, o workflow [`javasast.yml`](.github/workflows/javasast.yml) compila o javasast-rs, escaneia este repositório e envia o relatório **SARIF 2.1.0** para o GitHub Code Scanning. Os findings aparecem como alertas na aba **Security → Code scanning**, apontando arquivo e linha de cada vulnerabilidade.

## 🎯 Objetivo

Servir como:
- Alvo de regressão sempre que uma regra nova é adicionada ao javasast-rs
- Demonstração viva nos READMEs das ferramentas (link direto pro código que gerou o output de exemplo)
- Referência de padrões inseguros pra quem está aprendendo AppSec — cada arquivo mostra o "antes"; o [reference-secure-api](https://github.com/LuizGrochevski) (em construção) mostrará o "depois"

## 👨‍💻 Autor

**Luiz Felipe Grochevski** — [LinkedIn](https://www.linkedin.com/in/luiz-felipe-grochevski) | [GitHub](https://github.com/LuizGrochevski)

