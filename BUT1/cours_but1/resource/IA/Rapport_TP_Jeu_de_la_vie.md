# **Rapport de TP : Jeu de la vie & Machine Learning**

**Étudiant :** MOUREAUX Léandre  
**Groupe :** 1c2  

---

<div style="padding: 15px; border-left: 5px solid #007acc; background-color: #f4f7f9; margin-bottom: 20px;">
<strong>Commentaire de l'étudiant :</strong><br>
Tout au long de ce TP, j'ai choisi plusieurs IA, mais celle que j'ai majoritairement utilisée car je trouvais ses réponses pertinentes était Gemini.
</div>

# **prompt 1ère Séance de tp :**

## voici le prompt que j'ai donnée a gémini:
```
peux tu me crée un programme python qui fait un tableau en 1d qui ce base on the règles du jeux de la vie (on peux cliquer sur une case du tableau pour transformer la case blanche en case noire)

j'utilise jupyter notebook
```

<div style="padding: 15px; border-left: 5px solid #007acc; background-color: #f4f7f9; margin-bottom: 20px;">
<strong>Commentaire de l'étudiant :</strong><br>
Ici, Gemini m'a donné un programme assez satisfaisant avec un bouton que je ne lui avais pas demandé mais qu'il a dû déduire avec la précision de l'inspiration du sujet sur le jeu de la vie :
</div>

![[Pasted image 20260605172322.png|580]]

<div style="padding: 15px; border-left: 5px solid #007acc; background-color: #f4f7f9; margin-bottom: 20px;">
<strong>Commentaire de l'étudiant :</strong><br>
Je lui ai ensuite demandé de faire la même chose en 2D, 3D et 4D et voici ses résultats :<br>
<strong>2D :</strong>
</div>

![[Pasted image 20260605173028.png|467]]

<div style="padding: 15px; border-left: 5px solid #007acc; background-color: #f4f7f9; margin-bottom: 20px;">
<strong>Commentaire de l'étudiant :</strong><br>
Ici en 2D, tout marche très bien avec les règles qui sont correctes (ici le planeur, qui est la grosse forme en noir que nous voyons, peut avancer si nous avançons à la génération suivante).<br>
<strong>3D :</strong>
</div>

![[Pasted image 20260605173539.png|465]]

<div style="padding: 15px; border-left: 5px solid #007acc; background-color: #f4f7f9; margin-bottom: 20px;">
<strong>Commentaire de l'étudiant :</strong><br>
Pour avoir ce résultat en 3D, il m'a fallu plusieurs prompts pour expliquer réellement ce que je voulais. En effet, il avait gardé la 2D mais en avait fait plusieurs pour simuler de la 3D avec 3 différentes faces de Z (axes X, Y, Z).<br><br>
<strong>4D :</strong>
</div>

![[Pasted image 20260605174503.png|563]]

<div style="padding: 15px; border-left: 5px solid #007acc; background-color: #f4f7f9; margin-bottom: 20px;">
<strong>Commentaire de l'étudiant :</strong><br>
Après plusieurs essais, je n'ai réussi à avoir que ce code qui simule de la 4D et pas une vraie 4D, car nous vivons dans un monde en 3D et donc faire autre chose que simuler de la 4D est très compliqué.<br><br>
J'ai ensuite implémenté des fonctions telles que apocalypse / inverse / case du dessus / canon à planeurs / et une non demandée qui permet d'accélérer les étapes quand on laisse le programme tourner avec la méthode play.
</div>

![[Pasted image 20260605191414.png|590]]


# **prompt 2ème Séance de tp :**


## voici le prompt que je lui est donner pour la fonction de prédiction sur le jeux de la vie avec les fonctions précédement implenter: 

