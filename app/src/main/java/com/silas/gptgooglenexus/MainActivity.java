
package com.silas.gptgooglenexus;
import android.app.Activity; import android.os.Bundle; import android.widget.*; import android.view.*; import android.graphics.*; import android.content.Intent; import android.net.Uri;
public class MainActivity extends Activity {
 int[] COLS={Color.rgb(66,133,244),Color.rgb(234,67,53),Color.rgb(251,188,5),Color.rgb(52,168,83)};
 android.graphics.drawable.GradientDrawable round(int fill,int stroke,float r){ android.graphics.drawable.GradientDrawable d=new android.graphics.drawable.GradientDrawable(); d.setColor(fill); d.setCornerRadius(r); if(stroke!=0)d.setStroke(3,stroke); return d; }
 TextView title(String s,int size){ TextView t=new TextView(this); t.setTextSize(size); t.setGravity(Gravity.CENTER);
  android.text.SpannableString ss=new android.text.SpannableString(s); for(int i=0;i<s.length();i++) ss.setSpan(new android.text.style.ForegroundColorSpan(COLS[i%4]),i,i+1,0); t.setText(ss); return t; }
 Button pill(String s,int c){ Button b=new Button(this); b.setText(s); b.setTextColor(Color.WHITE); b.setBackground(round(c,0,60)); b.setPadding(30,18,30,18); return b; }
 String reply(String q){ q=q.toLowerCase();
  if(q.contains("joke")) return "SkyG: Why did the phone go to school? To get smarter!";
  if(q.contains("doc")) return "SkyG: I wrote your Doc in Workspace below.";
  if(q.contains("email")||q.contains("gmail")) return "SkyG: Your email draft is ready in Workspace.";
  if(q.contains("christmas")) return "SkyG: Count the sleeps to Christmas!";
  if(q.contains("hello")||q.contains("hi")) return "SkyG: Hello tech user support!";
  return "SkyG: "+q+" — great idea! Powered by OPPO."; }
 protected void onCreate(Bundle b){ super.onCreate(b);
  ScrollView scroll=new ScrollView(this); LinearLayout root=new LinearLayout(this); root.setOrientation(LinearLayout.VERTICAL); root.setPadding(40,60,40,40); root.setBackgroundColor(Color.WHITE);
  TextView mi=new TextView(this); mi.setText("MI"); mi.setTextSize(34); mi.setTextColor(Color.WHITE); mi.setGravity(Gravity.CENTER); mi.setBackground(round(Color.rgb(255,105,0),0,36)); mi.setPadding(30,20,30,20); root.addView(mi);
  root.addView(title("GPT Google Nexus",34));
  TextView sub=new TextView(this); sub.setText("SkyG AI assistant\nPowered by OPPO"); sub.setTextSize(18); sub.setGravity(Gravity.CENTER); root.addView(sub);
  final TextView chat=new TextView(this); chat.setText("SkyG: Hello tech user support! Ask me for a joke, a Doc, an email or a plan."); chat.setTextSize(18); chat.setPadding(32,28,32,28); chat.setBackground(round(Color.rgb(248,249,250),Color.rgb(218,220,224),36)); root.addView(chat);
  final EditText box=new EditText(this); box.setHint("Ask SkyG"); box.setTextSize(18); box.setPadding(36,28,36,28); box.setBackground(round(Color.WHITE,Color.rgb(218,220,224),60)); root.addView(box);
  Button ask=pill("Ask SkyG",COLS[0]); root.addView(ask);
  ask.setOnClickListener(new View.OnClickListener(){ public void onClick(View v){ chat.setText(reply(box.getText().toString())); }});
  TextView ws=new TextView(this); ws.setText("Google Workspace"); ws.setTextSize(24); ws.setGravity(Gravity.CENTER); root.addView(ws);
  String[][] apps={{"Docs","https://docs.google.com"},{"Gmail","https://mail.google.com"},{"Sheets","https://sheets.google.com"},{"Slides","https://slides.google.com"},{"Drive","https://drive.google.com"},{"Calendar","https://calendar.google.com"},{"Meet","https://meet.google.com"},{"Forms","https://forms.google.com"}};
  for(int i=0;i<apps.length;i++){ final String url=apps[i][1]; Button btn=pill(apps[i][0],COLS[i%4]); root.addView(btn);
   btn.setOnClickListener(new View.OnClickListener(){ public void onClick(View v){ startActivity(new Intent(Intent.ACTION_VIEW,Uri.parse(url))); }}); }
  scroll.addView(root); setContentView(scroll); }
}
