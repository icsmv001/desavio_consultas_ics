este visa atender minimamente a atividade abaixo, do curso Formação Desenvolvedor Moderno 
Módulo: Back end 
Capítulo: JPA, consultas SQL e JPQL 
 
https://devsuperior.com.br 
 
DESAFIO: Consulta vendas  
Forma de entrega: link do projeto no seu Github 
 
Você deverá forkar o projeto abaixo e implementar as consultas como se pede a seguir. 
 
https://github.com/devsuperior/desafio-consulta-vendas 
ATENÇÃO: não é para enviar pull request! 
 
Trata-se de um sistema de vendas (Sale) e vendedores (Seller). Cada venda está para um vendedor, e um 
vendedor pode ter várias vendas. 
 
 
 
Você deverá implementar as seguintes consultas (ambas deverão estar corretas): 
 
Relatório de vendas 
 
1. [IN] O usuário informa, opcionalmente, data inicial, data final e um trecho do nome do vendedor. 
2. [OUT] O sistema informa uma listagem paginada contendo id, data, quantia vendida e nome do 
vendedor, das vendas que se enquadrem nos dados informados. 
 
Informações complementares: 
 Se a data final não for informada, considerar a data atual do sistema. Para instanciar a data atual, 
utilize o comando: 
LocalDate today = LocalDate.ofInstant(Instant.now(), ZoneId.systemDefault()); 
 
 Se a data inicial não for informada, considerar a data de 1 ano antes da data final. Para instanciar 
uma data com um ano a menos, use a função minusYears: 
LocalDate result = minhaData.minusYears(1L); 
 
 Se o nome não for informado, considerar o texto vazio. 
 
 Dica: receba todos os dados como String no controller, e faça os tratamentos das datas acima, 
instanciando os objetos LocalDate, no service. 
 
 
 
Sumário de vendas por vendedor 
 
1. [IN] O usuário informa, opcionalmente, data inicial, data final. 
2. [OUT] O sistema informa uma listagem contendo nome do vendedor e soma de vendas deste vendedor 
no período informado. 
 
Informações complementares: 
 As mesmas do caso de uso Relatório de vendas 
 
 
Como o trabalho será corrigido? 
1) Importação do projeto 
O professor deverá ser capaz de fazer um simples clone do projeto Github, e importar e executar o mesmo na 
IDE sem necessidade de qualquer configuração especial diferente daquelas das aulas. 
2) Testes manuais no Postman 
O professor já terá preparado em seu computador as seguintes requisições (link da collection Postman 
abaixo). Todas elas deverão funcionar corretamente: 
 
https://www.getpostman.com/collections/dea7904f994cb87c3d12 
2.1) Sumário de vendas por vendedor (teste 1) 
GET /sales/summary?minDate=2022-01-01&maxDate=2022-06-30 
 
Deverá retornar o sumário de vendas por vendedor no período informado: 

2.2) Sumário de vendas por vendedor (teste 2) 
GET /sales/summary 
 
Deverá retornar o sumário de vendas por vendedor dos últimos 12 meses. 
2.3) Relatório de vendas (teste 1) 
GET /sales/report 
 
Deverá retornar o relatório de vendas dos últimos 12 meses. 
2.4) Relatório de vendas (teste 2) 
GET /sales/report?minDate=2022-05-01&maxDate=2022-05-31&name=odinson 
