<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="fr">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>FightClub | Bouge. Progresse. Recommence.</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body class="welcome-page">
  <header class="topbar">
    <a class="brand" href="${pageContext.request.contextPath}/"><span class="logo">F</span> FightClub</a>
    <span class="top-note">Le sport, à ton rythme</span>
  </header>
  <main class="welcome">
    <section class="welcome-copy">
      <p class="eyebrow">TON CLUB · TON ÉNERGIE</p>
      <h1>Plus fort<br><span>chaque jour.</span></h1>
      <p class="welcome-text">Un pas après l’autre, chaque entraînement te rapproche de tes objectifs. On commence ensemble ?</p>
      <a class="button welcome-button" href="${pageContext.request.contextPath}/app/connexion">Se connecter <span aria-hidden="true">→</span></a>
      <p class="welcome-foot">Entraîne-toi. Progresse. Sois fier de toi.</p>
    </section>
    <aside class="welcome-art" aria-label="Slogan du club">
      <div class="ring ring-one"></div><div class="ring ring-two"></div>
      <div class="art-content"><p>FIGHT FOR</p><strong>YOUR<br>BEST.</strong><span>La meilleure version de toi commence aujourd’hui.</span></div>
      <div class="art-mark">F</div>
    </aside>
  </main>
</body>
</html>
