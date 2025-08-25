insert into categoria (id, nome) values (1, 'Entradas');
insert into categoria (id, nome) values (2, 'Pratos');
insert into categoria (id, nome) values (3, 'Bebidas');

insert into produto (id, nome, descricao, preco, categoria_id, disponivel) values
    (1, 'Bruschetta', 'Pão com tomate e manjericão', 18.90, 1, true),
    (2, 'Spaghetti à Bolonhesa', 'Massa com molho de carne', 39.90, 2, true),
    (3, 'Lasanha de Frango', 'Molho branco', 42.50, 2, true),
    (4, 'Refrigerante Lata', '350 ml', 6.50, 3, true);

insert into mesa (id, numero, status) values
    (1, 1, 'LIVRE'),
    (2, 2, 'LIVRE'),
    (3, 3, 'LIVRE');
