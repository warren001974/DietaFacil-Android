package es.dietafacil.paneles;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.print.PrintAttributes;
import android.print.PrintManager;
import android.util.AtomicFile;
import android.view.View;
import android.view.WindowInsets;
import android.webkit.*;
import android.widget.FrameLayout;
import android.widget.Toast;
import androidx.webkit.WebViewAssetLoader;
import org.json.JSONObject;
import java.io.*;
import java.nio.charset.StandardCharsets;

public final class MainActivity extends Activity {
    private static final String HOST="appassets.androidplatform.net", BASE="https://"+HOST+"/assets/www/";
    private static final int PICK=91, EXPORT=92, MAX=32*1024*1024;
    private WebView web, printWeb; private ValueCallback<Uri[]> chooser; private String pendingExport;
    private AtomicFile state; private FrameLayout root;
    @Override public void onCreate(Bundle b){super.onCreate(b);
        state=new AtomicFile(new File(getFilesDir(),"biblioteca.json"));
        if(android.os.Build.VERSION.SDK_INT>=30)getWindow().setDecorFitsSystemWindows(false);
        root=new FrameLayout(this);root.setBackgroundColor(Color.rgb(245,241,233));setContentView(root);
        root.setOnApplyWindowInsetsListener((v,in)->{if(android.os.Build.VERSION.SDK_INT>=30){android.graphics.Insets a=in.getInsets(WindowInsets.Type.systemBars()|WindowInsets.Type.displayCutout()|WindowInsets.Type.ime());v.setPadding(a.left,a.top,a.right,a.bottom);}return in;});root.requestApplyInsets();
        web=new WebView(this);web.setBackgroundColor(Color.rgb(245,241,233));root.addView(web,new FrameLayout.LayoutParams(-1,-1));
        WebSettings s=web.getSettings();s.setJavaScriptEnabled(true);s.setTextZoom(100);s.setDomStorageEnabled(true);s.setAllowFileAccess(false);s.setAllowContentAccess(true);s.setAllowFileAccessFromFileURLs(false);s.setAllowUniversalAccessFromFileURLs(false);s.setMixedContentMode(WebSettings.MIXED_CONTENT_NEVER_ALLOW);s.setUseWideViewPort(true);s.setLoadWithOverviewMode(false);s.setSupportZoom(false);s.setJavaScriptCanOpenWindowsAutomatically(false);
        WebViewAssetLoader loader=new WebViewAssetLoader.Builder().addPathHandler("/assets/",new WebViewAssetLoader.AssetsPathHandler(this)).build();
        web.setWebViewClient(new WebViewClient(){
            @Override public WebResourceResponse shouldInterceptRequest(WebView v,WebResourceRequest req){Uri u=req.getUrl();if(allowed(u)){WebResourceResponse res=loader.shouldInterceptRequest(u);if(res!=null){if(u.getPath()!=null&&u.getPath().endsWith(".js"))res.setMimeType("application/javascript");return res;}}return new WebResourceResponse("text/plain","UTF-8",403,"Blocked",java.util.Collections.emptyMap(),new ByteArrayInputStream(new byte[0]));}
            @Override public boolean shouldOverrideUrlLoading(WebView v,WebResourceRequest req){return !allowed(req.getUrl());}
        });
        web.setWebChromeClient(new WebChromeClient(){@Override public boolean onShowFileChooser(WebView w,ValueCallback<Uri[]> cb,FileChooserParams p){if(chooser!=null)chooser.onReceiveValue(null);chooser=cb;Intent i=new Intent(Intent.ACTION_OPEN_DOCUMENT).setType("*/*").addCategory(Intent.CATEGORY_OPENABLE);try{startActivityForResult(i,PICK);}catch(Exception e){chooser.onReceiveValue(null);chooser=null;toast("No se puede abrir el selector de archivos.");}return true;}});
        web.addJavascriptInterface(new Bridge(),"DFAndroid");web.loadUrl(BASE+"index.html");
    }
    private boolean allowed(Uri u){return "https".equals(u.getScheme())&&HOST.equals(u.getHost())&&u.getPath()!=null&&u.getPath().startsWith("/assets/www/");}
    private void toast(String msg){runOnUiThread(()->Toast.makeText(this,msg,Toast.LENGTH_LONG).show());}
    private final class Bridge {
        @JavascriptInterface public synchronized String load(){try{if(!state.getBaseFile().exists()&&!new File(state.getBaseFile()+".bak").exists())return "null";byte[] b=state.readFully();if(b.length>MAX)throw new IOException();String json=new String(b,StandardCharsets.UTF_8);new JSONObject(json);return json;}catch(Exception e){return "ERROR";}}
        @JavascriptInterface public synchronized boolean save(String json){FileOutputStream stream=null;try{byte[] bytes=json.getBytes(StandardCharsets.UTF_8);if(bytes.length>MAX)return false;new JSONObject(json);stream=state.startWrite();stream.write(bytes);state.finishWrite(stream);return true;}catch(Exception e){if(stream!=null)state.failWrite(stream);return false;}}
        @JavascriptInterface public void exportJson(String json){if(json==null||json.length()>MAX)return;runOnUiThread(()->{if(pendingExport!=null){toast("Hay una exportación pendiente.");return;}pendingExport=json;Intent i=new Intent(Intent.ACTION_CREATE_DOCUMENT).setType("application/json").addCategory(Intent.CATEGORY_OPENABLE).putExtra(Intent.EXTRA_TITLE,"DIETA_FACIL_COPIA_MENUS.json");try{startActivityForResult(i,EXPORT);}catch(Exception e){pendingExport=null;toast("No se puede abrir el selector de archivos.");}});}
        @JavascriptInterface public void print(String html,String name){if(html==null||html.length()>2_000_000){toast("Documento demasiado grande.");return;}runOnUiThread(()->printHtml(html,name));}
    }
    private void printHtml(String html,String name){
        if(printWeb!=null){toast("Ya hay una impresión abierta.");return;}printWeb=new WebView(this);final WebView p=printWeb;p.getSettings().setJavaScriptEnabled(false);p.getSettings().setBlockNetworkLoads(true);p.getSettings().setAllowFileAccess(false);p.getSettings().setAllowContentAccess(false);
        p.setWebViewClient(new WebViewClient(){boolean started;@Override public void onPageFinished(WebView v,String url){if(started||p!=printWeb)return;started=true;try{PrintManager pm=(PrintManager)getSystemService(PRINT_SERVICE);android.print.PrintDocumentAdapter delegate=p.createPrintDocumentAdapter(name);android.print.PrintDocumentAdapter adapter=new android.print.PrintDocumentAdapter(){@Override public void onStart(){delegate.onStart();}@Override public void onLayout(PrintAttributes oldA,PrintAttributes newA,android.os.CancellationSignal c,LayoutResultCallback cb,Bundle extras){delegate.onLayout(oldA,newA,c,cb,extras);}@Override public void onWrite(android.print.PageRange[] pages,android.os.ParcelFileDescriptor dest,android.os.CancellationSignal c,WriteResultCallback cb){delegate.onWrite(pages,dest,c,cb);}@Override public void onFinish(){delegate.onFinish();runOnUiThread(()->{if(printWeb==p){printWeb=null;p.destroy();}});}};pm.print(name,adapter,new PrintAttributes.Builder().setMediaSize(PrintAttributes.MediaSize.ISO_A4).build());}catch(Exception e){printWeb=null;p.destroy();toast("No se ha podido abrir la impresión.");}}});p.loadDataWithBaseURL(null,html,"text/html","UTF-8",null);
    }
    @Override protected void onActivityResult(int request,int result,Intent data){super.onActivityResult(request,result,data);Uri uri=result==RESULT_OK&&data!=null?data.getData():null;if(request==PICK&&chooser!=null){chooser.onReceiveValue(uri==null?null:new Uri[]{uri});chooser=null;}if(request==EXPORT){String text=pendingExport;pendingExport=null;if(uri!=null&&text!=null){try(OutputStream out=getContentResolver().openOutputStream(uri,"wt")){if(out==null)throw new IOException();out.write(text.getBytes(StandardCharsets.UTF_8));toast("Copia de menús guardada.");}catch(Exception e){toast("No se ha podido guardar la copia.");}}}}
    @Override public void onBackPressed(){web.evaluateJavascript("typeof DFAndroidBack==='function' && DFAndroidBack()",value->{if(!"true".equals(value))finish();});}
    @Override protected void onDestroy(){if(chooser!=null)chooser.onReceiveValue(null);if(web!=null){web.removeJavascriptInterface("DFAndroid");web.destroy();}if(printWeb!=null){printWeb.destroy();printWeb=null;}super.onDestroy();}
}
