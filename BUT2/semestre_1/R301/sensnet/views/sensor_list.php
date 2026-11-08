<?php include VIEWS_DIR . "/header.php"; ?>

<div class="conteneur-capteurs">
    <h2>Mes Capteurs</h2>

    <?php if (isset($sensors) && !empty($sensors)): ?>
        <table border="1">
            <thead>
                <tr>
                    <th>ID Capteur</th>
                    <th>Longitude</th>
                    <th>Latitude</th>
                    <th>Altitude</th>
                </tr>
            </thead>
            <tbody>
                <?php foreach ($sensors as $sensor): ?>
                    <tr>
                        <td><?= htmlspecialchars((string)$sensor->__get('suid')) ?></td>
                        <td><?= htmlspecialchars((string)$sensor->__get('longitude')) ?></td>
                        <td><?= htmlspecialchars((string)$sensor->__get('latitude')) ?></td>
                        <td><?= htmlspecialchars((string)$sensor->__get('altitude')) ?></td>
                    </tr>
                <?php endforeach; ?>
            </tbody>
        </table>
    <?php else: ?>
        <p>Vous n'avez enregistré aucun capteur pour le moment.</p>
    <?php endif; ?>
    <a href="add_sensor" class="btn">ajouter</a>
</div>

<?php include VIEWS_DIR . "/footer.html"; ?>