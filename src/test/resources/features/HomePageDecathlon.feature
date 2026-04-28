#Proservice

Feature: verif menu page
Scenario: accéder a chaque menu de la page accueil
Given utilisateur est sur Homepage
When  utilisateur clique sur lenu "Enfants" et sous menu "Chaussettes"
Then utilisateur est sur la page "Chaussettesservice"