package com.anempire.philosophia;
import java.text.Normalizer;
import java.time.LocalDate;
import java.util.Locale;
public final class Learning {
 public static String norm(String s){return Normalizer.normalize(s,Normalizer.Form.NFKD).replaceAll("\\p{M}+","").toLowerCase(Locale.ROOT).replaceAll("[^\\p{L}\\p{N}]+"," ").trim();}
 public static boolean matches(String a,String b){return !norm(a).isEmpty()&&norm(a).equals(norm(b));}
 public static boolean correct(int stage,String answer,String author,String quote,String name,String blank){switch(stage){case 0:return matches(answer,blank);case 1:return matches(answer,name);case 2:return matches(answer,quote);default:return matches(answer,quote)&&matches(author,name);}}
 public static boolean within(int now,int start,int end){return start==end|| (start<end?now>=start&&now<end:now>=start||now<end);}
 public static int index(LocalDate first, LocalDate today,int size){return Math.floorMod(today.toEpochDay()-first.toEpochDay(),size);}
 public static boolean eligible(boolean mastered,boolean allDay,long now,long last,long snooze,int interval,boolean first,boolean triggered){return (!mastered||allDay)&&now>=snooze&&(last==0?first||triggered:now-last>=interval*60000L);}
 public static long nextDue(long now,int minutes){return now+Math.max(30,minutes)*60000L;}
 public static boolean quizDue(boolean seen,int stage,boolean allDay,long now,long due,long snooze){return seen&&(stage<6||allDay)&&now>=due&&now>=snooze;}
 public static int reviewGap(int level){return new int[]{1,2,4,7,16}[Math.max(0,Math.min(4,level))];}
 public static int optionCount(int attempts,int correct){return attempts>=8&&correct*100L<attempts*65L?3:4;}
}
