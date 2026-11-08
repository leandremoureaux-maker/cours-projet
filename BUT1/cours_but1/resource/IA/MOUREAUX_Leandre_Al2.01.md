

# **Rapport de TP : Jeu de la vie & Machine Learning**

**Étudiant :** MOUREAUX Léandre  
**Groupe :** 1c2  

---

tout au long de ce TP j'ai choisis plusieurs IA mais celle que j'ai majoritairement utiliser car je trouvais ces réponse pertinente étais Gemini.


# **prompt 1ère Séance de TP :**

## voici le prompt que j'ai donnée a Gemini:
```
peux tu me crée un programme python qui fait un tableau en 1d qui ce base sur les règles du jeux de la vie (on peux cliquer sur une case du tableau pour transformer la case blanche en case noire)

j'utilise jupyter notebook
```

ici Gemini ma donnée un programme assez satisfaisant avec un bouton que je ne lui avais pas demander mais qu'il a du déduire avec la précision de l’inspiration du sujet sur le jeux de la vie :
![[Pasted image 20260605172322.png|580]]

je lui est ensuite demander de faire la même chose en 2D 3D et 4D et voici ces résultat :
**2D :**
![[Pasted image 20260605173028.png|467]]
ici en 2D tout marche très bien avec les règles qui sont correcte (ici les planeurs qui est la grosse forme en noir que nous voyons peux avancer si nous avançons a la génération suivante).
**3D:**
![[Pasted image 20260605173539.png|465]]
Pour obtenir ce résultat en 3D, il m'a fallu plusieurs prompts pour expliquer réellement ce que je voulais. En effet, il avait gardé la 2D, mais en avait généré plusieurs pour simuler de la 3D avec trois faces différentes sur l'axe Z.

**4D:**
![[Pasted image 20260605174503.png|563]]
après plusieurs essaie je n'ai réussi a avoir que ce code qui simule de la 4D et pas une vrais 4D car nous vivons dans un monde en 3D et donc faire autre chose que simuler de la 4D est très compliquer.

j'ai ensuite implémenter des fonction tel que apocalypse / inverse / case du dessus / canon à planeurs / et une non demander qui permet d'accélérer les étapes quand on laisse le programme tourner avec la méthode play.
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
    """Met à jour l'image affichée sans recréer toute la figure."""
    img.set_data(grille)
    fig.canvas.draw_idle()

def au_clic_souris(event):
    """Change la couleur de la case cliquée (Blanc <-> Noir)."""
    if event.inaxes == ax:
        x, y = int(round(event.xdata)), int(round(event.ydata))
        if 0 <= x < TAILLE_GRILLE and 0 <= y < TAILLE_GRILLE:
            grille[y, x] = 1 - grille[y, x] 
            mettre_a_jour_affichage()

def generer_aleatoire(b):
    """Génère des cases noires de manière aléatoire."""
    global grille
    grille = np.random.choice([0, 1], size=(TAILLE_GRILLE, TAILLE_GRILLE), p=[0.8, 0.2])
    mettre_a_jour_affichage()

def appliquer_jeu_de_la_vie(grille_actuelle):
    """Applique les règles classiques du jeu de la vie de Conway."""
    noyau = np.array([[1, 1, 1],
                      [1, 0, 1],
                      [1, 1, 1]])
    voisins = convolve2d(grille_actuelle, noyau, mode='same', boundary='wrap')
    
    nouvelle_grille = np.zeros_like(grille_actuelle)
    nouvelle_grille[(grille_actuelle == 1) & ((voisins == 2) | (voisins == 3))] = 1
    nouvelle_grille[(grille_actuelle == 0) & (voisins == 3)] = 1
    
    return nouvelle_grille

def appliquer_apocalypse():
    """Remet toutes les cases en blanc."""
    global grille
    grille = np.zeros((TAILLE_GRILLE, TAILLE_GRILLE), dtype=int)

def appliquer_inverser():
    """Passe les cases noires en blanc, et les blanches en noir."""
    global grille
    grille = 1 - grille

def appliquer_case_du_dessus():
    """Chaque case prend la couleur de la case située au-dessus d'elle."""
    global grille
    nouvelle_grille = np.zeros_like(grille)
    nouvelle_grille[1:] = grille[:-1]
    nouvelle_grille[0] = grille[-1] 
    grille = nouvelle_grille

def avancer_calcul(nb_etapes=1):
    """Calcule X étapes sans forcément les afficher."""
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
    """Incrémente d'une étape quand on clique sur le bouton +."""
    avancer_calcul(1)
    mettre_a_jour_affichage()

