package fr.alex.delphinegame;
import android.app.Activity;
import android.os.Bundle;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import java.io.*;
import java.net.*;
import java.util.regex.*;
public class Main extends Activity {
  static final String SOURCE = "https://raw.githubusercontent.com/xertos3d/delphine-game/main/index.html";
  static final String CDN = "https://cdnjs.cloudflare.com/ajax/libs/three.js/r128/three.min.js";
  private WebView web;
  @Override protected void onCreate(Bundle b) {
    super.onCreate(b);
    web = new WebView(this);
    web.setBackgroundColor(0xff0d1b2a);
    web.getSettings().setJavaScriptEnabled(true);
    web.getSettings().setDomStorageEnabled(true);
    web.getSettings().setTextZoom(100);
    web.addJavascriptInterface(this, "Android");
    setContentView(web);
    getWindow().addFlags(android.view.WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON); // l'écran reste allumé pendant la course
    load();
  }
  // la version téléchargée ne sert que si elle est plus récente que celle de l'APK
  private String current() {
    try {
      String apk = read(getAssets().open("index.html"));
      File f = new File(getFilesDir(), "index.html");
      if (f.exists()) { String dl = read(new FileInputStream(f)); if (version(dl) > version(apk)) return dl; }
      return apk;
    } catch (IOException e) { return "Erreur de lecture du jeu."; }
  }
  private void load() {
    web.loadDataWithBaseURL("file:///android_asset/index.html", current().replace(CDN, "three.min.js"), "text/html", "UTF-8", null);
  }
  static String read(InputStream in) throws IOException {
    ByteArrayOutputStream out = new ByteArrayOutputStream();
    byte[] buf = new byte[8192]; int n;
    while ((n = in.read(buf)) > 0) { out.write(buf, 0, n); if (out.size() > 4000000) throw new IOException("trop gros"); }
    in.close();
    return out.toString("UTF-8");
  }
  static int version(String html) {
    Matcher m = Pattern.compile("const VERSION=(\\d{1,9})").matcher(html);
    return m.find() ? Integer.parseInt(m.group(1)) : 0;
  }
  private void tell(final String t) {
    runOnUiThread(new Runnable() { public void run() { web.evaluateJavascript("updateResult('" + t + "')", null); } });
  }
  @JavascriptInterface public void update() {
    new Thread(new Runnable() { public void run() {
      try {
        HttpURLConnection c = (HttpURLConnection) new URL(SOURCE).openConnection();
        c.setConnectTimeout(10000); c.setReadTimeout(20000); c.setUseCaches(false);
        if (c.getResponseCode() != 200) { tell("Mise à jour introuvable."); return; }
        String html = read(c.getInputStream());
        if (!html.trim().endsWith("</html>") || version(html) == 0) { tell("Fichier de mise à jour invalide."); return; }
        if (version(html) <= version(current())) { tell("Le jeu est déjà à jour."); return; }
        OutputStream o = new FileOutputStream(new File(getFilesDir(), "index.html"));
        o.write(html.getBytes("UTF-8")); o.close();
        runOnUiThread(new Runnable() { public void run() { load(); } });
      } catch (Exception e) { tell("Pas de connexion, réessayez."); }
    } }).start();
  }
  @Override public void onBackPressed() {
    web.evaluateJavascript("window.goBack ? goBack() : false", new android.webkit.ValueCallback<String>() {
      public void onReceiveValue(String v) { if (!"true".equals(v)) finish(); }
    });
  }
  @Override protected void onPause() { super.onPause(); web.onPause(); }
  @Override protected void onResume() { super.onResume(); web.onResume(); }
}
