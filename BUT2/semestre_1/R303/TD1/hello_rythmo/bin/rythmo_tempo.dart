import 'dart:io';
// Valeur de chaque symbole en « temps » (1 temps = une noire).
const Map<String, double> valeurs = {
  'R': 4,    // ronde
  'B': 2,    // blanche
  'N': 1,    // noire
  'C': 0.5,  // croche
  'D': 0.25, // double croche
  '_': 1,    // silence
};

Map<String,String> son={
  'R': '/usr/share/sounds/ocean/stereo/bell.oga',    // ronde
  'B': '/usr/share/sounds/ocean/stereo/power-plug.oga',    // blanche
  'N': '/usr/share/sounds/ocean/stereo/trash-empty.oga',    // noire
  'C': '/usr/share/sounds/ocean/stereo/message-new-email.oga',  // croche
  'D': '/usr/share/sounds/ocean/stereo/audio-volume-change.oga', // double croche
  '_': '',    // silence
};



Future<void> main(List<String> args) async {
  final int bpm = args.isNotEmpty ? int.parse(args[0]) : 100;
  final String motif = args.length > 1 ? args[1] : 'N C C N';
  final double msParTemps = tempoEnMilliSecondes(bpm);

  List<String> motifTab = motif.split(' ');
  List<double> tempsTab = [];

  List<String> entete = ['n°', 'symbole', 'durée(ms)', 'départ(ms)'];
  List<List<String>> lignes = [];

  double departMs = 0.0;
  double totalTemps = 0.0;

  for (var i = 0; i < motifTab.length; i++) {
    final String symbole = motifTab[i];
    final double valeur = valeurs[symbole] ?? 1.0; 
    final double dureeMs = msParTemps * valeur;

    tempsTab.add(valeur);

    // On ajoute une ligne au tableau 
    lignes.add([
      '${i + 1}',
      symbole,
      dureeMs.toStringAsFixed(1),
      departMs.toStringAsFixed(1),
    ]);

    departMs += dureeMs;
    totalTemps += valeur;
  }

  // Affichage tabulate
  print('Rythmo — moteur de tempo');
  print('Tempo : $bpm bpm   (1 temps = ${msParTemps.toStringAsFixed(1)} ms)\n');
  print(tabulate(lignes, entete));
  print(
    'Total : ${motifTab.length} notes · '
    '${totalTemps.toStringAsFixed(1)} temps · '
    '${departMs.toStringAsFixed(1)} ms',
  );

  // Lecture des sons
  for (var i = 0; i < motifTab.length; i++) {
    await command(msParTemps * tempsTab[i], son[motifTab[i]]);
  }
}


double tempoEnMilliSecondes(int bpm) {
  return 60000/bpm;
}

// lance le process du son
Future<void> command(double temps,String? fichierSon) async {
  if (fichierSon != null) {
    jouerSon(fichierSon);
  }
  await Future.delayed(Duration(milliseconds: temps.round()));
}

//joue son
void jouerSon(String sonsKde) {
  Process.start('pw-play', [sonsKde]);
}




// https://github.com/arhamcode/print_table/blob/master/lib/print_table.dart
// under MIT license at the time
String tabulate(List<List<String>> models, List<String> header) { 
  var retString = '';
  var cols = header.length;
  var colLength = List<int>.filled(cols, 0);
  if (models.any((model) => model.length != cols)) {
    throw Exception('Column\'s no. of each model does not match.');
  }

  //preparing colLength.
  for (var i = 0; i < cols; i++) {
    var _chunk = <String>[];
    _chunk.add(header[i]);
    for (var model in models) {
      _chunk.add(model[i]);
    }
    colLength[i] = ([for (var c in _chunk) c.length]..sort()).last;
  }
  // here we got prepared colLength.

  String fillSpace(int maxSpace, String text) {
    return text.padLeft(maxSpace) + ' | ';
  }

  void addRow(List<String> model, List<List<String>> row) {
    var l = <String>[];
    for (var i = 0; i < cols; i++) {
      var max = colLength[i];
      l.add(fillSpace(max, model[i]));
    }
    row.add(l);
  }

  var rowList = <List<String>>[];
  addRow(header, rowList);
  var topBar = List<String>.generate(cols, (i) => '-' * colLength[i]);
  addRow(topBar, rowList);
  models.forEach((model) => addRow(model, rowList));
  rowList.forEach((row) {
    var rowText = row.join();
    rowText = rowText.substring(0, rowText.length - 2);
    retString += rowText + '\n';
  });

  return retString;

  // Copyright (c) 2019 BLeAmz

  // Permission is hereby granted, free of charge, to any person obtaining a copy
  // of this software and associated documentation files (the "Software"), to deal
  // in the Software without restriction, including without limitation the rights
  // to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
  // copies of the Software, and to permit persons to whom the Software is
  // furnished to do so, subject to the following conditions:

  // The above copyright notice and this permission notice shall be included in all
  // copies or substantial portions of the Software.

  // THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
  // IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
  // FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
  // AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
  // LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
  // OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
  // SOFTWARE.
}