def ajouter_canon_planeur(b):
    """Dessine le Canon à planeurs de Gosper."""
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

# --- FONCTIONS POUR LE LECTEUR ---

async def boucle_lecture():
    """Boucle infinie qui s'exécute en arrière-plan."""
    while en_lecture:
        # On calcule plusieurs étapes d'un coup (défini par le slider Turbo)
        avancer_calcul(slider_turbo.value)
        # On ne met l'affichage à jour qu'une seule fois après ce lot de calculs
        mettre_a_jour_affichage()
        
        # Le délai pour l'affichage (Fluidité)
        delai = 1.0 / slider_vitesse.value
        await asyncio.sleep(delai)

def basculer_lecture(b):
    """Gère le comportement du bouton Play/Pause."""
    global en_lecture
    en_lecture = not en_lecture
    
    if en_lecture:
        btn_play.description = "⏸ Pause"
        btn_play.button_style = 'warning'
        asyncio.create_task(boucle_lecture())
    else:
        btn_play.description = "▶ Play"
        btn_play.button_style = 'success'

# --- 3. CRÉATION DE L'INTERFACE UTILISATEUR (UI) ---

btn_aleatoire = widgets.Button(description="Générer aléatoire", button_style='info')
btn_aleatoire.on_click(generer_aleatoire)

btn_plus = widgets.Button(description="+ (1 Étape)", button_style='primary')
btn_plus.on_click(etape_suivante_manuelle)

btn_play = widgets.Button(description="▶ Play", button_style='success')
btn_play.on_click(basculer_lecture)

# Curseur pour l'affichage (Fluidité) poussé à 60
slider_vitesse = widgets.IntSlider(
    value=30, min=1, max=60, step=1, 
    description='Fluidité (Hz):', continuous_update=True
)

# NOUVEAU : Curseur pour le saut d'étapes (Turbo)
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

# --- 4. AFFICHAGE DE LA GRILLE AVEC MATPLOTLIB ---

plt.ioff() 
fig, ax = plt.subplots(figsize=(6, 6))
fig.canvas.toolbar_visible = False
fig.canvas.header_visible = False
fig.canvas.footer_visible = False

ax.set_xticks([])
ax.set_yticks([])
img = ax.imshow(grille, cmap='binary', vmin=0, vmax=1) 

fig.canvas.mpl_connect('button_press_event', au_clic_souris)

# --- 5. ASSEMBLAGE ET AFFICHAGE ---

# J'ai organisé les boutons pour que ça reste lisible avec les deux curseurs
ligne_boutons_1 = widgets.HBox([btn_aleatoire, btn_canon])
ligne_boutons_2 = widgets.HBox([btn_play, btn_plus, indicateur_etape])
ligne_curseurs = widgets.HBox([slider_vitesse, slider_turbo])
ligne_options = widgets.HBox([case_apocalypse, case_inverser, case_dessus])

interface_complete = widgets.VBox([ligne_boutons_1, ligne_boutons_2, ligne_curseurs, ligne_options, fig.canvas])

