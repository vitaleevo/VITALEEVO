# 08 — UX/UI e arquitectura de informação

Identidade proposta: verde profundo #176B4D, verde claro #E8F4ED, branco #FFFFFF, texto #17251E, acento âmbar #A96816. Design flat, limpo, sem excesso de gradientes; tipografia sans-serif legível; contraste AA verificado. Não criar logótipo definitivo sem aprovação. Mobile first, botões grandes, navegação por teclado, labels explícitas, foco visível, suporte a baixa conectividade.

## Páginas e rotas
Público: `/`, `/sobre`, `/como-funciona`, `/doar`, `/campanhas`, `/campanhas/[slug]`, `/solicitar-ajuda`, `/transparencia`, `/relatorios`, `/voluntariado`, `/parceiros`, `/contactos`, `/faq`, `/denuncias`, `/termos`, `/privacidade`, `/politica-donativos`.
Doador: `/conta`, `/conta/donativos`, `/conta/comprovativos`, `/conta/recorrencia`, `/conta/perfil`, `/conta/seguranca`, `/conta/notificacoes`.
Beneficiário: `/ajuda/pedidos`, `/ajuda/pedidos/[id]`, `/ajuda/pedidos/[id]/documentos`, `/ajuda/pedidos/[id]/recurso`.
Admin: `/admin`, `/admin/campanhas`, `/admin/casos`, `/admin/beneficiarios`, `/admin/fundos`, `/admin/orcamentos`, `/admin/despesas`, `/admin/desembolsos`, `/admin/reconciliacao`, `/admin/contabilidade`, `/admin/fornecedores`, `/admin/auditoria`, `/admin/risco`, `/admin/relatorios`, `/admin/utilizadores`, `/admin/configuracoes`, `/admin/denuncias`. P1: voluntários, parceiros, inventário e distribuição.

## Landing page
1. Header com marca ATENDE, navegação e CTA Doar 100 Kz.
2. Hero: “Pouco de cada um. Muito para quem precisa.” Texto curto, CTA Doar e Solicitar ajuda.
3. Como funciona: contribuir, reunir recursos, prestar assistência, publicar resultados.
4. Simulador (100 Kz default, pessoas e frequência; rótulo estimativa bruta).
5. Campanhas reais activas; se nenhuma, estado vazio honesto.
6. Áreas de intervenção e resultados reconciliados com data de corte.
7. Transparência, relatórios, parceiros autorizados, FAQ e rodapé institucional.

## Doação
Passo 1: montante (100, 200, 500, 1.000, outro), fundo e frequência disponível. Passo 2: método contratado, anonimato público, informação mínima necessária, termos e taxas. Passo 3: autorização no prestador; não recolher PIN. Passo 4: estado pendente/confirmado/falhado/expirado e comprovativo. Mostrar “pagamento em confirmação” quando aplicável. Sem pressionar o doador, sem recorrência pré-marcada, sem contadores falsos.

## Pedido de assistência
Formulário progressivo: tipo de apoio, identificação proporcional, contacto seguro, município, descrição e urgência, representação, documentos opcionais conforme caso, aviso de privacidade, protocolo. Não solicitar fotografia pública. Encaminhar emergência para serviços adequados. Permitir guardar rascunho seguro se autenticado, atendimento presencial e recuperação de protocolo sem revelar terceiros.

## Administração
Dashboard por função; filas com filtros, prioridade, responsável e SLA; páginas detalhe com timeline de transições e evidências protegidas; formulários com validação no cliente e servidor. Acções críticas: resumo de valor, fundo, destinatário mascarado, versão, justificação e confirmação explícita/MFA quando exigido. Não oferecer edição directa de saldo nem botão apagar transacção.

## Estados e acessibilidade
Cada página inclui loading, vazio, erro, acesso negado, sessão expirada, offline/conexão interrompida e sucesso verificável. Para operações financeiras, timeout não significa falha: informar “estado em verificação” e consultar antes de retry. Evitar dupla submissão sem depender de UI. Formulários com labels e mensagens associadas; feedback por texto além de cor. Dados de demonstração somente em ambiente não produtivo, claramente marcados. Testar 320, 375, 768, 1024 e 1440 px e navegação por teclado/leitor de ecrã.
