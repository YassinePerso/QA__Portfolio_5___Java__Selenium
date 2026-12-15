# S1-01 — Élément présent mais caché

Page : https://the-internet.herokuapp.com/dynamic_loading/1

## 1. Le piège

Le texte « Hello World! » est dans la page dès le départ, mais caché. Il n'apparaît que 5 secondes environ après le clic sur **Start**.

## 2. Le test naïf

`naive/s1/DynamicLoadingHiddenNaiveTest` : clic sur Start, puis lecture immédiate du texte.

```
org.opentest4j.AssertionFailedError:
expected: "Hello World!"
 but was: ""
```

Pas de `NoSuchElementException` : l'élément est trouvé, mais son texte est vide.

## 3. Mesure avant

**50 échecs sur 50** (Chrome, en local).

## 4. Analyse de la cause

Dans les DevTools, avant le clic :

```html
<div id="finish" style="display:none">
  <h4>Hello World!</h4>
</div>
```

Après le chargement, le JavaScript de la page retire `display:none`.
`getText()` ne renvoie que le texte **visible** : pendant le chargement, il renvoie donc `""`.

## 5. Fausses bonnes solutions

- `Thread.sleep(5000)` : ça passe sur un PC rapide et ça casse sur un serveur lent. Dans tous les cas, on attend trop longtemps.
- Attente implicite : elle attend seulement que l'élément **existe**. Or il existe déjà, donc elle ne sert à rien.
- `presenceOfElementLocated` : même problème, la condition est vraie tout de suite.

## 6. Solution retenue

`cases/s1_sync/DynamicLoadingHiddenTest` : attente explicite sur la visibilité.

```java
wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#finish h4")))
```

## 7. Mesure après

**0 échec sur 50** (Chrome, en local).

## 8. La leçon

Présent dans la page ne veut pas dire visible à l'écran : on attend ce que l'utilisateur voit.

## 9. En Playwright

```js
await expect(page.locator('#finish h4')).toBeVisible();
await expect(page.locator('#finish h4')).toHaveText('Hello World!');
```

Attention, même piège : `toHaveText` seul lit aussi le texte caché. Il faut d'abord `toBeVisible`.