display(interface_complete)
```
	voici mon code qui ce base sur le jeux de la vie avec qlq fonction utile que 
	le prof nous a 
	donner.

	Le but de l'exercice suivant est de rajouter un autre tableau qui va servire 
	a prédire la prochaine étape du jeux et renvoyer cb d'erreur il y a si il y 
	en a

	cette case seras baser seulement sur une fonction (je veux donc qu'elle 
	n'aparraissent et fonctionne que si on coche la case de cette fonction) 
	j'aimerais que cette fonction sois une nouvelle qui consite en ce que les 
	pixel noir fuis les pixel blanc (ducoup j'aimerais que tu règle une petite 
	erreur que j'ai remarquer celle ou si un pixel sors en bas par exemple il ce 
	retrouve en haut j'aimerais que si un pixel noire sorte a l'étape suivante 
	il disparaissent).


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
    """Met à jour l'image affichée sans recréer toute la figure."""
    img.set_data(grille)
    fig.canvas.draw_idle()

def au_clic_souris(event):
    """Change la couleur de la case cliquée (Blanc <-> Noir)."""
    if event.inaxes == ax:
        x, y = int(round(event.xdata)), int(round(event.ydata))
        if 0 <= x < TAILLE_GRILLE and 0 <= y < TAILLE_GRILLE:
            grille[y, x] = 1 - grille[y, x] 
            mettre_a_jour_affichage()

def generer_aleatoire(b):
    """Génère des cases noires de manière aléatoire."""
    global grille
    grille = np.random.choice([0, 1], size=(TAILLE_GRILLE, TAILLE_GRILLE), p=[0.8, 0.2])
    mettre_a_jour_affichage()

def appliquer_jeu_de_la_vie(grille_actuelle):
    """Applique les règles classiques du jeu de la vie de Conway (sans effet de bord infini)."""
    noyau = np.array([[1, 1, 1],
                      [1, 0, 1],
                      [1, 1, 1]])
    # Remplacement de boundary='wrap' par 'fill' pour que les pixels qui sortent disparaissent
    voisins = convolve2d(grille_actuelle, noyau, mode='same', boundary='fill', fillvalue=0)
    
    nouvelle_grille = np.zeros_like(grille_actuelle)
    nouvelle_grille[(grille_actuelle == 1) & ((voisins == 2) | (voisins == 3))] = 1
    nouvelle_grille[(grille_actuelle == 0) & (voisins == 3)] = 1
    
    return nouvelle_grille

def appliquer_fuite(grille_actuelle):
    """Nouvelle règle : Les pixels noirs 'fuient' s'ils sont trop entourés de blanc."""
    noyau = np.array([[1, 1, 1],
                      [1, 0, 1],
                      [1, 1, 1]])
    # Compte les voisins (les pixels noirs) autour
    voisins_noirs = convolve2d(grille_actuelle, noyau, mode='same', boundary='fill', fillvalue=0)
    
    # Un pixel a 8 voisins au total. Nombre de voisins blancs = 8 - voisins_noirs
    voisins_blancs = 8 - voisins_noirs
    
    nouvelle_grille = np.zeros_like(grille_actuelle)
    
    # Exemple de règle de fuite : Un pixel noir survit UNIQUEMENT s'il a des copains noirs autour (max 4 blancs)
    # S'il y a plus de 5 voisins blancs, il fuit (disparaît)
    nouvelle_grille[(grille_actuelle == 1) & (voisins_blancs <= 5)] = 1
    
    # Naissance d'un pixel noir si les conditions sont idéales
    nouvelle_grille[(grille_actuelle == 0) & (voisins_noirs == 3)] = 1
    
    return nouvelle_grille

def appliquer_apocalypse():
    """Remet toutes les cases en blanc."""
    global grille
    grille = np.zeros((TAILLE_GRILLE, TAILLE_GRILLE), dtype=int)

def appliquer_inverser():
    """Passe les cases noires en blanc, et les blanches en noir."""
    global grille
    grille = 1 - grille

def appliquer_case_du_dessus():
    """Chaque case prend la couleur de la case située au-dessus d'elle (sans boucle)."""
    global grille
    nouvelle_grille = np.zeros_like(grille)
    nouvelle_grille[1:] = grille[:-1]
    # Le haut devient blanc (0) au lieu de prendre le bas (grille[-1]) pour supprimer le wrap
    nouvelle_grille[0] = 0 
    grille = nouvelle_grille

# --- 3. FONCTION DE PRÉDICTION ET VÉRIFICATION D'ERREURS ---

def predire_etape_suivante(grille_depart):
    """Calcule ce que devrait être l'étape suivante selon les cases cochées."""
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
    """Calcule X étapes, fait la prédiction et remplit l'indicateur d'erreur."""
    global etape_actuelle, grille
    
    for _ in range(nb_etapes):
        # 1. On fait la prédiction théorique basée sur l'état actuel
        grille_predite = predire_etape_suivante(grille)
        
        # 2. On applique le vrai changement à la grille globale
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
            
        # 3. On compare la nouvelle grille réelle avec notre prédiction
        # S'il y a une différence, on compte le nombre de pixels qui ne correspondent pas
        nb_erreurs = np.sum(grille != grille_predite)
        
        # On n'affiche le nombre d'erreurs que si la fonction de fuite est cochée
        if case_fuite.value:
            indicateur_erreur.value = int(nb_erreurs)
        else:
            indicateur_erreur.value = 0 # Reste à 0 pour les autres modes
            
    indicateur_etape.value = etape_actuelle

def etape_suivante_manuelle(b=None): 
    """Incrémente d'une étape quand on clique sur le bouton +."""
    avancer_calcul(1)
    mettre_a_jour_affichage()

def ajouter_canon_planeur(b):
    """Dessine le Canon à planeurs de Gosper."""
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

# --- FONCTIONS POUR LE LECTEUR ---

async def boucle_lecture():
    """Boucle infinie qui s'exécute en arrière-plan."""
    while en_lecture:
        avancer_calcul(slider_turbo.value)
        mettre_a_jour_affichage()
        delai = 1.0 / slider_vitesse.value
        await asyncio.sleep(delai)

def basculer_lecture(b):
    """Gère le comportement du bouton Play/Pause."""
    global en_lecture
    en_lecture = not en_lecture
    
    if en_lecture:
        btn_play.description = "⏸ Pause"
        btn_play.button_style = 'warning'
        asyncio.create_task(boucle_lecture())
    else:
        btn_play.description = "▶ Play"
        btn_play.button_style = 'success'

# --- 4. CRÉATION DE L'INTERFACE UTILISATEUR (UI) ---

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

# NOUVEAU : Case à cocher pour la fonction de fuite
case_fuite = widgets.Checkbox(value=False, description='Fuite (Noir fuit Blanc)')

indicateur_etape = widgets.IntText(value=0, description='Étape n° :', disabled=True)

# NOUVEAU : Box pour afficher le nombre d'erreurs détectées par le tableau de prédiction
indicateur_erreur = widgets.IntText(value=0, description='Erreurs prèd. :', disabled=True)

# --- 5. AFFICHAGE DE LA GRILLE AVEC MATPLOTLIB ---

plt.ioff() 
fig, ax = plt.subplots(figsize=(6, 6))
fig.canvas.toolbar_visible = False
fig.canvas.header_visible = False
fig.canvas.footer_visible = False

ax.set_xticks([])
ax.set_yticks([])
img = ax.imshow(grille, cmap='binary', vmin=0, vmax=1) 

fig.canvas.mpl_connect('button_press_event', au_clic_souris)

# --- 6. ASSEMBLAGE ET AFFICHAGE ---

ligne_boutons_1 = widgets.HBox([btn_aleatoire, btn_canon])
ligne_boutons_2 = widgets.HBox([btn_play, btn_plus, indicateur_etape, indicateur_erreur])
ligne_curseurs = widgets.HBox([slider_vitesse, slider_turbo])
ligne_options = widgets.HBox([case_apocalypse, case_inverser, case_dessus, case_fuite])

interface_complete = widgets.VBox([ligne_boutons_1, ligne_boutons_2, ligne_curseurs, ligne_options, fig.canvas])

display(interface_complete)
```

