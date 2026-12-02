package com.anempire.philosophia;
import android.content.*;
import org.json.*;
import java.time.*;
import java.io.*;
import java.nio.charset.StandardCharsets;
final class Store {
 final SharedPreferences p; final JSONArray quotes; final Context c;
 Store(Context c){this.c=c;p=c.getSharedPreferences("philosophia",0);try(InputStream in=c.getAssets().open("quotes.json")){ByteArrayOutputStream out=new ByteArrayOutputStream();byte[] b=new byte[4096];int n;while((n=in.read(b))!=-1)out.write(b,0,n);quotes=new JSONArray(out.toString(StandardCharsets.UTF_8.name()));}catch(Exception e){throw new IllegalStateException(e);} rollover();}
 void rollover(){String d=LocalDate.now().toString();if(!p.contains("firstDate"))p.edit().putString("firstDate",d).apply();if(!d.equals(p.getString("date","")))p.edit().putString("date",d).putInt("stage",0).putLong("last",0).putLong("snooze",0).putBoolean("seen",false).apply();}
 JSONObject quote(){rollover();return quotes.optJSONObject(Learning.index(LocalDate.parse(p.getString("firstDate",LocalDate.now().toString())),LocalDate.now(),quotes.length()));}
 String q(String k){return quote().optString(k);}
 int stage(){rollover();return p.getInt("stage",0);}
 boolean allDay(){return p.getBoolean("allDay",false);}
 void advance(){int s=stage();if(s<4){p.edit().putInt("stage",s+1).apply();if(s==3&&!p.getBoolean("mastered-"+p.getString("date",""),false))p.edit().putBoolean("mastered-"+p.getString("date",""),true).putInt("total",p.getInt("total",0)+1).apply();}}
 void shown(){p.edit().putBoolean("seen",true).putLong("last",System.currentTimeMillis()).apply();}
 void snooze(){p.edit().putLong("snooze",System.currentTimeMillis()+15*60000L).apply();}
}
