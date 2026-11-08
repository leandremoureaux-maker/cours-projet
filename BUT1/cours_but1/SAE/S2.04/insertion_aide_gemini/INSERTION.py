import pandas as pd

# 1. Chargement et nettoyage des fichiers sources
p = pd.read_csv('prixParCommune.csv', sep=';').rename(columns={'INSEE_COM': 'idCommune', 'Annee': 'lannee', 'NbMaisonsVendues': 'nbMaison', 'PrixMoyen': 'prixMoyen', 'Prixm2Moyen': 'prixM2Moyen', 'SurfaceMoy': 'surfaceMoy'})
d = pd.read_csv('depensesCulturellesParCommune.csv', sep=';', encoding='latin-1').rename(columns=lambda x: {'code_insee': 'idCommune', 'Population_municipale': 'population'}.get(x, 'lannee' if 'Ann' in x else 'depensesCulturellesTotales' if 'cultural' in x.lower() or 'cult' in x.lower() else 'budgetTotal' if 'budg' in x.lower() else x))
c = pd.read_csv('communesBretonnes.csv', sep=';')

# 2. Fusion (Full Join) et filtrage selon les communes valides
df = pd.merge(p[p['idCommune'].isin(c['codeInsee'])], d[d['idCommune'].isin(c['codeInsee'])], on=['idCommune', 'lannee'], how='outer').sort_values(['idCommune', 'lannee'])

# 3. Formatage à la volée et écriture directe des 4 803 lignes d'INSERT
with open('insertion_statCommuneAnnee.sql', 'w', encoding='utf-8') as f:
    f.write("-- SCRIPT D'INSERTION GENERATED AUTOMATICALLY FOR 'statCommuneAnnee'\n")
    for _, r in df.iterrows():
        fmt = lambda v, is_int=False: "NULL" if pd.isna(v) else (str(int(v)) if is_int else f"{float(v):.2f}")
        f.write(f"INSERT INTO statCommuneAnnee (laCommune, lannee, nbMaison, prixMoyen, prixM2Moyen, surfaceMoy, depensesCulturellesTotales, budgetTotal, population) VALUES ({int(r['idCommune'])}, {int(r['lannee'])}, {fmt(r['nbMaison'], True)}, {fmt(r['prixMoyen'])}, {fmt(r['prixM2Moyen'])}, {fmt(r['surfaceMoy'])}, {fmt(r['depensesCulturellesTotales'])}, {fmt(r['budgetTotal'])}, {fmt(r['population'])});\n")

print(f"✅ Fichier 'insertion_statCommuneAnnee.sql' généré avec succès ({len(df)} lignes) !")