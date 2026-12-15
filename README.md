# Delphine Game

Quatre jeux gratuits et libres dans une même application : **Les tubes** (tri de liquides colorés), **La bille** (course en penchant le téléphone), **La course de l'incroyable** (régate à la voile) et **L'atelier des réglages** (apprendre à régler un voilier).

## Les tubes
- Touchez un tube : sa couleur du dessus part dans le circuit.
- Le liquide entre dans le premier tube disponible (vide ou de même couleur sur le dessus).
- Le circuit contient 7 doses au maximum (puis 6, puis 5 aux niveaux élevés), et plus il est rempli, plus le liquide ralentit.
- 4 doses identiques complètent un tube. Complétez-les tous.
- Au fil des niveaux : couleurs cachées, tubes à couleur imposée, tubes de 3 et 5 doses.
- Ne secouez pas le téléphone trop fort : les tubes sont en verre.

## La bille
- Penchez le téléphone (ou glissez le doigt) pour faire rouler la bille. Deux tours par course.
- Vue du dessus avec tout le plateau, ou vue derrière la bille (bouton « Vue »).
- Cinq circuits, dont Le Plateau et La Lagune, des trous, des sauts et des bonus. Chacun choisit sa couleur. Seul contre un robot, ou à deux.
- À deux : tapez le même mot de salon sur les deux téléphones. Le jeu passe par le serveur public `broker.emqx.io` : n'importe qui connaissant le mot peut voir le salon, utilisez un prénom seulement.

## La course de l'incroyable
- Régate en monocoque : réglez la grand-voile, le foc et le gouvernail.
- Vent venant d'en haut, irrégulier, avec des risées visibles sur l'eau. Vitesse affichée en nœuds.
- Encart avec les penons du foc et l’angle de gîte.
- Départ au compte à rebours, bouée au vent à laisser à bâbord, porte et arrivée ; 1 ou 2 tours.
- Règles de priorité simplifiées (10, 11, 12, 13, 18, 31) avec tours de pénalité.
- Seul contre deux robots, ou en ligne jusqu'à 6 avec le même mot de salon (même serveur public, mêmes précautions que ci-dessus).

## L'atelier des réglages
- Jeu pédagogique : un vent (force, direction) et un cap sont imposés. Réglez écoutes de GV et de foc, hale-bas, Cunningham, drisse, pataras, ris, bordure, chariots de foc et de GV, dérive, rappel de l'équipage et cap.
- Une petite caméra par réglage (penons, creux de la voile, cintrage du mât, plis…), vitesse, gîte et performance en direct.
- Commandes réalistes : barre à roue pour le cap, winchs à manivelle pour les écoutes et la drisse, bouts à tirer avec taquets coinceurs pour le reste, avec clic et vibration.
- Caméra toujours dans l’axe du vent, force du vent réglable (5 à 25 nœuds) et mise à jour automatique au lancement.
- Le bateau est vu de côté en 3D : voiles courbes, gîte, accélération, et le réglage choisi est entouré sur le bateau.
- Quand tout est bien réglé, le vent change. Un mode expert cache les aides.

## Jouer
Ouvrez `index.html` dans un navigateur, ou installez l'application Android.

## Mises à jour
L'application télécharge `index.html` depuis la branche `main`. Pour publier une version,
modifiez le fichier **et augmentez `const VERSION`**.

## Licence
MIT
