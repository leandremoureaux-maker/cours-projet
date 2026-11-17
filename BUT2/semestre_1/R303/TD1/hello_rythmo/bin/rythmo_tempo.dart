// Valeur de chaque symbole en « temps » (1 temps = une noire).
const Map<String, double> valeurs = {
  'R': 4,    // ronde
  'B': 2,    // blanche
  'N': 1,    // noire
  'C': 0.5,  // croche
  'D': 0.25, // double croche
  '_': 1,    // silence
};



void main(List<String> args) {
  final int bpm = args.isNotEmpty ? int.parse(args[0]) : 100;
  final String motif = args.length > 1 ? args[1] : 'N C C N';
  final double msParTemps = tempoEnMilliSecondes(bpm);

  // met dans les argument motif dans un tableau
  List<String> motifTab = motif.split(' ');
  List<double> tempsTab ;

  //vérifie si tout les argument sont bon
  for (var i = 0 ; i > motifTab.length; i++){
    if (motifTab[i] == null){
      motifTab[i] = '_';
    }
      
  }


  // À compléter : découper `motif`, calculer, puis afficher le tableau.
  // Rappels Dart :
  //   motif.split(' ')  -> List<String>
  //   valeurs[symbole]  -> double?  (null si le symbole est inconnu)
  //   symbole.toStringAsFixed(1)    -> 1 décimale
  //   chaine.padLeft(n)             -> aligner les colonnes
}

double tempoEnSecondes(int bpm) {
  return 60/bpm;
}

double tempoEnMilliSecondes(int bpm) {
  return 6000/bpm;
}