```python
%matplotlib widget

import numpy as np
import matplotlib.pyplot as plt
import ipywidgets as widgets
from IPython.display import display
from scipy.signal import convolve2d
import asyncio 

# --- 1. INITIALISATION DES VARIABLES ---
TAILLE_GRILLE = 100
grille = np.zeros((TAILLE_GRILLE, TAILLE_GRILLE), dtype=int)
etape_actuelle = 0
en_lecture = False 

# --- 2. FONCTIONS DES BOUTONS ET DES RÈGLES ---

def mettre_a_jour_affichage():
    grille_data = grille
    img.set_data(grille_data)
    fig.canvas.draw_idle()

def au_clic_souris(event):
    if event.inaxes == ax:
        x, y = int(round(event.xdata)), int(round(event.ydata))
        if 0 <= x < TAILLE_GRILLE and 0 <= y < TAILLE_GRILLE:
            grille[y, x] = 1 - grille[y, x] 
            mettre_a_jour_affichage()

def generer_aleatoire(b):
    global grille
    grille = np.random.choice([0, 1], size=(TAILLE_GRILLE, TAILLE_GRILLE), p=[0.8, 0.2])
    mettre_a_jour_affichage()

def appliquer_jeu_de_la_vie(grille_actuelle):
    noyau = np.array([[1, 1, 1],
                      [1, 0, 1],
                      [1, 1, 1]])
    voisins = convolve2d(grille_actuelle, noyau, mode='same', boundary='wrap')
    
    nouvelle_grille = np.zeros_like(grille_actuelle)
    nouvelle_grille[(grille_actuelle == 1) & ((voisins == 2) | (voisins == 3))] = 1
    nouvelle_grille[(grille_actuelle == 0) & (voisins == 3)] = 1
    
    return nouvelle_grille

def appliquer_apocalypse():
    global grille
    grille = np.zeros((TAILLE_GRILLE, TAILLE_GRILLE), dtype=int)

def appliquer_inverser():
    global grille
    grille = 1 - grille

def appliquer_case_du_dessus():
    global grille
    nouvelle_grille = np.zeros_like(grille)
    nouvelle_grille[1:] = grille[:-1]
    nouvelle_grille[0] = grille[-1] 
    grille = nouvelle_grille

def avancer_calcul(nb_etapes=1):
    global etape_actuelle, grille
    
    for _ in range(nb_etapes):
        etape_actuelle += 1
        
        if case_apocalypse.value:
            appliquer_apocalypse()
        elif case_inverser.value:
            appliquer_inverser()
        elif case_dessus.value:
            appliquer_case_du_dessus()
        else:
            grille = appliquer_jeu_de_la_vie(grille)
            
    indicateur_etape.value = etape_actuelle

def etape_suivante_manuelle(b=None): 
    avancer_calcul(1)
    mettre_a_jour_affichage()

def ajouter_canon_planeur(b):
    global grille
    canon_str = [
        "........................O...........",
        "......................O.O...........",
        "............OO......OO............OO",
        "...........O...O....OO............OO",
        "OO........O.....O...OO..............",
        "OO........O...O.OO....O.O...........",
        "..........O.....O.......O...........",
        "...........O...O....................",
        "............OO......................"
    ]
    
    offset_y, offset_x = 5, 5 
    
    for y, ligne in enumerate(canon_str):
        for x, char in enumerate(ligne):
            if char == 'O':
                if offset_y + y < TAILLE_GRILLE and offset_x + x < TAILLE_GRILLE:
                    grille[offset_y + y, offset_x + x] = 1
                    
    mettre_a_jour_affichage()

async def boucle_lecture():
    while en_lecture:
        avancer_calcul(slider_turbo.value)
        mettre_a_jour_affichage()
        delai = 1.0 / slider_vitesse.value
        await asyncio.sleep(delai)

def basculer_lecture(b):
    global en_lecture
    en_lecture = not en_lecture
    
    if en_lecture:
        btn_play.description = "⏸ Pause"
        btn_play.button_style = 'warning'
        asyncio.create_task(boucle_lecture())
    else:
        btn_play.description = "▶ Play"
        btn_play.button_style = 'success'

btn_aleatoire = widgets.Button(description="Générer aléatoire", button_style='info')
btn_aleatoire.on_click(generer_aleatoire)

btn_plus = widgets.Button(description="+ (1 Étape)", button_style='primary')
btn_plus.on_click(etape_suivante_manuelle)

btn_play = widgets.Button(description="▶ Play", button_style='success')
btn_play.on_click(basculer_lecture)

slider_vitesse = widgets.IntSlider(
    value=30, min=1, max=60, step=1, 
    description='Fluidité (Hz):', continuous_update=True
)

slider_turbo = widgets.IntSlider(
    value=1, min=1, max=20, step=1, 
    description='⚡ Turbo :', continuous_update=True
)

btn_canon = widgets.Button(description="🔫 Canon à planeurs", button_style='danger')
btn_canon.on_click(ajouter_canon_planeur)

case_apocalypse = widgets.Checkbox(value=False, description='Apocalypse')
case_inverser = widgets.Checkbox(value=False, description='Inverser')
case_dessus = widgets.Checkbox(value=False, description='Case du dessus')

indicateur_etape = widgets.IntText(value=0, description='Étape n° :', disabled=True)

plt.ioff() 
fig, ax = plt.subplots(figsize=(6, 6))
fig.canvas.toolbar_visible = False
fig.canvas.header_visible = False
fig.canvas.footer_visible = False

ax.set_xticks([])
ax.set_yticks([])
img = ax.imshow(grille, cmap='binary', vmin=0, vmax=1) 

fig.canvas.mpl_connect('button_press_event', au_clic_souris)

ligne_boutons_1 = widgets.HBox([btn_aleatoire, btn_canon])
ligne_boutons_2 = widgets.HBox([btn_play, btn_plus, indicateur_etape])
ligne_curseurs = widgets.HBox([slider_vitesse, slider_turbo])
ligne_options = widgets.HBox([case_apocalypse, case_inverser, case_dessus])

interface_complete = widgets.VBox([ligne_boutons_1, ligne_boutons_2, ligne_curseurs, ligne_options, fig.canvas])

display(interface_complete)
```

