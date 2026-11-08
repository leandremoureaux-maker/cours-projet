<?php include VIEWS_DIR . "/header.php"; ?>
 <form method="POST" action="/add_sensor">
  <label for="suid">nom du Sensor:</label>
  <input type="text" id="suid" name="suid"><br>
  <label for="long">longitude:</label>
  <input type="number" id="long" name="long"><br>
  <label for="lat">latitude:</label>
  <input type="number" id="lat" name="lat"><br>
  <label for="alt">altitude:</label>
  <input type="number" id="alt" name="alt"><br><br>
  <input type="submit" id="submit" name="submit">
</form> 
<?php include VIEWS_DIR . "/footer.html"; ?>