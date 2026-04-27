import 'package:flutter/material.dart';
import 'package:flutter_test/flutter_test.dart';
import 'package:login/main.dart'; // Mude para o nome do seu projeto se não for app_login

void main() {
  testWidgets('Verifica se a tela de login carrega', (WidgetTester tester) async {
    // Constrói o nosso aplicativo de Login
    await tester.pumpWidget(MaterialApp(home: LoginScreen()));

    // Verifica se os campos de texto existem na tela
    expect(find.text('E-mail'), findsOneWidget);
    expect(find.text('Senha'), findsOneWidget);
    expect(find.text('Entrar'), findsOneWidget);
  });
}