<div style="padding: 15px; border-left: 5px solid #007acc; background-color: #f4f7f9; margin-bottom: 20px;">
<strong>Commentaire de l'étudiant :</strong><br>
Voici mon code qui se base sur le jeu de la vie avec quelques fonctions utiles que le prof nous a données.<br><br>
Le but de l'exercice suivant est de rajouter un autre tableau qui va servir à prédire la prochaine étape du jeu et renvoyer combien d'erreurs il y a, s'il y en a.<br><br>
Cette case sera basée seulement sur une fonction (je veux donc qu'elle n'apparaisse et ne fonctionne que si on coche la case de cette fonction). J'aimerais que cette fonction soit une nouvelle qui consiste en ce que les pixels noirs fuient les pixels blancs (du coup, j'aimerais que tu règles une petite erreur que j'ai remarquée, celle où si un pixel sort en bas par exemple, il se retrouve en haut ; j'aimerais que si un pixel noir sort à l'étape suivante, il disparaisse).
</div>


## L'IA ma répondue ceci : 

Pour réaliser cet exercice, nous allons modifier ton code pour y intégrer les fonctionnalités demandées.

Voici un résumé des modifications apportées :

1. **Suppression des bords infinis ("wrap")** : Changement du paramètre `boundary='wrap'` en `boundary='fill', fillvalue=0` pour que les pixels qui dépassent les bords de la grille disparaissent définitivement au lieu de réapparaître de l'autre côté.
    
2. **Nouvelle règle "Fuite"** : Ajout d'une case à cocher **"Fuite (Noir fuit Blanc)"** et de sa fonction associée. Si un pixel noir est entouré de trop de blanc, il "fuit" (meurt).
    
3. **Tableau de prédiction et calcul d'erreurs** : Ajout d'une fonction qui simule l'étape suivante à l'avance dans une grille temporaire, la compare avec la réalité au moment du calcul, et affiche le nombre d'erreurs s'il y a un décalage.
    

Voici le code complet et mis à jour :

Python

