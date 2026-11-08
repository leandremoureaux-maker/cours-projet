<?php
$json = file_get_contents("test.json"); // string  
$data = json_decode($json); // map (dico)

foreach($data as $key => $value){
    echo "Cle : '" . $key . "' / Valeur : '" . $value . "' \n";
}
?>