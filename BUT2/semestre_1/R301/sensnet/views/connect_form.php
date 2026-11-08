<?php include VIEWS_DIR . "/header.php"; ?>

<form action="/connect" method="post">
  <label>email :</label>
  <input type="text" name="email" required><br>
  <label>password :</label>
  <input type="password" id="password" name="password"><br>
  <input type="submit" value="Valider"><br>
</form>

<?php include VIEWS_DIR . "/footer.html"; ?>
