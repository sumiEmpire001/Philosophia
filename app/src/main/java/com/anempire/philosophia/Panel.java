package com.anempire.philosophia;
import android.content.*;import android.graphics.Typeface;import android.graphics.Color;import android.graphics.drawable.GradientDrawable;import android.net.Uri;import android.view.*;import android.view.inputmethod.InputMethodManager;import android.widget.*;import java.util.*;
final class Panel {
 static final int INK=0xff203b33,PAPER=0xfffffdf7,CREAM=0xfff5f2e9,GREEN=0xff224639,GOLD=0xffddba78;
 final Context c;final Store s;final LinearLayout root;final Runnable close;final boolean popup;boolean details=false,preview=false,diagnostic=false;String message="",displayDate="";
 Panel(Context c,Store s,boolean popup,Runnable close){this(c,s,popup,close,false);}
 Panel(Context c,Store s,boolean popup,Runnable close,boolean diagnostic){this.diagnostic=diagnostic;this.c=c;this.s=s;this.popup=popup;this.close=close;root=column();root.setPadding(dp(18),dp(18),dp(18),dp(18));root.setBackground(bg(CREAM,22));render();}
 int dp(int n){return Math.round(n*c.getResources().getDisplayMetrics().density);}
 GradientDrawable bg(int color,int r){GradientDrawable d=new GradientDrawable();d.setColor(color);d.setCornerRadius(dp(r));return d;}
 LinearLayout column(){LinearLayout l=new LinearLayout(c);l.setOrientation(LinearLayout.VERTICAL);return l;}
 TextView text(String str,int size,int color){TextView t=new TextView(c);t.setText(str);t.setTextSize(size);t.setTextColor(color);t.setPadding(0,dp(5),0,dp(5));return t;}
 void add(LinearLayout l,View v){LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(-1,-2);p.bottomMargin=dp(8);l.addView(v,p);}
 void title(LinearLayout l,String str){TextView t=text(str,25,INK);t.setTypeface(Typeface.SERIF);add(l,t);}
 void button(LinearLayout l,String str,Runnable run){Button b=new Button(c);b.setAllCaps(false);b.setText(str);b.setTextColor(Color.WHITE);b.setBackground(bg(GREEN,12));b.setPadding(dp(12),dp(8),dp(12),dp(8));b.setMinHeight(dp(46));b.setOnClickListener(v->run.run());add(l,b);}
 EditText edit(LinearLayout l,String hint){EditText e=new EditText(c);e.setHint(hint);e.setTextColor(INK);e.setHintTextColor(0xff68786e);e.setTextSize(16);e.setSingleLine(false);e.setMinLines(1);e.setMaxLines(4);e.setPadding(dp(10),dp(8),dp(10),dp(8));e.setBackground(bg(Color.WHITE,8));add(l,e);return e;}
 void render(){s.rollover();displayDate=s.p.getString("date","");root.removeAllViews();TextView brand=text("✦  P H I L O S O P H I A",12,INK);brand.setTypeface(Typeface.DEFAULT_BOLD);add(root,brand);int st=s.stage();title(root,details?"The story behind the quote":preview?"Today's wisdom":st>=4?"Daily quiz complete":!s.p.getBoolean("seen",false)?"A little wisdom today":"A moment to remember");add(root,text("DAILY MASTERY  ·  "+(st*25)+"%",12,INK));ProgressBar bar=new ProgressBar(c,null,android.R.attr.progressBarStyleHorizontal);bar.setMax(4);bar.setProgress(st);add(root,bar);
 if(!popup||diagnostic||details||preview||!s.p.getBoolean("seen",false)||!s.due()){LinearLayout quote=column();quote.setPadding(dp(16),dp(12),dp(16),dp(12));quote.setBackground(bg(GREEN,16));TextView q=text("“"+s.q("q")+"”",24,0xfffff8e9);q.setTypeface(Typeface.SERIF);add(quote,q);add(quote,text("— "+s.q("a"),16,GOLD));add(quote,text(s.q("work"),12,0xffe5ece1));add(root,quote);if(!diagnostic){org.json.JSONObject concept=s.concept();add(root,text("WORD OF THE DAY · "+concept.optString("term"),17,INK));add(root,text(concept.optString("definition"),15,INK));add(root,text("Try today: "+concept.optString("practice"),14,INK));button(root,s.favorite()?"Remove from favorites":"Save to favorites",()->{s.toggleFavorite();render();});}button(root,"Save quote image to Gallery",()->{try{QuoteCard.save(c,s);Toast.makeText(c,"Saved to Pictures/Philosophia",Toast.LENGTH_LONG).show();}catch(Exception e){Toast.makeText(c,"Unable to save image",Toast.LENGTH_LONG).show();}});button(root,"Share quote image",()->{try{Uri uri=QuoteCard.save(c,s);Intent i=new Intent(Intent.ACTION_SEND).setType("image/png").putExtra(Intent.EXTRA_STREAM,uri).addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);i.setClipData(ClipData.newRawUri("Quote",uri));Intent chooser=Intent.createChooser(i,"Share wisdom").addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);if(popup)close.run();c.startActivity(chooser);}catch(Exception e){Toast.makeText(c,"Unable to share image",Toast.LENGTH_LONG).show();}});
 if(details){add(root,text(s.q("a")+" · "+s.q("dates")+" · "+s.q("school"),14,INK));add(root,text("ORIGIN\n"+s.q("origin"),15,INK));add(root,text("THE PHILOSOPHER\n"+s.q("bio"),15,INK));add(root,text("REFLECTION\n"+s.q("meaning"),15,INK));button(root,"Read source",()->{try{Intent i=new Intent(Intent.ACTION_VIEW,Uri.parse(s.q("url"))).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);if(popup)close.run();c.startActivity(i);}catch(Exception e){Toast.makeText(c,"No browser available",Toast.LENGTH_SHORT).show();}});button(root,"Back to challenge",()->{details=false;preview=false;render();});}
 else{button(root,"Origin & philosopher",()->{details=true;render();});if(diagnostic){add(root,text("Popup test only — no quiz progress is changed.",14,INK));}
 else if(!popup){add(root,text(st>=4&&!s.allDay()?"Today's quizzes are complete.":!s.p.getBoolean("seen",false)?"Your first scheduled popup introduces today's quote.":s.due()?"A quiz is due. Continue using your phone to receive the popup.":"Next quiz: "+s.nextLabel(),16,INK));}
 else if(!s.p.getBoolean("seen",false)){button(root,"I've read today's quote",()->{s.seen();close.run();});}
 else if(s.due())button(root,"Take scheduled quiz",()->{preview=false;details=false;renderQuiz();});
 else add(root,text("Next quiz: "+s.nextLabel(),16,INK));}
 }else renderQuizBody(st);
 footer();}
 void renderQuiz(){preview=false;details=false;root.removeAllViews();add(root,text("✦  P H I L O S O P H I A",12,INK));title(root,"Memory challenge");renderQuizBody(s.stage());footer();}
 void renderQuizBody(int st){
 if(!popup||diagnostic||!s.due()){add(root,text("Next quiz: "+s.nextLabel(),16,INK));return;}
 int quiz=st>=4?4:Math.min(st,3);if(st>=4&&!s.allDay()){add(root,text("You've finished today's learning.",18,INK));return;}
 if(!message.isEmpty())add(root,text(message,14,INK));
 String quote=s.q("q"),author=s.q("a"),blank=s.q("blank");
 org.json.JSONObject concept=s.concept();String prompt=quiz==4?"What does "+concept.optString("term")+" mean?":quiz==0?quote.replaceFirst("(?i)"+java.util.regex.Pattern.quote(blank),"________"):quiz==1?"Who is the author of today's quote?":quiz==2?"Which is today's exact quote?":"Which pairing matches today's quote and author?";
 add(root,text(prompt,21,INK));
 String correct=quiz==4?concept.optString("definition"):quiz==0?blank:quiz==1?author:quiz==2?quote:quote+" — "+author;
 LinkedHashSet<String> choices=new LinkedHashSet<>();choices.add(correct);
 ArrayList<Integer> ids=new ArrayList<>();for(int i=0;i<s.quotes.length();i++)ids.add(i);Collections.shuffle(ids);
 if(quiz==4){org.json.JSONArray wrong=concept.optJSONArray("wrong");for(int i=0;i<wrong.length();i++)choices.add(wrong.optString(i));}else for(int i:ids){org.json.JSONObject other=s.quotes.optJSONObject(i);if(other==null)continue;String candidate=quiz==0?other.optString("blank"):quiz==1?other.optString("a"):quiz==2?other.optString("q"):other.optString("q")+" — "+other.optString("a");if(!candidate.isEmpty())choices.add(candidate);if(choices.size()==4)break;}
 if(quiz==0)for(String word:new String[]{"wisdom","reason","virtue","truth","knowledge"}){if(choices.size()==4)break;choices.add(word);}
 ArrayList<String> options=new ArrayList<>(choices);Collections.shuffle(options);
 for(String option:options)button(root,option,()->{if(!displayDate.equals(java.time.LocalDate.now().toString())){message="A new day has begun.";render();return;}if(option.equals(correct)){if(!s.advance(st)){message="This quiz is no longer available.";render();return;}s.recordAnswer(true);message="Correct. Well done!";if(popup){Toast.makeText(c,st==4?"Concept review complete!":st>=3?"Daily quiz complete!":"Correct! Next challenge later.",Toast.LENGTH_LONG).show();close.run();}else render();}else{s.recordAnswer(false);message="Not quite. Review the quote and try again.";Toast.makeText(c,message,Toast.LENGTH_LONG).show();}});
 button(root,"Review quote / save image",()->{preview=true;render();});
 }
 void footer(){if(popup){button(root,"Snooze 15 minutes",()->{if(!diagnostic)s.snooze();close.run();});button(root,"Dismiss / continue phone use",()->{if(!diagnostic&&!s.p.getBoolean("seen",false))s.seen();close.run();});}}
}
