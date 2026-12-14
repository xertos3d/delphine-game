# Delphine Game

Deux jeux gratuits et libres dans une même application : **Les tubes** (tri de liquides colorés) et **La bille** (course en penchant le téléphone).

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

## Jouer
Ouvrez `index.html` dans un navigateur, ou installez l'application Android.

## Mises à jour
L'application télécharge `index.html` depuis la branche `main`. Pour publier une version,
modifiez le fichier **et augmentez `const VERSION`**.

## Licence
MIT
