package com.ah27.weatherlauncher;
import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.view.View;
import android.widget.*;
import android.graphics.drawable.GradientDrawable;
import android.os.StrictMode;
import org.json.JSONObject;
import java.net.URL;
import java.net.HttpURLConnection;

public class MainActivity extends Activity {
 int white=Color.WHITE; LinearLayout root;
 GradientDrawable shape(int color,int radius){ GradientDrawable d=new GradientDrawable();d.setColor(color);d.setCornerRadius(radius);return d;}
 TextView text(String s,int size,int color){TextView t=new TextView(this);t.setText(s);t.setTextSize(size);t.setTextColor(color);return t;}
 LinearLayout card(){LinearLayout c=new LinearLayout(this);c.setOrientation(LinearLayout.VERTICAL);c.setPadding(22,20,22,20);c.setBackground(shape(0x33FFFFFF,32));return c;}
 String weather="☀️"; String temperature="24°"; String condition="مشمس • محسوسة 26°"; String cityName="الحسينية، الشرقية";
 void fetchWeather(){
  try{
   StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder().permitAll().build());
   URL u=new URL("https://api.open-meteo.com/v1/forecast?latitude=30.85&longitude=31.75&current=temperature_2m,relative_humidity_2m,apparent_temperature,precipitation,wind_speed_10m,weather_code&daily=temperature_2m_max,temperature_2m_min&timezone=Africa%2FCairo");
   HttpURLConnection c=(HttpURLConnection)u.openConnection(); c.setConnectTimeout(5000);c.setReadTimeout(5000);
   JSONObject j=new JSONObject(new String(c.getInputStream().readAllBytes(),"UTF-8"));JSONObject cur=j.getJSONObject("current");
   double t=cur.getDouble("temperature_2m"), feel=cur.getDouble("apparent_temperature");
   int code=cur.getInt("weather_code"); temperature=Math.round(t)+"°";condition=weatherName(code)+" • محسوسة "+Math.round(feel)+"°";weather=weatherEmoji(code);
  }catch(Exception ignored){}
 }
 String weatherEmoji(int c){if(c==0)return "☀️";if(c<=3)return "🌤️";if(c<=48)return "☁️";if(c<=67)return "🌧️";if(c<=77)return "❄️";if(c<=82)return "🌦️";if(c<=99)return "⛈️";return "🌤️";}
 String weatherName(int c){if(c==0)return "سماء صافية";if(c<=3)return "غائم جزئيًا";if(c<=48)return "غائم";if(c<=67)return "مطر";if(c<=77)return "ثلوج";if(c<=82)return "زخات";if(c<=99)return "عواصف";return "الطقس";}
 public void onCreate(Bundle b){super.onCreate(b); fetchWeather();
  root=new LinearLayout(this);root.setOrientation(LinearLayout.VERTICAL);root.setPadding(24,42,24,20);
  root.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM,new int[]{0xff285A91,0xff7BA8D3,0xffE6B982}));
  ScrollView scroll=new ScrollView(this);scroll.addView(root);setContentView(scroll);
  TextView date=text("الجمعة، ٢٧ نوفمبر",16,0xffeaf4ff);date.setGravity(Gravity.CENTER);root.addView(date);
  TextView city=text("الحسينية، الشرقية",19,white);city.setGravity(Gravity.CENTER);city.setPadding(0,18,0,0);root.addView(city);
  TextView sun=text(weather,86,white);sun.setGravity(Gravity.CENTER);sun.setPadding(0,5,0,0);root.addView(sun);
  TextView temp=text(temperature,70,white);temp.setGravity(Gravity.CENTER);root.addView(temp);
  TextView cond=text(condition,18,white);cond.setGravity(Gravity.CENTER);root.addView(cond);
  TextView hi=text("الطقس مباشر • تحديث عند فتح الشاشة",15,white);hi.setGravity(Gravity.CENTER);hi.setPadding(0,10,0,22);root.addView(hi);
  LinearLayout row=new LinearLayout(this);row.setOrientation(LinearLayout.HORIZONTAL);row.setGravity(Gravity.CENTER);row.setPadding(0,0,0,18);
  String[] days={"الآن\n☀️\n٢٤°","١٢م\n☀️\n٢٦°","٣م\n🌤️\n٢٥°","٦م\n🌙\n٢١°"};
  for(String d:days){TextView x=text(d,16,white);x.setGravity(Gravity.CENTER);x.setPadding(8,14,8,14);row.addView(x,new LinearLayout.LayoutParams(0,-2,1));}root.addView(row);
  LinearLayout c=card();TextView title=text("ملخص الطقس",18,white);title.setTypeface(null,Typeface.BOLD);c.addView(title);
  TextView details=text("💧  الرطوبة       48%\n\n💨  الرياح          12 كم/س\n\n☀️  مؤشر UV       متوسط\n\n🌧️  احتمال المطر   0%",16,white);details.setPadding(0,14,0,0);c.addView(details);root.addView(c);
  TextView label=text("تطبيقاتك",17,white);label.setTypeface(null,Typeface.BOLD);label.setPadding(0,26,0,12);root.addView(label);
  String[][] apps={{"☎️","الهاتف"},{"💬","الرسائل"},{"📷","الكاميرا"},{"🌐","المتصفح"},{"▶️","YouTube"},{"⚙️","الإعدادات"},{"🗺️","الخرائط"},{"🖼️","الصور"}};
  for(int i=0;i<apps.length;i+=4){LinearLayout ar=new LinearLayout(this);ar.setGravity(Gravity.CENTER);for(int j=i;j<Math.min(i+4,apps.length);j++){LinearLayout cell=new LinearLayout(this);cell.setOrientation(LinearLayout.VERTICAL);cell.setGravity(Gravity.CENTER);TextView ico=text(apps[j][0],30,white);ico.setGravity(Gravity.CENTER);ico.setBackground(shape(0x44FFFFFF,20));ico.setPadding(12,12,12,12);TextView nm=text(apps[j][1],12,white);nm.setGravity(Gravity.CENTER);cell.addView(ico);cell.addView(nm);ar.addView(cell,new LinearLayout.LayoutParams(0,-2,1));}root.addView(ar);}
  TextView foot=text("AH WEATHER  •  حالة الجو تغيّر واجهتك",12,0xfff1f6ff);foot.setGravity(Gravity.CENTER);foot.setPadding(0,30,0,0);root.addView(foot);
 }
}