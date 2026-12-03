package com.anempire.philosophia;
import android.content.Context;import android.speech.tts.TextToSpeech;import android.widget.Toast;import java.util.Locale;
final class Speech {
 private static TextToSpeech engine;private static boolean ready;private static String pending;
 static void speak(Context c,String value){Context app=c.getApplicationContext();if(engine!=null&&ready){engine.speak(value,TextToSpeech.QUEUE_FLUSH,null,"wisdom");return;}pending=value;if(engine!=null)return;engine=new TextToSpeech(app,status->{if(status==TextToSpeech.SUCCESS){int result=engine.setLanguage(Locale.ENGLISH);ready=result>=0;if(ready&&pending!=null)engine.speak(pending,TextToSpeech.QUEUE_FLUSH,null,"wisdom");else Toast.makeText(app,"English speech voice unavailable",Toast.LENGTH_LONG).show();}else Toast.makeText(app,"Speech engine unavailable",Toast.LENGTH_LONG).show();pending=null;});}
 static void stop(){if(engine!=null)engine.stop();pending=null;}
}
