package com.sadik.expensetracker;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.net.Uri;
import android.webkit.*;
import android.widget.Toast;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.os.Environment;
import android.provider.MediaStore;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;

public class MainActivity extends Activity {
  private WebView web;
  private ValueCallback<Uri[]> chooser;
  private static final int PICK_FILE=200;
  @Override public void onCreate(Bundle state) { super.onCreate(state);
    web=new WebView(this); setContentView(web);
    web.getSettings().setJavaScriptEnabled(true);
    web.getSettings().setDomStorageEnabled(true);
    web.getSettings().setAllowFileAccess(false);
    web.getSettings().setAllowContentAccess(true);
    web.addJavascriptInterface(new Object(){
      @JavascriptInterface public void saveText(String text){runOnUiThread(()->{
        try {
          ContentValues values=new ContentValues();
          values.put(MediaStore.Downloads.DISPLAY_NAME,"expenses-"+System.currentTimeMillis()+".txt");
          values.put(MediaStore.Downloads.MIME_TYPE,"text/plain");
          values.put(MediaStore.Downloads.RELATIVE_PATH,Environment.DIRECTORY_DOWNLOADS);
          Uri uri=getContentResolver().insert(MediaStore.Downloads.EXTERNAL_CONTENT_URI,values);
          if(uri==null)throw new Exception("Cannot create file");
          try(OutputStream stream=getContentResolver().openOutputStream(uri)) {stream.write(text.getBytes(StandardCharsets.UTF_8));}
          Toast.makeText(MainActivity.this,"Backup saved to Downloads",Toast.LENGTH_LONG).show();
        } catch(Exception e){Toast.makeText(MainActivity.this,"Export failed: "+e.getMessage(),Toast.LENGTH_LONG).show();}
      });}
    },"AndroidBackup");
    web.setWebChromeClient(new WebChromeClient(){@Override public boolean onShowFileChooser(WebView view,ValueCallback<Uri[]> callback,FileChooserParams params){
      if(chooser!=null)chooser.onReceiveValue(null);chooser=callback;
      Intent intent=new Intent(Intent.ACTION_OPEN_DOCUMENT);intent.addCategory(Intent.CATEGORY_OPENABLE);intent.setType("text/plain");
      startActivityForResult(intent,PICK_FILE);return true;
    }});
    web.setWebViewClient(new WebViewClient(){
      @Override public WebResourceResponse shouldInterceptRequest(WebView view,WebResourceRequest request){
        Uri uri=request.getUrl();
        if("appassets.androidplatform.net".equals(uri.getHost()) && "/assets/index.html".equals(uri.getPath())){
          try{return new WebResourceResponse("text/html","UTF-8",getAssets().open("index.html"));}catch(Exception ignored){}
        }
        return super.shouldInterceptRequest(view,request);
      }
    });
    web.loadUrl("https://appassets.androidplatform.net/assets/index.html");
  }
  @Override protected void onActivityResult(int req,int result,Intent data){super.onActivityResult(req,result,data);
    if(req==PICK_FILE && chooser!=null){chooser.onReceiveValue(result==RESULT_OK && data!=null && data.getData()!=null?new Uri[]{data.getData()}:null);chooser=null;}
  }
  @Override public void onBackPressed(){if(web.canGoBack())web.goBack();else super.onBackPressed();}
}
