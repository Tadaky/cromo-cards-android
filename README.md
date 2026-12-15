# Cromo Cards Android — protótipo (Não oficial)

<p align="center">
  <img src="store-assets/cromo-cards-icon-512.png" alt="Ícone do Cromo Cards" width="180">
</p>

Cliente Android open source para acessar o Cromo Cards sem recriar o site.

## Baixar e instalar

A forma mais fácil é baixar o APK pronto na página de **Releases**:

**[Baixar a versão mais recente](https://github.com/Tadaky/cromo-cards-android/releases/latest)**

Na página da release, baixe o arquivo `.apk` em **Assets** e abra-o no celular. O Android pode pedir autorização para instalar aplicativos baixados fora da Play Store.

Também é possível baixar o código-fonte em **Code → Download ZIP**.

## Escopo

- Aplicativo Android nativo com uma `WebView` própria.
- Abre `https://cromo.cards/inicio`.
- JavaScript, armazenamento DOM e cookies persistentes habilitados.
- O botão voltar navega dentro do site antes de fechar o app.
- Perfil automático de compatibilidade ou desempenho conforme o aparelho.

## Compilar

Use `Compilar Cromo Cards.bat` ou abra no Android Studio. A instalação portátil fica em `C:\CartinhaAndroidTools`.

A cada atualização, a versão do app aumenta, a pasta de build anterior é apagada e um novo APK é compilado. O código-fonte e o APK correspondente são publicados juntos na nova Release do GitHub.

## Login e uso

Faça o login diretamente no aparelho. Nenhuma senha, cookie ou token deve ser colocado no projeto.

## Observação

Este cliente apenas encapsula o site remoto; o conteúdo, a conta e a lógica continuam no serviço Cromo Cards. Verifique os termos do site antes de distribuir publicamente o APK.
