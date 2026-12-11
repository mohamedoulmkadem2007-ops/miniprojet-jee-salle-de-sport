<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="fr">
<head><meta charset="UTF-8"><meta name="viewport" content="width=device-width, initial-scale=1"><title>Abonnements | FightClub</title><link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css"></head>
<body><%@ include file="/WEB-INF/fragments/navigation.jspf" %>
<main class="container">
<section class="heading"><div><p class="eyebrow">GESTION DU CLUB</p><h1>Abonnements</h1><p class="intro">Chaque abonnement est lié à un adhérent.</p></div></section>
<c:if test="${not empty flashMessage}"><div class="notice ${flashType}"><c:out value="${flashMessage}"/></div></c:if>
<div class="layout ${sessionScope.utilisateur.role ne 'ADMIN' ? 'read-only' : ''}">
<c:if test="${sessionScope.utilisateur.role eq 'ADMIN'}">
<section class="card form-card"><h2><c:choose><c:when test="${not empty abonnementModifie}">Modifier l'abonnement</c:when><c:otherwise>Ajouter un abonnement</c:otherwise></c:choose></h2>
<form method="post" action="${pageContext.request.contextPath}/app/enregistrerAbonnement">
<input type="hidden" name="id" value="<c:out value='${abonnementModifie.id}'/>">
<label>Adhérent<select name="membreId" required><c:forEach var="m" items="${membres}"><option value="${m.id}"><c:out value="${m.prenom}"/> <c:out value="${m.nom}"/></option></c:forEach></select></label>
<label>Nom de l'abonnement<input type="text" name="type" required maxlength="60" value="<c:out value='${abonnementModifie.type}'/>" placeholder="Ex. Boxe + musculation"></label>
<label>Date de début<input type="date" name="dateDebut" required value="<c:out value='${abonnementModifie.dateDebut}'/>"></label>
<label>Date de fin<input type="date" name="dateFin" required value="<c:out value='${abonnementModifie.dateFin}'/>"></label>
<label>Prix (DH)<input type="number" name="prix" min="0" step="0.01" required value="<c:out value='${abonnementModifie.prix}'/>"></label>
<button class="button primary full" type="submit">Enregistrer</button></form></section>
</c:if>
<section class="card list-card"><div class="list-heading"><h2>Liste des abonnements</h2></div><div class="table-wrap"><table><thead><tr><th>Adhérent</th><th>Formule</th><th>Début</th><th>Fin</th><th>Prix</th><c:if test="${sessionScope.utilisateur.role eq 'ADMIN'}"><th>Actions</th></c:if></tr></thead><tbody>
<c:forEach var="a" items="${abonnements}"><tr><td><c:out value="${a.nomMembre}"/></td><td><c:out value="${a.type}"/></td><td><c:out value="${a.dateDebut}"/></td><td><c:out value="${a.dateFin}"/></td><td><c:out value="${a.prix}"/> DH</td><c:if test="${sessionScope.utilisateur.role eq 'ADMIN'}"><td class="actions"><a href="${pageContext.request.contextPath}/app/abonnements?edit=${a.id}">Modifier</a><form method="post" action="${pageContext.request.contextPath}/app/supprimerAbonnement" onsubmit="return confirm('Supprimer cet abonnement ?');"><input type="hidden" name="id" value="${a.id}"><button class="delete" type="submit">Supprimer</button></form></td></c:if></tr></c:forEach>
<c:if test="${empty abonnements}"><tr><td colspan="6" class="empty">Aucun abonnement.</td></tr></c:if></tbody></table></div></section>
</div></main><%@ include file="/WEB-INF/fragments/pied.jspf" %></body></html>
