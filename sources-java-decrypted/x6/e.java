package x6;

import a8.u;
import a8.w;
import a8.y;
import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Environment;
import e8.i;
import i8.n;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.text.StringCharacterIterator;
import java.util.ArrayDeque;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final File f10624a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f10625b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f10626c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f10627d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f10628e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f10629f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f10630g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f10631h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final File f10632i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static d f10633j;

    static {
        File file = new File(Environment.getExternalStorageDirectory().getAbsolutePath().concat(r6."/Android/data/com.nezukosamp.game/"));
        f10624a = file;
        f10625b = true;
        f10626c = false;
        f10627d = r6."Copyright © Bondex";
        f10628e = r6."";
        String strA = r6."";
        f10629f = r6."https://raw.githubusercontent.com/Sxeldest/nzk-assets/refs/heads/main/103.json";
        f10630g = r6."https://discord.gg/VRV8fDdAQT";
        f10631h = strA.concat(r6."servers.json");
        f10632i = new File(file, r6."servers.json");
        f10633j = d.f10619s;
    }

    public static boolean a(String str) {
        try {
            File file = new File(f10624a, r6."servers.json");
            if (!file.exists()) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(r6."servers", new JSONArray());
                m(file, jSONObject);
            } else if (file.length() == 0) {
                file.delete();
            }
            JSONObject jSONObject2 = new JSONObject(i(file));
            JSONArray jSONArray = jSONObject2.getJSONArray(r6."servers");
            for (int i9 = 0; i9 < jSONArray.length(); i9++) {
                JSONObject jSONObject3 = jSONArray.getJSONObject(i9);
                if (str.equals(jSONObject3.getString(r6."host") + r6.":" + jSONObject3.getString(r6."port"))) {
                    return false;
                }
            }
            String str2 = str.split(r6.":")[0];
            String str3 = str.split(r6.":")[1];
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put(r6."host", str2);
            jSONObject4.put(r6."port", str3);
            jSONArray.put(jSONObject4);
            m(file, jSONObject2);
            return true;
        } catch (Exception e9) {
            e9.printStackTrace();
            return false;
        }
    }

    public static String b(long j5) {
        if (-1000 < j5 && j5 < 1000) {
            return j5 + r6." B";
        }
        StringCharacterIterator stringCharacterIterator = new StringCharacterIterator(r6."kMGTPE");
        while (true) {
            if (j5 > -999950 && j5 < 999950) {
                return String.format(r6."%.1f %cB", Double.valueOf(j5 / 1000.0d), Character.valueOf(stringCharacterIterator.current()));
            }
            j5 /= 1000;
            stringCharacterIterator.next();
        }
    }

    public static void c(String str) throws JSONException, IOException {
        File file = f10632i;
        JSONObject jSONObject = new JSONObject(i(file));
        JSONArray jSONArray = jSONObject.getJSONArray(r6."servers");
        JSONArray jSONArray2 = new JSONArray();
        String[] strArrSplit = str.split(r6.":");
        String str2 = strArrSplit[0];
        String str3 = strArrSplit[1];
        for (int i9 = 0; i9 < jSONArray.length(); i9++) {
            JSONObject jSONObject2 = jSONArray.getJSONObject(i9);
            String string = jSONObject2.getString(r6."host");
            String string2 = jSONObject2.getString(r6."port");
            if (!str2.equals(string) || !str3.equals(string2)) {
                jSONArray2.put(jSONObject2);
            }
        }
        jSONObject.put(r6."servers", jSONArray2);
        m(file, jSONObject);
    }

    public static float d(String str, float f9) {
        String strTrim;
        try {
            File fileF = f();
            if (!fileF.exists()) {
                return f9;
            }
            BufferedReader bufferedReader = new BufferedReader(new FileReader(fileF));
            do {
                String line = bufferedReader.readLine();
                if (line == null) {
                    bufferedReader.close();
                    return f9;
                }
                strTrim = line.trim();
            } while (!strTrim.startsWith(str + r6."="));
            String strSubstring = strTrim.substring(str.length() + 1);
            bufferedReader.close();
            return Float.parseFloat(strSubstring);
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }

    public static int e(int i9, String str) {
        String strTrim;
        try {
            File fileF = f();
            if (!fileF.exists()) {
                return i9;
            }
            BufferedReader bufferedReader = new BufferedReader(new FileReader(fileF));
            do {
                String line = bufferedReader.readLine();
                if (line == null) {
                    bufferedReader.close();
                    return i9;
                }
                strTrim = line.trim();
            } while (!strTrim.startsWith(str + r6."="));
            String strSubstring = strTrim.substring(str.length() + 1);
            bufferedReader.close();
            return Integer.parseInt(strSubstring);
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }

    public static File f() {
        return new File(f10624a, r6."files/SAMP/nzsettings.ini");
    }

    public static String g(String str) {
        u uVar = new u();
        w wVar = new w();
        wVar.d(str);
        i iVar = new i(uVar, wVar.a(), false);
        if (!iVar.f4256v.compareAndSet(false, true)) {
            throw new IllegalStateException("Already Executed".toString());
        }
        iVar.f4255u.h();
        n nVar = n.f5268a;
        iVar.f4257w = n.f5268a.g();
        iVar.f4254t.getClass();
        try {
            f6.b bVar = iVar.H.f482s;
            synchronized (bVar) {
                ((ArrayDeque) bVar.f4369f).add(iVar);
            }
            y yVarF = iVar.f();
            f6.b bVar2 = iVar.H.f482s;
            bVar2.e((ArrayDeque) bVar2.f4369f, iVar);
            try {
                int i9 = yVarF.f516v;
                if (200 <= i9 && 299 >= i9) {
                    String strB = yVarF.f519y.b();
                    yVarF.close();
                    return strB;
                }
                throw new IOException(r6."Unexpected response code: " + yVarF.f516v);
            } catch (Throwable th) {
                try {
                    yVarF.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Throwable th3) {
            f6.b bVar3 = iVar.H.f482s;
            bVar3.e((ArrayDeque) bVar3.f4369f, iVar);
            throw th3;
        }
    }

    public static boolean h(Activity activity) {
        System.out.println(r6."isOnline");
        ConnectivityManager connectivityManager = (ConnectivityManager) activity.getSystemService(r6."connectivity");
        NetworkInfo activeNetworkInfo = connectivityManager != null ? connectivityManager.getActiveNetworkInfo() : null;
        return activeNetworkInfo != null && activeNetworkInfo.isConnectedOrConnecting();
    }

    public static String i(File file) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
        StringBuilder sb = new StringBuilder();
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null) {
                bufferedReader.close();
                return sb.toString();
            }
            sb.append(line);
        }
    }

    public static void j(Context context) {
        System.out.println(r6."saveSettings");
        try {
            File file = new File(f10624a, r6."files/SAMP/settings.json");
            if (file.exists()) {
                file.delete();
            }
            SharedPreferences sharedPreferences = context.getSharedPreferences(r6."samp_settings", 0);
            SharedPreferences sharedPreferences2 = context.getSharedPreferences(r6."samp_server", 0);
            float fD = d(r6."chat_posx", -1.0f);
            float fD2 = d(r6."chat_posy", -1.0f);
            if (fD >= 0.0f) {
                sharedPreferences.edit().putInt(r6."chat_posx", (int) fD).apply();
            }
            if (fD2 >= 0.0f) {
                sharedPreferences.edit().putInt(r6."chat_posy", (int) fD2).apply();
            }
            int iE = e(-1, r6."page_size");
            if (iE > 0) {
                sharedPreferences.edit().putInt(r6."chat_strings", iE).apply();
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(r6."client", new JSONObject());
            jSONObject.getJSONObject(r6."client").put(r6."server", new JSONObject());
            jSONObject.getJSONObject(r6."client").getJSONObject(r6."server").put(r6."host", sharedPreferences2.getString(r6."host", r6."127.0.0.1"));
            jSONObject.getJSONObject(r6."client").getJSONObject(r6."server").put(r6."port", Integer.valueOf(sharedPreferences2.getString(r6."port", r6."7777")));
            jSONObject.getJSONObject(r6."client").getJSONObject(r6."server").put(r6."password", sharedPreferences2.getString(r6."password", r6.""));
            jSONObject.getJSONObject(r6."client").put(r6."settings", new JSONObject());
            jSONObject.getJSONObject(r6."client").getJSONObject(r6."settings").put(r6."nick_name", sharedPreferences.getString(r6."nick_name", r6."samp_player"));
            jSONObject.getJSONObject(r6."client").getJSONObject(r6."settings").put(r6."samp_version", sharedPreferences.getInt(r6."samp_version", 0));
            jSONObject.getJSONObject(r6."client").getJSONObject(r6."settings").put(r6."new_interface", sharedPreferences.getBoolean(r6."new_interface", false));
            jSONObject.getJSONObject(r6."client").getJSONObject(r6."settings").put(r6."system_keyboard", sharedPreferences.getBoolean(r6."system_keyboard", true));
            jSONObject.getJSONObject(r6."client").getJSONObject(r6."settings").put(r6."timestamp", sharedPreferences.getBoolean(r6."timestamp", false));
            jSONObject.getJSONObject(r6."client").getJSONObject(r6."settings").put(r6."fullscreen", sharedPreferences.getBoolean(r6."fullscreen", false));
            jSONObject.getJSONObject(r6."client").getJSONObject(r6."settings").put(r6."fast_connect", sharedPreferences.getBoolean(r6."fast_connect", false));
            jSONObject.getJSONObject(r6."client").getJSONObject(r6."settings").put(r6."voice_chat", sharedPreferences.getBoolean(r6."voice_chat", false));
            jSONObject.getJSONObject(r6."client").getJSONObject(r6."settings").put(r6."display_fps", sharedPreferences.getBoolean(r6."display_fps", false));
            jSONObject.getJSONObject(r6."client").getJSONObject(r6."settings").put(r6."cleo_scripts", sharedPreferences.getBoolean(r6."cleo_scripts", false));
            jSONObject.getJSONObject(r6."client").getJSONObject(r6."settings").put(r6."aml_scripts", sharedPreferences.getBoolean(r6."aml_scripts", false));
            jSONObject.getJSONObject(r6."client").getJSONObject(r6."settings").put(r6."monet_scripts", sharedPreferences.getBoolean(r6."monet_scripts", false));
            jSONObject.getJSONObject(r6."client").getJSONObject(r6."settings").put(r6."modloader", sharedPreferences.getBoolean(r6."modloader", false));
            jSONObject.getJSONObject(r6."client").getJSONObject(r6."settings").put(r6."modify_files", sharedPreferences.getBoolean(r6."modify_files", true));
            jSONObject.getJSONObject(r6."client").getJSONObject(r6."settings").put(r6."fps_limit", sharedPreferences.getInt(r6."fps_limit", 60));
            jSONObject.getJSONObject(r6."client").getJSONObject(r6."settings").put(r6."chat_strings", sharedPreferences.getInt(r6."chat_strings", 5));
            jSONObject.getJSONObject(r6."client").getJSONObject(r6."settings").put(r6."font_size", sharedPreferences.getFloat(r6."font_size", 16.0f));
            jSONObject.getJSONObject(r6."client").getJSONObject(r6."settings").put(r6."chat_posx", sharedPreferences.getInt(r6."chat_posx", 100));
            jSONObject.getJSONObject(r6."client").getJSONObject(r6."settings").put(r6."chat_posy", sharedPreferences.getInt(r6."chat_posy", 10));
            jSONObject.getJSONObject(r6."client").getJSONObject(r6."settings").put(r6."chat_sizex", sharedPreferences.getInt(r6."chat_sizex", 400));
            jSONObject.getJSONObject(r6."client").getJSONObject(r6."settings").put(r6."chat_sizey", sharedPreferences.getInt(r6."chat_sizey", 150));
            jSONObject.getJSONObject(r6."client").getJSONObject(r6."settings").put(r6."cursor_key", sharedPreferences.getInt(r6."cursor_key", 131));
            file.createNewFile();
            m(file, jSONObject);
            k(r6."chat_posx", sharedPreferences.getInt(r6."chat_posx", 100));
            k(r6."chat_posy", sharedPreferences.getInt(r6."chat_posy", 10));
            l(sharedPreferences.getInt(r6."chat_strings", 10), r6."page_size");
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0075 A[Catch: Exception -> 0x005e, TryCatch #0 {Exception -> 0x005e, blocks: (B:2:0x0000, B:4:0x000f, B:5:0x001a, B:7:0x0020, B:9:0x003e, B:12:0x0060, B:13:0x0070, B:16:0x0093, B:15:0x0075), top: B:20:0x0000 }] */
    public static void k(String str, float f9) {
        try {
            File fileF = f();
            StringBuilder sb = new StringBuilder();
            if (fileF.exists()) {
                BufferedReader bufferedReader = new BufferedReader(new FileReader(fileF));
                boolean z = false;
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    if (line.startsWith(str + r6."=")) {
                        sb.append(str);
                        sb.append(r6."=");
                        sb.append(f9);
                        sb.append(r6."\n");
                        z = true;
                    } else {
                        sb.append(line);
                        sb.append(r6."\n");
                    }
                }
                bufferedReader.close();
                if (!z) {
                    sb.append(str);
                    sb.append(r6."=");
                    sb.append(f9);
                    sb.append(r6."\n");
                }
            } else {
                sb.append(str);
                sb.append(r6."=");
                sb.append(f9);
                sb.append(r6."\n");
            }
            BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(fileF));
            bufferedWriter.write(sb.toString());
            bufferedWriter.close();
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0075 A[Catch: Exception -> 0x005e, TryCatch #0 {Exception -> 0x005e, blocks: (B:2:0x0000, B:4:0x000f, B:5:0x001a, B:7:0x0020, B:9:0x003e, B:12:0x0060, B:13:0x0070, B:16:0x0093, B:15:0x0075), top: B:20:0x0000 }] */
    public static void l(int i9, String str) {
        try {
            File fileF = f();
            StringBuilder sb = new StringBuilder();
            if (fileF.exists()) {
                BufferedReader bufferedReader = new BufferedReader(new FileReader(fileF));
                boolean z = false;
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    if (line.startsWith(str + r6."=")) {
                        sb.append(str);
                        sb.append(r6."=");
                        sb.append(i9);
                        sb.append(r6."\n");
                        z = true;
                    } else {
                        sb.append(line);
                        sb.append(r6."\n");
                    }
                }
                bufferedReader.close();
                if (!z) {
                    sb.append(str);
                    sb.append(r6."=");
                    sb.append(i9);
                    sb.append(r6."\n");
                }
            } else {
                sb.append(str);
                sb.append(r6."=");
                sb.append(i9);
                sb.append(r6."\n");
            }
            BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(fileF));
            bufferedWriter.write(sb.toString());
            bufferedWriter.close();
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }

    public static void m(File file, JSONObject jSONObject) throws IOException {
        BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(file));
        bufferedWriter.write(jSONObject.toString(4));
        bufferedWriter.write(System.lineSeparator());
        bufferedWriter.close();
    }
}