```python
%matplotlib widget

import numpy as np
import matplotlib.pyplot as plt
import ipywidgets as widgets
from IPython.display import display
from scipy.signal import convolve2d
import asyncio 

# --- 1. INITIALISATION DES VARIABLES ---
TAILLE_GRILLE = 100
grille = np.zeros((TAILLE_GRILLE, TAILLE_GRILLE), dtype=int)
etape_actuelle = 0
en_lecture = False 

# --- 2. FONCTIONS DES BOUTONS ET DES RÈGLES ---

def mettre_a_jour_affichage():
    img.set_data(grille)
    fig.canvas.draw_idle()

def au_clic_souris(event):
    if event.inaxes == ax:
        x, y = int(round(event.xdata)), int(round(event.ydata))
        if 0 <= x < TAILLE_GRILLE and 0 <= y < TAILLE_GRILLE:
            grille[y, x] = 1 - grille[y, x] 
            mettre_a_jour_affichage()

def generer_aleatoire(b):
    global grille
    grille = np.random.choice([0, 1], size=(TAILLE_GRILLE, TAILLE_GRILLE), p=[0.8, 0.2])
    mettre_a_jour_affichage()

def appliquer_jeu_de_la_vie(grille_actuelle):
    noyau = np.array([[1, 1, 1],
                      [1, 0, 1],
                      [1, 1, 1]])
    voisins = convolve2d(grille_actuelle, noyau, mode='same', boundary='fill', fillvalue=0)
    
    nouvelle_grille = np.zeros_like(grille_actuelle)
    nouvelle_grille[(grille_actuelle == 1) & ((voisins == 2) | (voisins == 3))] = 1
    nouvelle_grille[(grille_actuelle == 0) & (voisins == 3)] = 1
    
    return nouvelle_grille

def appliquer_fuite(grille_actuelle):
    noyau = np.array([[1, 1, 1],
                      [1, 0, 1],
                      [1, 1, 1]])
    voisins_noirs = convolve2d(grille_actuelle, noyau, mode='same', boundary='fill', fillvalue=0)
    voisins_blancs = 8 - voisins_noirs
    nouvelle_grille = np.zeros_like(grille_actuelle)
    nouvelle_grille[(grille_actuelle == 1) & (voisins_blancs <= 5)] = 1
    nouvelle_grille[(grille_actuelle == 0) & (voisins_noirs == 3)] = 1
    
    return nouvelle_grille

def appliquer_apocalypse():
    global grille
    grille = np.zeros((TAILLE_GRILLE, TAILLE_GRILLE), dtype=int)

def appliquer_inverser():
    global grille
    grille = 1 - grille

def appliquer_case_du_dessus():
    global grille
    nouvelle_grille = np.zeros_like(grille)
    nouvelle_grille[1:] = grille[:-1]
    nouvelle_grille[0] = 0 
    grille = nouvelle_grille

def predire_etape_suivante(grille_depart):
    if case_apocalypse.value:
        return np.zeros_like(grille_depart)
    elif case_inverser.value:
        return 1 - grille_depart
    elif case_dessus.value:
        nouvelle = np.zeros_like(grille_depart)
        nouvelle[1:] = grille_depart[:-1]
        nouvelle[0] = 0
        return nouvelle
    elif case_fuite.value:
        return appliquer_fuite(grille_depart)
    else:
        return appliquer_jeu_de_la_vie(grille_depart)

def avancer_calcul(nb_etapes=1):
    global etape_actuelle, grille
    
    for _ in range(nb_etapes):
        grille_predite = predire_etape_suivante(grille)
        etape_actuelle += 1
        if case_apocalypse.value:
            appliquer_apocalypse()
        elif case_inverser.value:
            appliquer_inverser()
        elif case_dessus.value:
            appliquer_case_du_dessus()
        elif case_fuite.value:
            grille = appliquer_fuite(grille)
        else:
            grille = appliquer_jeu_de_la_vie(grille)
            
        nb_erreurs = np.sum(grille != grille_predite)
        
        if case_fuite.value:
            indicateur_erreur.value = int(nb_erreurs)
        else:
            indicateur_erreur.value = 0
            
    indicateur_etape.value = etape_actuelle

def etape_suivante_manuelle(b=None): 
    avancer_calcul(1)
    mettre_a_jour_affichage()

def ajouter_canon_planeur(b):
    global grille
    canon_str = [
        "........................O...........",
        "......................O.O...........",
        "............OO......OO............OO",
        "...........O...O....OO............OO",
        "OO........O.....O...OO..............",
        "OO........O...O.OO....O.O...........",
        "..........O.....O.......O...........",
        "...........O...O....................",
        "............OO......................"
    ]
    
    offset_y, offset_x = 5, 5 
    for y, ligne in enumerate(canon_str):
        for x, char in enumerate(ligne):
            if char == 'O':
                if offset_y + y < TAILLE_GRILLE and offset_x + x < TAILLE_GRILLE:
                    grille[offset_y + y, offset_x + x] = 1
                    
    mettre_a_jour_affichage()

async def boucle_lecture():
    while en_lecture:
        avancer_calcul(slider_turbo.value)
        mettre_a_jour_affichage()
        delai = 1.0 / slider_vitesse.value
        await asyncio.sleep(delai)

def basculer_lecture(b):
    global en_lecture
    en_lecture = not en_lecture
    if en_lecture:
        btn_play.description = "⏸ Pause"
        btn_play.button_style = 'warning'
        asyncio.create_task(boucle_lecture())
    else:
        btn_play.description = "▶ Play"
        btn_play.button_style = 'success'

btn_aleatoire = widgets.Button(description="Générer aléatoire", button_style='info')
btn_aleatoire.on_click(generer_aleatoire)

btn_plus = widgets.Button(description="+ (1 Étape)", button_style='primary')
btn_plus.on_click(etape_suivante_manuelle)

btn_play = widgets.Button(description="▶ Play", button_style='success')
btn_play.on_click(basculer_lecture)

slider_vitesse = widgets.IntSlider(value=30, min=1, max=60, step=1, description='Fluidité (Hz):')
slider_turbo = widgets.IntSlider(value=1, min=1, max=20, step=1, description='⚡ Turbo :')

btn_canon = widgets.Button(description="🔫 Canon à planeurs", button_style='danger')
btn_canon.on_click(ajouter_canon_planeur)

case_apocalypse = widgets.Checkbox(value=False, description='Apocalypse')
case_inverser = widgets.Checkbox(value=False, description='Inverser')
case_dessus = widgets.Checkbox(value=False, description='Case du dessus')
case_fuite = widgets.Checkbox(value=False, description='Fuite (Noir fuit Blanc)')

indicateur_etape = widgets.IntText(value=0, description='Étape n° :', disabled=True)
indicateur_erreur = widgets.IntText(value=0, description='Erreurs prèd. :', disabled=True)

plt.ioff() 
fig, ax = plt.subplots(figsize=(6, 6))
fig.canvas.toolbar_visible = False
fig.canvas.header_visible = False
fig.canvas.footer_visible = False

ax.set_xticks([])
ax.set_yticks([])
img = ax.imshow(grille, cmap='binary', vmin=0, vmax=1) 

fig.canvas.mpl_connect('button_press_event', au_clic_souris)

ligne_boutons_1 = widgets.HBox([btn_aleatoire, btn_canon])
ligne_boutons_2 = widgets.HBox([btn_play, btn_plus, indicateur_etape, indicateur_erreur])
ligne_curseurs = widgets.HBox([slider_vitesse, slider_turbo])
ligne_options = widgets.HBox([case_apocalypse, case_inverser, case_dessus, case_fuite])

interface_complete = widgets.VBox([ligne_boutons_1, ligne_boutons_2, ligne_curseurs, ligne_options, fig.canvas])

display(interface_complete)
```

