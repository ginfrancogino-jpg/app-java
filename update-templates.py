#!/usr/bin/env python3
"""
Script per aggiornare i template HTML con la nuova struttura sidebar unificata
"""

# Template base con sidebar
TEMPLATE_BASE = '''<!DOCTYPE html>
<html xmlns:th="http://www.thymeleaf.org" lang="it">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>{title} - TintMe</title>
    <link rel="stylesheet" th:href="@{{/css/tintme-global.css}}">
    <style>
        .dashboard-layout {{
            display: grid;
            grid-template-columns: 280px 1fr;
            min-height: 100vh;
        }}

        .sidebar {{
            background: var(--bg-dark-secondary);
            border-right: 1px solid var(--glass-border);
            padding: var(--space-xl);
            display: flex;
            flex-direction: column;
            gap: var(--space-lg);
            position: sticky;
            top: 0;
            height: 100vh;
            overflow-y: auto;
        }}

        .main-content {{
            padding: var(--space-xl);
            max-width: 1400px;
        }}

        .theme-toggle {{
            position: fixed;
            top: var(--space-xl);
            right: var(--space-xl);
            width: 48px;
            height: 48px;
            border-radius: var(--radius-full);
            background: var(--glass-bg);
            border: 1px solid var(--glass-border);
            display: flex;
            align-items: center;
            justify-content: center;
            cursor: pointer;
            z-index: 100;
        }}

        {extra_css}
    </style>
</head>
<body>
    <div class="animated-bg"></div>

    <div class="theme-toggle" onclick="toggleTheme()">
        <span id="themeIcon">🌙</span>
    </div>

    <div class="dashboard-layout">
        <div th:replace="fragments/sidebar :: sidebar('{page_id}')"></div>

        <main class="main-content">
{content}
        </main>
    </div>

    <script>
        function toggleTheme() {{
            document.body.classList.toggle('light-theme');
            const icon = document.getElementById('themeIcon');
            icon.textContent = document.body.classList.contains('light-theme') ? '☀️' : '🌙';
        }}
    </script>
{extra_scripts}
</body>
</html>
'''

# Configurazione pagine
PAGES = {
    'tintme-widgets.html': {
        'title': 'Widget & Quiz',
        'page_id': 'widgets',
        'header': '<h1 style="margin-bottom: var(--space-xl);">🎮 Widget & Quiz</h1>'
    },
    'tintme-leaderboard.html': {
        'title': 'Classifica',
        'page_id': 'leaderboard',
        'header': '<h1 style="margin-bottom: var(--space-xl);">🏆 Classifica</h1>'
    },
    'tintme-challenges.html': {
        'title': 'Sfide',
        'page_id': 'challenges',
        'header': '<h1 style="margin-bottom: var(--space-xl);">🎯 Sfide & Gratitudine</h1>'
    },
    'tintme-color-profile.html': {
        'title': 'Il Mio Colore',
        'page_id': 'color-profile',
        'header': '<h1 style="margin-bottom: var(--space-xl);">🎨 Il Mio Colore</h1>'
    },
    'tintme-kindness-wall.html': {
        'title': 'Muro Gentilezza',
        'page_id': 'kindness',
        'header': '<h1 style="margin-bottom: var(--space-xl);">💌 Muro della Gentilezza</h1>'
    },
    'tintme-vulnerability.html': {
        'title': 'Spazio Autentico',
        'page_id': 'vulnerability',
        'header': '<h1 style="margin-bottom: var(--space-xl);">🎭 Spazio Autentico</h1>'
    },
    'tintme-creative-studio.html': {
        'title': 'Studio Creativo',
        'page_id': 'creative',
        'header': '<h1 style="margin-bottom: var(--space-xl);">🎬 Studio Creativo</h1>'
    }
}

print("✅ Script creato. Esegui manualmente l'aggiornamento dei template.")
print("I file di backup sono già stati creati con suffisso -old.html")
