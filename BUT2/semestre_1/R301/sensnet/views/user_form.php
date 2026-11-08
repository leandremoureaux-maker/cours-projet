<?php include VIEWS_DIR . "/header.php"; ?>
<form method="post">
  <label for="fn">First name:</label><br>

  <input type="text" id="fname" name="firstname"><br>
  <label for="ln">Last name:</label><br>

  <input type="text" id="lname" name="lastname"><br>
  <label for="email">Email:</label><br>

  <input type="text" id="email" name="email" pattern="*@*.*" required><br>
  <label for="pass">mdp:</label><br>

  <input type="password" id="pass" name="password">
  <br><br><br>
 
 <input type="submit" value="Submit">
</form> 


<?php include VIEWS_DIR . "/footer.html"; ?>