### Ce qui change visuellement :

- Tu as désormais une nouvelle case **"Fuite (Noir fuit Blanc)"**.
- Un compteur **"Erreurs prèd. :"** apparaît à côté du numéro de l'étape.
- Les pixels arrivant tout en bas ou sur les côtés s'effacent désormais au lieu d'apparaître de l'autre côté de l'écran grâce au changement des filtres de convolution.

<div style="padding: 15px; border-left: 5px solid #007acc; background-color: #f4f7f9; margin-bottom: 20px;">
<strong>Commentaire de l'étudiant :</strong><br>
Ici, j'ai rajouté une nouvelle fonction qui fait que les pixels noirs fuient les pixels blancs, une fonction qui n'était pas demandée mais que je trouvais assez bien à ajouter.
</div>

<div style="padding: 15px; border-left: 5px solid #007acc; background-color: #f4f7f9; margin-bottom: 20px;">
<strong>Commentaire de l'étudiant :</strong><br>
Après plusieurs prompts, j'ai réussi à implémenter ce qui était demandé, tel que les : Vrais Positifs, Faux Positifs, Vrais Négatifs, Faux Négatifs ajoutés dans le rapport d'erreur quand on fait une prédiction.
</div>

![[Pasted image 20260605192017.png|551]]

<div style="padding: 15px; border-left: 5px solid #007acc; background-color: #f4f7f9; margin-bottom: 20px;">
<strong>Commentaire de l'étudiant :</strong><br>
J'ai ensuite implémenté les fonctions mathématiques suivantes comme demandé dans le TP :
<ul>
  <li><strong>Précision</strong> : Parmi toutes les cases que tu as <em>prédites</em> comme noires, combien le sont vraiment ?$$Précision = rac{VP}{VP + FP}$$</li>
  <li><strong>Rappel (Recall)</strong> : Parmi toutes les cases qui <em>allaient vraiment</em> devenir noires, combien as-tu réussi à en trouver ?$$Rappel = rac{VP}{VP + FN}$$</li>
  <li><strong>F-Mesure ($F_1	ext{-score}$)</strong> : C'est la moyenne harmonique de la précision et du rappel. Elle donne une idée globale de la qualité de ta prédiction (score entre 0 et 1, ou 0% et 100%).$$F	ext{-Mesure} = 2 	imes rac{Précision 	imes Rappel}{Précision + Rappel}$$</li>
</ul>
</div>

<div style="padding: 15px; border-left: 5px solid #007acc; background-color: #f4f7f9; margin-bottom: 20px;">
<strong>Commentaire de l'étudiant :</strong><br>
Ce qui donne comme résultat final ceci :
</div>

![[Pasted image 20260605192743.png]]

<div style="padding: 15px; border-left: 5px solid #007acc; background-color: #f4f7f9; margin-bottom: 20px;">
<strong>Commentaire de l'étudiant :</strong><br>
Voici la carte mentale sur le Machine Learning demandée durant le TP :
</div>

![[Pasted image 20260605152055.png]]
