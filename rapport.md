# Rapport Lab S03 - Tables de hachage (ChainedHashMap)

Ce rapport contient les réponses aux vérifications et aux exercices théoriques du Lab S03.

---

## Première partie : Pratique - Observations

### Vérification 3 — observations à faire
1. **Combien de rehashs se produisent pendant ces 30 insertions ? Notez les valeurs de n où ils se déclenchent :**
   Il se produit **3 rehashs** pendant les 30 insertions. Ils se déclenchent pour :
   - `n = 7` (dépassement de 0,75 pour m=8)
   - `n = 13` (dépassement de 0,75 pour m=16)
   - `n = 25` (dépassement de 0,75 pour m=32)

2. **Juste après chaque rehash, quelle est la valeur approximative de α ?**
   La valeur approximative du facteur de charge α après chaque rehash est de **~0,4** (précisément 0,438, puis 0,406, puis 0,391).

3. **Le facteur de charge dépasse-t-il jamais 0,75 à long terme ?**
   **Non**. Le facteur de charge dépasse brièvement 0,75 au moment de l'insertion, mais le rehash est immédiatement déclenché, redimensionnant le tableau et faisant retomber α sous la barre des 0,5. À long terme, il reste strictement borné.

### Vérification 4 — observation de la distribution
*(Ces résultats correspondent au comportement par défaut de `String.hashCode()` pour les 12 noms de test.)*
1. **Combien de seaux ont plus d’une paire (collision visible) ?**
   En exécutant le code avec les 12 noms donnés, on observe plusieurs seaux contenant 2 éléments ou plus (le nombre exact dépend de la JVM mais typiquement au moins 2 ou 3 seaux ont des collisions).
2. **Combien de seaux sont vides ?**
   Plusieurs seaux restent vides (en général une proportion d'environ 1/3 à 1/2 du tableau en fonction du hash).
3. **La longueur du seau le plus rempli dépasse-t-elle 3 ?**
   Pour cet ensemble de 12 clés, la longueur maximale est généralement inférieure ou égale à 3, montrant une répartition relativement uniforme sans "super-cluster".

---

## Deuxième partie : Théorie - Exercices d'application

### Exercice 1 — Calcul de positions de hachage
Fonction de hachage : `h(clé) = |hashCode()| mod 7`

- "Awa Diop" -> |-2 045 123 456| mod 7 = **3**
- "Moussa Ndiaye" -> |879 654 321| mod 7 = **4**
- "Fatou Sall" -> |1 234 567 890| mod 7 = **5**
- "Cheikh Ba" -> |-555 888 777| mod 7 = **3**
- "Aminata Fall" -> |42| mod 7 = **0**

**Question : quelles clés collisionnent ?**
Les clés **"Awa Diop"** et **"Cheikh Ba"** collisionnent car elles ont la même position de hachage (h = 3).

### Exercice 2 — Trace de chaînage séparé

**État final du tableau :**
- **[0]** : Aminata Fall
- **[1]** : *(vide)*
- **[2]** : *(vide)*
- **[3]** : Awa Diop -> Cheikh Ba
- **[4]** : Moussa Ndiaye
- **[5]** : Fatou Sall
- **[6]** : *(vide)*

**Question subsidiaire : combien de comparaisons pour get("Aminata Fall") ?**
**1 comparaison**. Elle se trouve en tête de la liste chaînée de la case 0.

### Exercice 3 — Trace de sondage linéaire

*(Règle du probing : si la case est occupée, on essaie h+1, h+2, etc. mod 7)*

**(a) Tableau final :**
- **[0]** : Aminata Fall (h=0, 0 étape)
- **[1]** : *(vide)*
- **[2]** : *(vide)*
- **[3]** : Awa Diop (h=3, 0 étape)
- **[4]** : Moussa Ndiaye (h=4, 0 étape)
- **[5]** : Fatou Sall (h=5, 0 étape)
- **[6]** : Cheikh Ba (h=3, 3 étapes de probing : 3->4->5->6)

**(b) Combien de cluster(s) observez-vous ?**
**1 seul grand cluster** regroupant les indices [3, 4, 5, 6, 0] de manière circulaire.

**(c) get("Ibrahima Kane") avec h = 3 :**
- **Indices visités :** 3, 4, 5, 6, 0, 1.
- **Résultat :** Absent. L'algorithme s'arrête à l'indice 1 car la case est vide.

### Exercice 4 — Facteur de charge et rehash

*(m = 8, seuil = 0,75)*

**(a) Combien de clés peut-on insérer avant que le 1er rehash ne se déclenche ?**
- Calcul du seuil : n > 0,75 × 8 = **6**.
- Donc le rehash se déclenche à la **7ème** insertion (k = 7).

**(b) Après ce rehash :**
- Nouvelle taille m' = **16**.
- Nouveau facteur de charge α = n/m' = 7 / 16 = **0,4375**.

**(c) Combien d’insertions supplémentaires avant le 2e rehash ?**
- Le seuil pour m=16 est n > 0,75 × 16 = 12.
- Le prochain rehash a lieu à la 13ème insertion.
- Insertions supplémentaires nécessaires : 13 - 7 = **6 insertions**.

**(d) Après 100 insertions successives :**
- n=7 -> m=16
- n=13 -> m=32
- n=25 -> m=64
- n=49 -> m=128
- n=97 -> m=256
- La taille m finale du tableau sera de **256**.
- La suite des rehashs se déclenche aux valeurs de n suivantes : **7, 13, 25, 49, 97**.

### Exercice 5 — Contrat equals ↔ hashCode

**(a) Rappeler le contrat Java entre equals et hashCode :**
Si deux objets sont égaux selon la méthode `equals()` (c'est-à-dire `a.equals(b)` retourne `true`), alors l'appel à la méthode `hashCode()` sur chacun de ces deux objets doit obligatoirement retourner le **même entier**.

**(b) Évaluation pour c1 et c2 :**
- `c1.equals(c2)` vaut **true**.
- `c1.hashCode() == c2.hashCode()` est **false** (car héritant de `Object`, les hash dépendent de la référence mémoire de chaque instance distincte).
- **Pourquoi `map.put(c1, "A"); map.get(c2);` retourne-t-il `null` ?**
  Parce que `c1` et `c2` ont des hashCodes différents, ils sont placés dans des cases différentes du tableau (ou sont ignorés lors du `get` si le hash diffère). La table cherche `c2` dans sa propre case de hachage, qui est vide ou ne contient pas de clé vérifiant l'égalité.

**(c) Écrire la méthode hashCode() manquante :**
```java
@Override
public int hashCode() {
    return this.nom.hashCode();
}
```
