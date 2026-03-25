grammar first;

prog:   (stat|func_def)* EOF ;

func_def: name=ID '(' (par +=ID (',' par+=ID)*)? ')' body=block;

func_call: name=ID '(' (arg +=expr (',' arg += expr)*)? ')';

stat: expr #expr_stat
    | IF_kw '(' cond=expr ')' then=block  ('else' else=block)? #if_stat
    | '>' expr #print_stat
    | 'int' ID #decl_stat
    | RETURN expr #return_stat
    ;

block : stat #block_single
    | '{' block* '}' #block_real
    ;

expr:
        l=expr op=(MUL|DIV) r=expr #binOp
    |	l=expr op=(ADD|SUB) r=expr #binOp
    |   func_call #fun_call_expr
    |	'(' expr ')' #pars
    |	INT #int_tok
    |   ID #id_tok
    | <assoc=right> ID '=' expr # assign
    ;

RETURN : 'return' ;

IF_kw : 'if' ;

DIV : '/' ;

MUL : '*' ;

SUB : '-' ;

ADD : '+' ;

//NEWLINE : [\r\n]+ -> skip;
NEWLINE : [\r\n]+ -> channel(HIDDEN);

//WS : [ \t]+ -> skip ;
WS : [ \t]+ -> channel(HIDDEN) ;

INT     : [0-9]+ ;

//PRINT: 'print';
ID : [a-zA-Z_][a-zA-Z0-9_]* ;

COMMENT : '/*' .*? '*/' -> channel(HIDDEN) ;
LINE_COMMENT : '//' ~'\n'* '\n' -> channel(HIDDEN) ;