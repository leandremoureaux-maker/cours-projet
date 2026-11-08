import tkinter as tk
from tkinter import Canvas
import random

class JeuVie1D:
    def __init__(self, root):
        self.root = root
        self.root.title("Jeu de la Vie 1D")
        self.root.geometry("1000x250")
        self.root.configure(bg="#f0f0f0")
        
        # Paramètres
        self.nb_cellules = 50
        self.taille_cellule = 18
        self.marge = 10
        
        # État des cellules (True = noir, False = blanc)
        self.cellules = [False] * self.nb_cellules
        
        # Frame supérieur pour les boutons
        self.frame_boutons = tk.Frame(self.root, bg="#f0f0f0")
        self.frame_boutons.pack(pady=10)
        
        # Boutons
        self.btn_reset = tk.Button(
            self.frame_boutons, 
            text="🔄 Réinitialiser",
            command=self.reinitialiser,
            font=("Arial", 11),
            bg="#4CAF50",
            fg="white",
            padx=15,
            pady=8
        )
        self.btn_reset.pack(side=tk.LEFT, padx=10)
        
        self.btn_aleatoire = tk.Button(
            self.frame_boutons,
            text="🎲 Remplissage aléatoire",
            command=self.remplir_aleatoire,
            font=("Arial", 11),
            bg="#2196F3",
            fg="white",
            padx=15,
            pady=8
        )
        self.btn_aleatoire.pack(side=tk.LEFT, padx=10)
        
        self.btn_quitter = tk.Button(
            self.frame_boutons,
            text="❌ Quitter",
            command=self.root.quit,
            font=("Arial", 11),
            bg="#f44336",
            fg="white",
            padx=15,
            pady=8
        )
        self.btn_quitter.pack(side=tk.LEFT, padx=10)
        
        # Frame pour le canvas
        self.frame_canvas = tk.Frame(self.root, bg="white")
        self.frame_canvas.pack(pady=10, fill=tk.BOTH, expand=True)
        
        # Canvas pour afficher les cellules
        self.canvas = Canvas(
            self.frame_canvas,
            width=self.nb_cellules * self.taille_cellule + 2 * self.marge,
            height=60,
            bg="white",
            highlightthickness=1,
            highlightbackground="#999"
        )
        self.canvas.pack()
        self.canvas.bind("<Button-1>", self.on_canvas_click)
        
        # Informations
        self.label_info = tk.Label(
            self.root,
            text="Cliquez sur les cases pour les inverser (blanc ↔ noir)",
            font=("Arial", 9),
            fg="#666"
        )
        self.label_info.pack(pady=5)
        
        # Dessiner les cellules initiales
        self.dessiner()
    
    def dessiner(self):
        """Redessine toutes les cellules"""
        self.canvas.delete("all")
        
        for i in range(self.nb_cellules):
            x1 = self.marge + i * self.taille_cellule
            y1 = 15
            x2 = x1 + self.taille_cellule - 2
            y2 = y1 + self.taille_cellule
            
            # Couleur selon l'état de la cellule
            couleur = "#000000" if self.cellules[i] else "#FFFFFF"
            couleur_bordure = "#333333" if self.cellules[i] else "#CCCCCC"
            
            # Dessiner le rectangle
            self.canvas.create_rectangle(
                x1, y1, x2, y2,
                fill=couleur,
                outline=couleur_bordure,
                width=1
            )
    
    def on_canvas_click(self, event):
        """Gère le clic sur le canvas"""
        # Calculer quelle cellule a été cliquée
        x = event.x - self.marge
        indice = x // self.taille_cellule
        
        # Vérifier que le clic est dans les limites
        if 0 <= indice < self.nb_cellules:
            # Inverser l'état de la cellule
            self.cellules[indice] = not self.cellules[indice]
            self.dessiner()
    
    def reinitialiser(self):
        """Réinitialise toutes les cellules à blanc"""
        self.cellules = [False] * self.nb_cellules
        self.dessiner()
    
    def remplir_aleatoire(self):
        """Remplit les cellules aléatoirement"""
        self.reinitialiser()  # D'abord on réinitialise
        
        # Remplir 30% des cellules aléatoirement
        for i in range(self.nb_cellules):
            if random.random() < 0.3:
                self.cellules[i] = True
        
        self.dessiner()

def main():
    root = tk.Tk()
    app = JeuVie1D(root)
    root.mainloop()

if __name__ == "__main__":
    main()