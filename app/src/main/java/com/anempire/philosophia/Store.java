package com.anempire.philosophia;
import android.content.*;
import org.json.*;
import java.time.*;
import java.io.*;
import java.nio.charset.StandardCharsets;
final class Store {
 final SharedPreferences p; final JSONArray quotes; final Context c;
 Store(Context c){this.c=c;p=c.getSharedPreferences("philosophia",0);try(InputStream in=c.getAssets().open("quotes.json")){ByteArrayOutputStream out=new ByteArrayOutputStream();byte[] b=new byte[4096];int n;while((n=in.read(b))!=-1)out.write(b,0,n);quotes=new JSONArray(out.toString(StandardCharsets.UTF_8.name()));}catch(Exception e){throw new IllegalStateException(e);} rollover();}
 void rollover(){String d=LocalDate.now().toString();if(!p.contains("firstDate"))p.edit().putString("firstDate",d).apply();if(!d.equals(p.getString("date","")))p.edit().putString("date",d).putInt("stage",0).putLong("last",0).putLong("snooze",0).putLong("nextQuiz",0).putBoolean("seen",false).apply();}
 JSONObject quote(){rollover();return quotes.optJSONObject(Learning.index(LocalDate.parse(p.getString("firstDate",LocalDate.now().toString())),LocalDate.now(),quotes.length()));}
 JSONObject concept(){return Concepts.today(c,java.time.LocalDate.now().toEpochDay()-LocalDate.parse(p.getString("firstDate",LocalDate.now().toString())).toEpochDay());}
 boolean favorite(){return p.getBoolean("favorite-"+Learning.index(LocalDate.parse(p.getString("firstDate",LocalDate.now().toString())),LocalDate.now(),quotes.length()),false);}
 void toggleFavorite(){p.edit().putBoolean("favorite-"+Learning.index(LocalDate.parse(p.getString("firstDate",LocalDate.now().toString())),LocalDate.now(),quotes.length()),!favorite()).apply();}
 String journal(){return p.getString("journal-"+p.getString("date",""),"");}
 void journal(String text){rollover();p.edit().putString("journal-"+p.getString("date",""),text).apply();}
 void recordAnswer(boolean correct){p.edit().putInt("attempts",p.getInt("attempts",0)+1).putInt("correctAnswers",p.getInt("correctAnswers",0)+(correct?1:0)).apply();}
 String q(String k){return quote().optString(k);}
 int quoteIndex(){return Learning.index(LocalDate.parse(p.getString("firstDate",LocalDate.now().toString())),LocalDate.now(),quotes.length());}
 int reviewIndex(){long today=LocalDate.now().toEpochDay();int best=-1;long earliest=Long.MAX_VALUE;for(int i=0;i<quotes.length();i++){long due=p.getLong("review-due-"+i,Long.MAX_VALUE);if(due<=today&&due<earliest){best=i;earliest=due;}}return best;}
 void reviewResult(int idx,boolean correct){if(idx!=reviewIndex())return;int level=p.getInt("review-level-"+idx,0);int next=correct?Math.min(4,level+1):0;long gap=correct?Learning.reviewGap(next):1;p.edit().putInt("review-level-"+idx,next).putLong("review-due-"+idx,LocalDate.now().toEpochDay()+gap).putInt("reviews",p.getInt("reviews",0)+1).apply();}
 int streak(){LocalDate d=LocalDate.now();if(!p.getBoolean("mastered-"+d,false))d=d.minusDays(1);int n=0;while(n<1000&&p.getBoolean("mastered-"+d,false)){n++;d=d.minusDays(1);}return n;}
 int stage(){rollover();return p.getInt("stage",0);}
 boolean allDay(){return p.getBoolean("allDay",false);}
 long nextQuiz(){rollover();return p.getLong("nextQuiz",0);}
 boolean due(){rollover();return Learning.quizDue(p.getBoolean("seen",false),stage(),allDay(),System.currentTimeMillis(),nextQuiz(),p.getLong("snooze",0))&&inHours();}
 boolean inHours(){LocalTime t=LocalTime.now();return Learning.within(t.getHour()*60+t.getMinute(),p.getInt("start",420),p.getInt("end",1320));}
 String nextLabel(){long due=nextQuiz();return due==0?"After the first quote reminder":java.time.Instant.ofEpochMilli(due).atZone(java.time.ZoneId.systemDefault()).format(java.time.format.DateTimeFormatter.ofPattern("h:mm a"));}
 boolean advance(int expected){int st=stage();if(st!=expected||!due())return false;long now=System.currentTimeMillis();SharedPreferences.Editor e=p.edit().putLong("nextQuiz",Learning.nextDue(now,p.getInt("interval",90))).putLong("last",now);if(st<6){e.putInt("stage",st+1);if(st==5&&!p.getBoolean("mastered-"+p.getString("date",""),false))e.putBoolean("mastered-"+p.getString("date",""),true).putInt("total",p.getInt("total",0)+1);}if(st==5){int idx=quoteIndex();e.putInt("review-level-"+idx,0).putLong("review-due-"+idx,LocalDate.now().toEpochDay()+1);}e.apply();return true;}
 void seen(){rollover();if(!p.getBoolean("seen",false))p.edit().putBoolean("seen",true).putLong("nextQuiz",Learning.nextDue(System.currentTimeMillis(),p.getInt("interval",90))).apply();else if(!p.contains("nextQuiz"))p.edit().putLong("nextQuiz",Learning.nextDue(System.currentTimeMillis(),p.getInt("interval",90))).apply();}
 void shown(){p.edit().putLong("last",System.currentTimeMillis()).apply();}
 void snooze(){p.edit().putLong("snooze",System.currentTimeMillis()+15*60000L).apply();}
}
