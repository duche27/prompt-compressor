# prompt-compressor

![Build](https://github.com/duche27/prompt-compressor/workflows/Build/badge.svg)
[![Version](https://img.shields.io/jetbrains/plugin/v/MARKETPLACE_ID.svg)](https://plugins.jetbrains.com/plugin/MARKETPLACE_ID)
[![Downloads](https://img.shields.io/jetbrains/plugin/d/MARKETPLACE_ID.svg)](https://plugins.jetbrains.com/plugin/MARKETPLACE_ID)

<!-- Plugin description -->

## Prompt Compressor for IntelliJ

**Write less. Say more. Spend fewer tokens.**

Prompt Compressor is an IntelliJ plugin that automatically optimizes your prompts in real time, reducing token usage while preserving meaning and intent.

### Why you might want it

- **Lower token usage** → fewer costs when talking to LLMs  
- **Clearer prompts** → better, more focused AI responses  
- **Faster iteration** → less time rewriting prompts by hand  

### What it does

When working with tools like ChatGPT, Cursor, or Copilot, verbose prompts quickly consume tokens.  
Prompt Compressor adds a live compression layer directly inside your IDE:

- ✂️ **Removes redundancy and filler**
- 🧠 **Preserves semantic meaning**
- ⚡ **Updates instantly as you type**
- 📉 **Shows real-time token savings**
- 📋 **Lets you copy the optimized prompt with a double-click**

### How it works

1. **Type or paste** your prompt into the prompt panel.  
2. The plugin **automatically compresses** it as you edit.  
3. **Review** the optimized version side by side.  
4. **Double-click** to copy the compressed prompt and use it in your AI tool.  

### Example

**Input**

> Can you please help me understand how I can improve the performance of this function because it seems a bit slow when processing large datasets?

**Output**

> How can I optimize this function for large dataset performance?

### Features

- 🔄 **Real-time prompt compression** (no extra buttons)
- 🎯 **Smart semantic reduction**
- 📊 **Token savings indicator**
- 🖱 **Double-click to copy**
- 🔔 **Native IntelliJ notifications**

### Built for

- Kotlin / Java developers  
- AI-heavy workflows inside the IDE  
- Prompt engineering and experimenters who care about cost and clarity  

### Future roadmap

- Aggressiveness levels  
- AI-powered compression  
- Direct LLM integration  
- Side-by-side diff view  

<!-- Plugin description end -->

## Installation

You can install the plugin in three ways:

### 1. Build from source

1. In IntelliJ, open the Gradle tool window.  
2. Run: `Tasks → intellij platform → buildPlugin`.  
3. A `.zip` file will be created under `build/distributions`.  
4. In your IDE, go to  
   `<kbd>Settings/Preferences</kbd> → <kbd>Plugins</kbd> → <kbd>⚙️</kbd> → <kbd>Install plugin from disk...</kbd>` and select the generated `.zip`.

### 2. From JetBrains Marketplace

Once published:

1. Open  
   `<kbd>Settings/Preferences</kbd> → <kbd>Plugins</kbd> → <kbd>Marketplace</kbd>`.  
2. Search for **"prompt-compressor"**.  
3. Click **Install**.

Alternatively, you can:

- Go to the plugin page on [JetBrains Marketplace](https://plugins.jetbrains.com/plugin/MARKETPLACE_ID).  
- Click **Install to ...** if your IDE is running, or download the `.zip` and install it from disk.

### 3. Download from GitHub releases

1. Download the latest `.zip` from the [GitHub releases page](https://github.com/duche27/prompt-compressor/releases/latest).  
2. In your IDE, go to  
   `<kbd>Settings/Preferences</kbd> → <kbd>Plugins</kbd> → <kbd>⚙️</kbd> → <kbd>Install plugin from disk...</kbd>` and select the downloaded file.

---

Plugin based on the [IntelliJ Platform Plugin Template][template].

[template]: https://github.com/JetBrains/intellij-platform-plugin-template
[docs:plugin-description]: https://plugins.jetbrains.com/docs/intellij/plugin-user-experience.html#plugin-description-and-presentation