### Ce qui change visuellement :

- Tu as désormais une nouvelle case **"Fuite (Noir fuit Blanc)"**.
    
- Un compteur **"Erreurs prèd. :"** apparaît à côté du numéro de l'étape. Il restera à `0` pendant le Jeu de la Vie classique (car la prédiction est parfaite), mais si tu actives le mode Fuite, il comparera l'étape d'après et affichera les erreurs s'il y a un problème de logique ou une modification externe.
    
- Les pixels arrivant tout en bas ou sur les côtés s'effacent désormais au lieu d'apparaître de l'autre côté de l'écran grâce au changement des filtres de convolution.


ici jai rajouter un nouvelle fonction qui fait que les pixel noir fuits les pixel blanc une fonction qui n'étais pas demander mais que je trouvais assez bien a ajouter.


après plusieurs prompt j'ai réussi a implémenter ce qui étais demander tel que les : Vrais Positifs, Faux Positifs, Vrais Négatifs, Faux Négatifs ajouter dans le raport d'erreur quand on fait une prédiction.
![[Pasted image 20260605192017.png|551]]

j'ai ensuite implémenter les fonctions mathématique suivante comme demander dans le tp :

- **Précision** : Parmi toutes les cases que tu as _prédites_ comme noires, combien le sont vraiment ?$$Précision = \frac{VP}{VP + FP}$$
- **Rappel (Recall)** : Parmi toutes les cases qui _allaient vraiment_ devenir noires, combien as-tu réussi à en trouver ?$$Rappel = \frac{VP}{VP + FN}$$
- **F-Mesure ($F_1\text{-score}$)** : C'est la moyenne harmonique de la précision et du rappel. Elle donne une idée globale de la qualité de ta prédiction (score entre 0 et 1, ou 0% et 100%).
$$F\text{-Mesure} = 2 \times \frac{Précision \times Rappel}{Précision + Rappel}$$

ce qui donne comme résultat final ceci : 
![[Pasted image 20260605192743.png]]


voici la carte mental sur le machine Learning demander durant le TP :

![[Pasted image 20260605152055.png]]