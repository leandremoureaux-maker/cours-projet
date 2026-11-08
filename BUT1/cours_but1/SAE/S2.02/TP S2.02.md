cd S2.02
source uv/bin/activate
jupyter-notebook --no-browser 2>&1 | grep -m 1 -o "http://localhost:8888/.*token=[^ ]*" | xargs -I {} chromium --kiosk --guest --enable-logging --v=1 --log-file=log.txt "https://moodle.univ-ubs.fr" "http://www.google.fr"  "{}" 