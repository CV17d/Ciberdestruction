import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpServer;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GameServer {
    public static void main(String[] args) throws IOException {
        int port = 8080;
        HttpServer server = HttpServer.create(new InetSocketAddress(port), 0);
        
        server.createContext("/", new MenuEndpointHandler());
        server.createContext("/combat", new CombatEndpointHandler());
        server.createContext("/img", new ImageEndpointHandler());
        // NUEVA RUTA: Sirve los archivos de audio locales
        server.createContext("/audio", new AudioEndpointHandler());
        
        server.setExecutor(null);
        server.start();
        
        System.out.println("[SISTEMA ONLINE] Motor Ciberdestruction (Con Audio Activo) inicializado.");
        System.out.println("Abre tu navegador en: http://localhost:8080/");
    }

    // --- MANEJADOR DE IMÁGENES ---
    static class ImageEndpointHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            String path = exchange.getRequestURI().getPath();
            String filename = path.substring(path.lastIndexOf('/') + 1);
            File imageFile = new File(filename);
            
            if (imageFile.exists() && imageFile.isFile()) {
                exchange.getResponseHeaders().set("Content-Type", "image/png");
                exchange.sendResponseHeaders(200, imageFile.length());
                try (OutputStream os = exchange.getResponseBody();
                     FileInputStream fs = new FileInputStream(imageFile)) {
                    byte[] buffer = new byte[8192];
                    int count;
                    while ((count = fs.read(buffer)) != -1) {
                        os.write(buffer, 0, count);
                    }
                }
            } else {
                exchange.sendResponseHeaders(404, -1);
            }
        }
    }

    // --- MANEJADOR DE AUDIO ---
    static class AudioEndpointHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            String path = exchange.getRequestURI().getPath();
            String filename = path.substring(path.lastIndexOf('/') + 1);
            File audioFile = new File(filename);
            
            if (audioFile.exists() && audioFile.isFile()) {
                exchange.getResponseHeaders().set("Content-Type", "audio/mpeg");
                exchange.sendResponseHeaders(200, audioFile.length());
                try (OutputStream os = exchange.getResponseBody();
                     FileInputStream fs = new FileInputStream(audioFile)) {
                    byte[] buffer = new byte[8192];
                    int count;
                    while ((count = fs.read(buffer)) != -1) {
                        os.write(buffer, 0, count);
                    }
                }
            } else {
                exchange.sendResponseHeaders(404, -1);
            }
        }
    }

    // --- MANEJADOR DEL MENÚ VISUAL ---
    static class MenuEndpointHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            String htmlResponse = generateMenuHtml();
            sendHttpResponse(exchange, htmlResponse);
        }
        private String generateMenuHtml() {
            return "<html><head><meta charset='UTF-8'><title>Ciberdestruction</title>" +
                   "<style>" +
                   "body { margin: 0; padding: 20px; background-color: #050510; background-image: url('/img/fondo.jpg.png'); background-size: cover; background-position: center; background-attachment: fixed; color: #00ffcc; font-family: 'Courier New', monospace; text-align: center; }" +
                   ".card { background: rgba(5, 10, 20, 0.95); border: 2px solid #00ffcc; box-shadow: 0 0 30px rgba(0,255,204,0.5); padding: 30px; border-radius: 8px; max-width: 800px; margin: auto; transition: transform 0.3s; }" +
                   ".glitch { font-size: 3.5em; font-weight: bold; text-transform: uppercase; text-shadow: 4px 4px #ff0055, -4px -4px #00ffcc; margin-bottom: 20px; animation: textGlitch 2.5s infinite; letter-spacing: 5px; color: white; }" +
                   "@keyframes textGlitch { 0% { transform: translate(0) } 10% { transform: translate(-3px, 3px) } 20% { transform: translate(3px, -3px) } 30% { transform: translate(0) } 100% { transform: translate(0) } }" +
                   ".subtitle { color: #ffeb3b; border-bottom: 1px dashed #444; padding-bottom: 5px; text-align: left; margin-top: 25px; }" +
                   "input[type=radio], input[type=checkbox] { display: none; }" +
                   ".selection-grid { display: flex; flex-wrap: wrap; gap: 15px; justify-content: center; margin-top: 15px; }" +
                   ".char-card { cursor: pointer; border: 2px solid transparent; border-radius: 8px; padding: 10px; background: rgba(255,255,255,0.05); transition: 0.3s; width: 140px; }" +
                   ".char-card img { width: 120px; height: 120px; object-fit: contain; border-radius: 5px; filter: grayscale(50%); transition: 0.3s; }" +
                   "input[type=radio]:checked + .char-card { border-color: #00ffcc; background: rgba(0, 255, 204, 0.2); box-shadow: 0 0 20px #00ffcc; transform: translateY(-5px); }" +
                   "input[type=radio]:checked + .char-card img { filter: grayscale(0%); }" +
                   ".item-card { cursor: pointer; border: 2px dashed #555; border-radius: 8px; padding: 10px; background: rgba(0,0,0,0.5); transition: 0.3s; width: 100px; }" +
                   ".item-card img { width: 80px; height: 80px; object-fit: contain; opacity: 0.5; transition: 0.3s; }" +
                   "input[type=checkbox]:checked + .item-card { border-color: #ff0055; border-style: solid; background: rgba(255, 0, 85, 0.2); box-shadow: 0 0 15px #ff0055; transform: scale(1.05); }" +
                   "input[type=checkbox]:checked + .item-card img { opacity: 1; filter: drop-shadow(0 0 5px #ff0055); }" +
                   ".char-name { display: block; margin-top: 10px; font-weight: bold; font-size: 0.9em; }" +
                   "button { width: 100%; padding: 15px; margin-top: 30px; background-color: #ff0055; color: white; cursor: pointer; font-weight: bold; font-size: 1.2em; border: none; text-shadow: 0 0 5px white; border-radius: 5px; transition: 0.3s; }" +
                   "button:hover { background-color: #cc0044; box-shadow: 0 0 25px #ff0055; transform: scale(1.02); }" +
                   "</style></head><body>" +
                   
                   // AÑADIDO: Sonido de Inicio (Música de fondo)
                   // Autoplay al cargar la página (se usa el evento click en la página para evitar que el navegador lo bloquee).
                   "<audio id='bgMusic' src='/audio/inicio.mp3.mp3' loop autoplay></audio>" +
                   "<script>" +
                   "document.body.addEventListener('click', function() {" +
                   "  var bg = document.getElementById('bgMusic');" +
                   "  if (bg.paused) { bg.play(); }" +
                   "});" +
                   "</script>" +

                   "<div class='card'>" +
                   "<div class='glitch'>Ciberdestruction</div>" +
                   "<form action='/combat' method='GET'>" +
                   
                   "<h3 class='subtitle'>1. Selecciona tu Skin:</h3>" +
                   "<div class='selection-grid'>" +
                   "<label><input type='radio' name='hero' value='survivor' checked>" +
                   "<div class='char-card'><img src='/img/survivor.png.png'><span class='char-name'>Superviviente</span></div></label>" +
                   "<label><input type='radio' name='hero' value='android'>" +
                   "<div class='char-card'><img src='/img/android.png.png'><span class='char-name'>Ciber-Soldado</span></div></label>" +
                   "</div>" +
                   
                   "<h3 class='subtitle'>2. Arsenal de Combate:</h3>" +
                   "<div class='selection-grid'>" +
                   "<label><input type='checkbox' name='item' value='plasma'>" +
                   "<div class='item-card'><img src='/img/plasma.png.png'><span class='char-name'>Espada</span></div></label>" +
                   "<label><input type='checkbox' name='item' value='laser'>" +
                   "<div class='item-card'><img src='/img/laser.png.png'><span class='char-name'>Rifle</span></div></label>" +
                   "<label><input type='checkbox' name='item' value='exo'>" +
                   "<div class='item-card'><img src='/img/exo.png.png'><span class='char-name'>Exo-Traje</span></div></label>" +
                   "<label><input type='checkbox' name='item' value='shield'>" +
                   "<div class='item-card'><img src='/img/shield.png.png'><span class='char-name'>Escudo</span></div></label>" +
                   "<label><input type='checkbox' name='item' value='nano'>" +
                   "<div class='item-card'><img src='/img/nano.png.png'><span class='char-name'>Nanobots</span></div></label>" +
                   "</div>" +
                   
                   "<h3 class='subtitle'>3. Selecciona la Amenaza:</h3>" +
                   "<div class='selection-grid'>" +
                   "<label><input type='radio' name='level' value='1' checked>" +
                   "<div class='char-card'><img src='/img/drone.png.png'><span class='char-name'>Dron (Nvl 1)</span></div></label>" +
                   "<label><input type='radio' name='level' value='2'>" +
                   "<div class='char-card'><img src='/img/behemoth.png.png'><span class='char-name'>Behemoth Boss</span></div></label>" +
                   "</div>" +
                   "<button type='submit'>>> ENTRAR AL COMBATE <<</button>" +
                   "</form></div></body></html>";
        }
    }

    // --- MANEJADOR DE COMBATE ---
    static class CombatEndpointHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            String query = exchange.getRequestURI().getQuery();
            Map<String, List<String>> params = parseQueryParamsArray(query);
            String heroStr = params.containsKey("hero") ? params.get("hero").get(0) : "survivor";
            String levelStr = params.containsKey("level") ? params.get("level").get(0) : "1";
            Hero activeHero = HeroFactory.createHero(heroStr);
            if (params.containsKey("item")) {
                for (String itemStr : params.get("item")) {
                    activeHero = EquipmentFactory.equipItem(activeHero, itemStr);
                }
            }
            Enemy opponent = EnemyFactory.createEnemy(levelStr);
            
            // Calculamos el log del combate y quién ganó ("gana" o "pierde")
            String[] combatRes = simulateCombatSequence(activeHero, opponent);
            String combatResultLog = combatRes[0];
            String matchStatus = combatRes[1];

            String heroImgFile = heroStr.equals("android") ? "android.png.png" : "survivor.png.png";
            String enemyImgFile = levelStr.equals("2") ? "behemoth.png.png" : "drone.png.png";
            String htmlResponse = generateCombatHtml(activeHero, opponent, combatResultLog, heroImgFile, enemyImgFile, matchStatus);
            sendHttpResponse(exchange, htmlResponse);
        }

        private String[] simulateCombatSequence(Hero hero, Enemy enemy) {
            StringBuilder log = new StringBuilder();
            log.append("<div class='battle-log'>");
            
            double heroHp = hero.getHealthPoints();
            double enemyHp = enemy.getHealthPoints();
            int turn = 1;
            double heroDmg = hero.getAttackDamage();
            double enemyBaseDmg = enemy.getAttackDamage();
            double enemyNetDmg = Math.max(enemyBaseDmg * 0.1, enemyBaseDmg - (hero.getDefense() * 0.5));
            String status = "pierde";

            while (heroHp > 0 && enemyHp > 0) {
                log.append("<p class='turn'><strong>[ TURNO ").append(turn).append(" ]</strong></p>");
                
                enemyHp -= heroDmg;
                log.append("<p class='hero-action'>▶ ").append(hero.performAttack())
                   .append(" (<span class='dmg'>-").append(heroDmg).append("</span> pts dmj). ")
                   .append("CPU enemiga: <span class='hp'>").append(Math.max(0, enemyHp)).append("</span></p>");
                
                if (enemyHp <= 0) {
                    log.append("<h2 class='victory'>¡SISTEMA ENEMIGO DESTRUIDO!</h2>");
                    status = "gana";
                    break;
                }
                heroHp -= enemyNetDmg;
                log.append("<p class='enemy-action'>▶ El ").append(enemy.getName()).append(" ataca violentamente. ")
                   .append("Recibes <span class='dmg'>-").append(enemyNetDmg).append("</span> dmg netos. ")
                   .append("Tu salud: <span class='hp'>").append(Math.max(0, heroHp)).append("</span></p>");
                if (heroHp <= 0) {
                    log.append("<h2 class='defeat'>¡SEÑAL PERDIDA. HAS FRACASADO!</h2>");
                    status = "pierde";
                    break;
                }
                turn++;
            }
            log.append("</div>");
            return new String[]{log.toString(), status};
        }

        private String generateCombatHtml(Hero hero, Enemy enemy, String log, String heroImg, String enemyImg, String matchStatus) {
            // Evaluamos el archivo de sonido basado en el resultado
            String audioFile = matchStatus.equals("gana") ? "gana.mp3.mp3" : "pierde.mp3.mp3";
            
            return "<html><head><meta charset='UTF-8'><title>Resultado de Batalla</title>" +
                   "<style>" +
                   "body { margin: 0; padding: 20px; background-color: #050510; background-image: url('/img/fondo.jpg.png'); background-size: cover; background-position: center; background-attachment: fixed; color: #00ffcc; font-family: 'Courier New', monospace; }" +
                   ".card { background: rgba(5, 10, 20, 0.95); border: 2px solid #ff0055; padding: 25px; border-radius: 8px; max-width: 900px; margin: auto; box-shadow: 0 0 30px rgba(255,0,85,0.6); }" +
                   ".flex-container { display: flex; justify-content: space-around; gap: 20px; text-align: center; margin-bottom: 20px; }" +
                   ".fighter-box { width: 45%; padding: 15px; border: 1px dashed #00ffcc; background: rgba(10, 15, 30, 0.8); border-radius: 8px; }" +
                   ".hero-img { width: 160px; height: 160px; object-fit: contain; filter: drop-shadow(0 0 10px #00ffcc); margin-bottom: 10px; animation: hoverMe 3s infinite ease-in-out; border-bottom: 3px solid #00ffcc; padding-bottom: 10px; }" +
                   ".enemy-img { width: 180px; height: 160px; object-fit: contain; filter: drop-shadow(0 0 10px #ff0055); margin-bottom: 10px; animation: glitchMe 1.5s infinite; border-bottom: 3px solid #ff0055; padding-bottom: 10px; }" +
                   "@keyframes hoverMe { 0% { transform: translateY(0px); } 50% { transform: translateY(-10px); } 100% { transform: translateY(0px); } }" +
                   "@keyframes glitchMe { 0% { transform: translate(0) } 25% { transform: translate(-3px, 3px) } 50% { transform: translate(0) } 75% { transform: translate(3px, -3px) } 100% { transform: translate(0) } }" +
                   ".stats { text-align: left; padding-left: 10px; }" +
                   ".battle-log { margin-top: 10px; border-top: 2px dashed #ff0055; border-bottom: 2px dashed #ff0055; padding: 15px; background: rgba(0,0,0,0.8); height: 350px; overflow-y: scroll; }" +
                   ".turn { color: #ffeb3b; margin-top: 20px; text-transform: uppercase; }" +
                   ".hero-action { color: #00ffcc; line-height: 1.5; font-size: 15px; }" +
                   ".enemy-action { color: #ff5555; line-height: 1.5; font-size: 15px; }" +
                   ".dmg { color: #ffeb3b; font-weight: bold; }" +
                   ".hp { color: #4caf50; font-weight: bold; }" +
                   ".victory { color: #00ffcc; text-align: center; text-shadow: 0 0 15px #00ffcc; animation: hoverMe 1.5s infinite; margin-top: 30px; }" +
                   ".defeat { color: #ff0055; text-align: center; text-shadow: 0 0 15px #ff0055; animation: hoverMe 1.5s infinite; margin-top: 30px; }" +
                   ".btn { display: block; text-align: center; text-decoration: none; padding: 15px; background-color: transparent; color: #ffeb3b; border: 2px dashed #ffeb3b; font-weight: bold; margin-top: 20px; transition: all 0.3s; }" +
                   ".btn:hover { background-color: #ffeb3b; color: #000; box-shadow: 0 0 20px #ffeb3b; border-style: solid; }" +
                   "</style></head><body>" +
                   
                   // AÑADIDO: Reproducción de sonido automático
                   "<audio src='/audio/" + audioFile + "' autoplay></audio>" +
                   
                   "<div class='card'>" +
                   "<h1 style='text-align: center; color: #ff0055; text-shadow: 0 0 10px #ff0055;'>[ RESOLUCIÓN DEL ENCUENTRO ]</h1>" +
                   "<div class='flex-container'>" +
                   
                   "<div class='fighter-box'>" +
                   "<img src='/img/" + heroImg + "' class='hero-img' alt='Héroe'>" +
                   "<h3 style='color: #00ffcc; margin-top: 5px;'>" + hero.getDescription() + "</h3>" +
                   "<div class='stats'>" +
                   "<p>🗡️ Daño: <span class='hp'>" + hero.getAttackDamage() + "</span></p>" +
                   "<p>🛡️ Defensa: <span class='hp'>" + hero.getDefense() + "</span></p>" +
                   "<p>❤️ Vida: <span class='hp'>" + hero.getHealthPoints() + "</span></p>" +
                   "</div></div>" +
                   
                   "<div class='fighter-box' style='border-color: #ff0055;'>" +
                   "<img src='/img/" + enemyImg + "' class='enemy-img' alt='Enemigo'>" +
                   "<h3 style='color: #ff0055; margin-top: 5px;'>" + enemy.getName() + "</h3>" +
                   "<div class='stats'>" +
                   "<p>💥 Daño: <span class='dmg'>" + enemy.getAttackDamage() + "</span></p>" +
                   "<p>❤️ Vida: <span class='dmg'>" + enemy.getHealthPoints() + "</span></p>" +
                   "</div></div>" +
                   "</div>" + 
                   
                   "<h3 style='text-align:center; color: white;'>>> REGISTRO DE EVENTOS <<</h3>" +
                   log +
                   "<a href='/' class='btn'>RETORNAR A LA BASE</a>" +
                   "</div></body></html>";
        }
        private Map<String, List<String>> parseQueryParamsArray(String query) {
            Map<String, List<String>> queryParameters = new HashMap<>();
            if (query == null) return queryParameters;
            for (String param : query.split("&")) {
                String[] pair = param.split("=");
                if (pair.length > 1) {
                    queryParameters.putIfAbsent(pair[0], new ArrayList<>());
                    queryParameters.get(pair[0]).add(pair[1]);
                }
            }
            return queryParameters;
        }
    }
    private static void sendHttpResponse(HttpExchange exchange, String html) throws IOException {
        exchange.getResponseHeaders().set("Content-Type", "text/html; charset=UTF-8");
        byte[] bytes = html.getBytes("UTF-8");
        exchange.sendResponseHeaders(200, bytes.length);
        try (OutputStream os = exchange.getResponseBody()) {
            os.write(bytes);
        }
    }
}
