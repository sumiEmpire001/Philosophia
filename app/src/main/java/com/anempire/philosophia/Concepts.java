package com.anempire.philosophia;
import android.content.Context;import org.json.*;import java.io.*;import java.nio.charset.StandardCharsets;
final class Concepts {
 static JSONObject today(Context c,long day){try(InputStream in=c.getAssets().open("concepts.json")){ByteArrayOutputStream out=new ByteArrayOutputStream();byte[] b=new byte[4096];int n;while((n=in.read(b))!=-1)out.write(b,0,n);JSONArray a=new JSONArray(out.toString(StandardCharsets.UTF_8.name()));return a.getJSONObject(Math.floorMod(day,a.length()));}catch(Exception e){throw new IllegalStateException(e);}}
}
