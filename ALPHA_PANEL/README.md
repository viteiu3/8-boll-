# ALPHA PANEL (Android)

Aplicativo Android independente para registrar configurações, organizar referências de HUD e praticar precisão em um mini-treino.

## O que vem no projeto
- Interface escura com detalhes vermelhos.
- Abas Início, Mira, HUD e Perfis.
- Ajustes locais de sensibilidade e DPI de referência.
- Prévia ilustrativa de botão de HUD.
- Mini-treino de toque em alvo.
- Simulador ilustrativo de bilhar 8-ball com linha de mira, ângulo, força e nível do taco.
- Preferências persistidas no aparelho.

**Importante:** o app não se conecta ao Free Fire, não altera sua memória, não injeta código e não automatiza ações no jogo. Os ajustes são referências para configuração manual.

## Como gerar o APK
1. Instale o Android Studio (versão recente) e o Android SDK.
2. Extraia a pasta `ALPHA_PANEL`.
3. No Android Studio, escolha **Open** e selecione a pasta `ALPHA_PANEL`.
4. Aguarde a sincronização do Gradle.
5. Selecione **Build > Build Bundle(s) / APK(s) > Build APK(s)**.
6. O APK de debug será criado em `app/build/outputs/apk/debug/app-debug.apk`.

## Requisitos
- Android Studio com JDK 17.
- Android SDK Platform 35.
- Gradle será baixado automaticamente pelo Android Studio na primeira sincronização.

## Personalização
- Nome exibido: `app/src/main/AndroidManifest.xml`.
- Identificador: `applicationId` em `app/build.gradle.kts`.
- Cores e layout: `MainActivity.kt`.
