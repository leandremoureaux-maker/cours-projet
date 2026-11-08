import ipywidgets as widgets
from IPython.display import display, HTML
import random
import numpy as np

class JeuVie1DJupyter:
    def __init__(self, nb_cellules=50):
        self.nb_cellules = nb_cellules
        # État des cellules (1 = noir, 0 = blanc)
        self.cellules = np.zeros(nb_cellules, dtype=int)
        
        # Créer les boutons
        self.btn_reset = widgets.Button(
            description='🔄 Réinitialiser',
            button_style='success',
            tooltip='Remettre toutes les cases en blanc'
        )
        
        self.btn_aleatoire = widgets.Button(
            description='🎲 Remplissage aléatoire',
            button_style='info',
            tooltip='Remplir les cases aléatoirement'
        )
        
        # Connecter les boutons aux fonctions
        self.btn_reset.on_click(self._on_reset_click)
        self.btn_aleatoire.on_click(self._on_aleatoire_click)
        
        # Container pour les boutons
        self.hbox_boutons = widgets.HBox([self.btn_reset, self.btn_aleatoire])
        
        # Output pour afficher le tableau
        self.output_tableau = widgets.Output()
        
        # VBox pour tout organiser
        self.vbox_principal = widgets.VBox([
            widgets.HTML("<h3 style='text-align: center;'>Jeu de la Vie 1D</h3>"),
            self.hbox_boutons,
            self.output_tableau,
            widgets.HTML("<p style='text-align: center; color: #666; font-size: 12px;'>Cliquez sur les cases pour les inverser (blanc ↔ noir)</p>")
        ])
        
        # Afficher le tableau initial
        self._afficher_tableau()
    
    def _afficher_tableau(self):
        """Affiche le tableau de cellules"""
        self.output_tableau.clear_output(wait=True)
        
        with self.output_tableau:
            # Créer les boutons pour chaque cellule
            boutons_cellules = []
            
            for i in range(self.nb_cellules):
                # Déterminer la couleur
                if self.cellules[i] == 1:
                    button_style = 'danger'  # Rouge/noir
                    description = '█'
                else:
                    button_style = 'info'    # Bleu clair/blanc
                    description = '░'
                
                # Créer le bouton
                btn = widgets.Button(
                    description=description,
                    button_style=button_style,
                    layout=widgets.Layout(width='30px', height='30px'),
                    tooltip=f'Cellule {i}'
                )
                
                # Créer une closure pour capturer l'index
                def make_click_handler(index):
                    def on_click(b):
                        self.cellules[index] = 1 - self.cellules[index]
                        self._afficher_tableau()
                    return on_click
                
                btn.on_click(make_click_handler(i))
                boutons_cellules.append(btn)
            
            # Afficher les boutons en grille
            hbox = widgets.HBox(boutons_cellules)
            display(hbox)
            
            # Statistiques
            nb_noires = np.sum(self.cellules)
            pourcent = (nb_noires / self.nb_cellules) * 100
            stats_html = f"<p style='text-align: center; color: #666;'>Cases noires: {nb_noires}/{self.nb_cellules} ({pourcent:.1f}%)</p>"
            display(HTML(stats_html))
    
    def _on_reset_click(self, b):
        """Callback du bouton réinitialiser"""
        self.cellules = np.zeros(self.nb_cellules, dtype=int)
        self._afficher_tableau()
    
    def _on_aleatoire_click(self, b):
        """Callback du bouton remplissage aléatoire"""
        self.cellules = np.zeros(self.nb_cellules, dtype=int)
        # Remplir 30% des cellules aléatoirement
        for i in range(self.nb_cellules):
            if random.random() < 0.3:
                self.cellules[i] = 1
        self._afficher_tableau()
    
    def afficher(self):
        """Affiche l'interface complète"""
        display(self.vbox_principal)

# Pour utiliser dans Jupyter, exécutez simplement:
jeu = JeuVie1DJupyter(nb_cellules=50)
jeu.afficher()
