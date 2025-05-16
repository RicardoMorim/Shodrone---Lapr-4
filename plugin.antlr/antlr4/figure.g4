grammar figure;

start: figure;

figure: 'figure ' ID ' { }';

ID: [0-9]+;
