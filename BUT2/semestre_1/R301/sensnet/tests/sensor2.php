<?php

$json = $_REQUEST['data']; 


$data = json_decode($json);

echo "<table border='1'>\n";

foreach($data as $key => $value) {
    echo "<tr>";
    echo "<td>" . $key . "</td>";
    echo "<td>" . $value . "</td>";
    echo "</tr>\n";
}


echo "</table>\n";
?>