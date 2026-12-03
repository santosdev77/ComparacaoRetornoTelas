# Comparação de Retorno entre Telas (Android / Java)

**Nome:** Cauã Santos de Oliveira  
**Turma:** G101662

## Descrição
Aplicativo Android desenvolvido em Java com o objetivo de comparar duas abordagens de comunicação e retorno de dados entre Activities:

1. **Fluxo sem Launcher (`MainActivity` ↔ `SecondActivity`):** Envio de dados via `Intent` com `startActivity` e retorno criando uma nova instância da `MainActivity` com extras.
2. **Fluxo com Launcher (`MainActivity` ↔ `ThirdActivity`):** Uso de `ActivityResultLauncher` (`StartActivityForResult`) combinado com `setResult(RESULT_OK, intent)` e `finish()`, preservando o estado da tela anterior e tratando o cancelamento (`RESULT_CANCELED`).

## Tecnologias Utilizadas
* Java
* Android SDK (AppCompat, ActivityResultContracts)
* Layouts XML (`LinearLayout`)
