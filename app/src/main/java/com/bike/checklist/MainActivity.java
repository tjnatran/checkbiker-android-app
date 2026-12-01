package com.bike.checklist;
import android.app.Activity;
import android.os.Bundle;
import android.webkit.*;
import android.net.Uri;
import android.widget.LinearLayout;
import android.widget.Button;
import java.io.*;
public class MainActivity extends Activity {
 private WebView web;
 private static final String PATH="/forms/d/e/1FAIpQLScmaV-bHh-iHCyQfWYa5TemSxPoogeMuWvcR6MRQnNehQMwwQ/";
 private static final String BASE="https://docs.google.com"+PATH+"viewform";
 private boolean allowed(String url){Uri u=Uri.parse(url);return "https".equals(u.getScheme())&&"docs.google.com".equals(u.getHost())&&u.getPath()!=null&&u.getPath().startsWith(PATH);}
 @Override public void onCreate(Bundle state){super.onCreate(state); LinearLayout layout=new LinearLayout(this);layout.setOrientation(1);layout.setFitsSystemWindows(true);Button home=new Button(this);home.setText("Bike Checklist - Mo bieu mau");layout.addView(home);web=new WebView(this);layout.addView(web,new LinearLayout.LayoutParams(-1,0,1));setContentView(layout);web.getSettings().setJavaScriptEnabled(true);web.getSettings().setDomStorageEnabled(true);web.getSettings().setAllowFileAccess(false);web.getSettings().setAllowContentAccess(false);web.setWebChromeClient(new WebChromeClient());web.setWebViewClient(new WebViewClient(){@Override public boolean shouldOverrideUrlLoading(WebView v,WebResourceRequest r){return !allowed(r.getUrl().toString());}@Override public void onPageFinished(WebView v,String url){if(!allowed(url))return;try(InputStream in=getAssets().open("checklist.js");ByteArrayOutputStream out=new ByteArrayOutputStream()){byte[] b=new byte[4096];int n;while((n=in.read(b))!=-1)out.write(b,0,n);v.evaluateJavascript(out.toString("UTF-8"),null);}catch(IOException e){android.widget.Toast.makeText(MainActivity.this,"Cannot load checklist",1).show();}}});home.setOnClickListener(v->new android.app.AlertDialog.Builder(this).setMessage("Mo lai bieu mau? Du lieu chua gui co the mat.").setPositiveButton("Mo",(d,w)->web.loadUrl(BASE)).setNegativeButton("Huy",null).show());web.loadUrl(BASE);}
}
