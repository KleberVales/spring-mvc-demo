```mermaid
flowchart TD
    A[Usuário faz requisição HTTP] --> B[Spring Boot inicializa a aplicação]
    B --> C[DispatcherServlet recebe a requisição]
    C --> D[Controller mapeia o endpoint]
    D --> E[Service processa a lógica de negócio]
    E --> F[Retorna lista de produtos em memória]
    F --> G[Controller retorna resposta HTTP]
    G --> H[Usuário recebe JSON como resposta]
