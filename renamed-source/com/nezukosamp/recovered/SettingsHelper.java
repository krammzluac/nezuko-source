// [reconstructed] Original obfuscated name: x6.e
// [reconstructed] Recovered name: com.nezukosamp.recovered.SettingsHelper (confidence: Tinggi)
// [reconstructed] Evidence: string `/Android/data/com.nezukosamp.game/`, endpoint update, Discord, `files/SAMP/settings.json`, `samp_settings`, `chat_posx/chat_posy`, `127.0.0.1:7777`; method `getInt/getFloat/putInt/putFloat` pola `e("page_size")`, `d("chat_posx",350f)`
// [reconstructed] This comment was written during decompilation recovery;
// [reconstructed] the developer's original name/comments are NOT stored in the APK.
package com.nezukosamp.recovered;

import okhttp3.OkHttpClient;
import okhttp3.Request_Builder;
import a8.y;
import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Environment;
import okhttp3.internal.connection.RealCall;
import okhttp3.internal.platform.Platform;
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
public abstract class SettingsHelper {

    /* JADX INFO: renamed from: addFavoriteServer, reason: collision with root package name */
    public static final File gameDataDir;

    /* JADX INFO: renamed from: formatFileSize, reason: collision with root package name */
    public static boolean f10625b;

    /* JADX INFO: renamed from: removeFavoriteServer, reason: collision with root package name */
    public static boolean f10626c;

    /* JADX INFO: renamed from: getFloatSetting, reason: collision with root package name */
    public static final String f10627d;

    /* JADX INFO: renamed from: getIntSetting, reason: collision with root package name */
    public static final String f10628e;

    /* JADX INFO: renamed from: settingsIniFile, reason: collision with root package name */
    public static final String f10629f;

    /* JADX INFO: renamed from: decodeDisplayString, reason: collision with root package name */
    public static final String f10630g;

    /* JADX INFO: renamed from: isNetworkConnected, reason: collision with root package name */
    public static final String f10631h;

    /* JADX INFO: renamed from: readFileText, reason: collision with root package name */
    public static final File serversJsonFile;

    /* JADX INFO: renamed from: syncSettingsToJson, reason: collision with root package name */
    public static d gpuType;

    static {
        File file = new File(Environment.getExternalStorageDirectory().getAbsolutePath().concat(r6."/Android/data/com.nezukosamp.game/"));
        gameDataDir = file;
        f10625b = true;
        f10626c = false;
        f10627d = r6."Copyright © Bondex";
        f10628e = r6."";
        String strA = r6."";
        f10629f = r6."https://raw.githubusercontent.com/Sxeldest/nzk-assets/refs/heads/main/103.json";
        f10630g = r6."https://discord.gg/VRV8fDdAQT";
        f10631h = strA.concat(r6."servers.json");
        serversJsonFile = new File(file, r6."servers.json");
        gpuType = d.f10619s;
    }

    public static boolean addFavoriteServer(String str) {
        try {
            File file = new File(gameDataDir, r6."servers.json");
            if (!file.exists()) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(r6."servers", new JSONArray());
                writeJsonFile(file, jSONObject);
            } else if (file.length() == 0) {
                file.delete();
            }
            JSONObject jSONObject2 = new JSONObject(readFileText(file));
            JSONArray jSONArray = jSONObject2.getJSONArray(r6."servers");
            for (int i9 = 0; i9 < jSONArray.length(); i9++) {
                JSONObject jSONObject3 = jSONArray.getJSONObject(i9);
                if (str.equals(jSONObject3.getString(r6."host") + r6.":" + jSONObject3.getString(r6."port"))) {
                    return false;
                }
            }
            String str2 = standroidx.compose.foundation.BorderStrokeplit(r6.":")[0];
            String str3 = standroidx.compose.foundation.BorderStrokeplit(r6.":")[1];
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put(r6."host", str2);
            jSONObject4.put(r6."port", str3);
            jSONArray.put(jSONObject4);
            writeJsonFile(file, jSONObject2);
            return true;
        } catch (Exception e9) {
            e9.printStackTrace();
            return false;
        }
    }

    public static String formatFileSize(long j5) {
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

    public static void removeFavoriteServer(String str) throws JSONException, IOException {
        File file = serversJsonFile;
        JSONObject jSONObject = new JSONObject(readFileText(file));
        JSONArray jSONArray = jSONObject.getJSONArray(r6."servers");
        JSONArray jSONArray2 = new JSONArray();
        String[] strArrSplit = standroidx.compose.foundation.BorderStrokeplit(r6.":");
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
        writeJsonFile(file, jSONObject);
    }

    public static float getFloatSetting(String str, float f9) {
        String strTrim;
        try {
            File fileF = settingsIniFile();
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

    public static int SettingsHelper(int i9, String str) {
        String strTrim;
        try {
            File fileF = settingsIniFile();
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

    public static File settingsIniFile() {
        return new File(gameDataDir, r6."files/SAMP/nzsettings.ini");
    }

    public static String decodeDisplayString(String str) {
        u uVar = new u();
        w wVar = new w();
        wVar.getFloatSetting(str);
        i iVar = new readFileText(uVar, wVar.addFavoriteServer(), false);
        if (!iVar.f4256v.compareAndSet(false, true)) {
            throw new IllegalStateException("Already Executed".toString());
        }
        iVar.f4255recovered.u.AndroidxComposeFoundationLayout();
        n nVar = n.f5268a;
        iVar.f4257w = n.f5268a.decodeDisplayString();
        iVar.f4254t.getClass();
        try {
            recovered.f6.Okhttp3DispatcherBucketTercampur bVar = iVar.H.f482s;
            synchronized (bVar) {
                ((ArrayDeque) bVar.f4369f).add(iVar);
            }
            y yVarF = iVar.settingsIniFile();
            recovered.f6.Okhttp3DispatcherBucketTercampur bVar2 = iVar.H.f482s;
            bVar2.getIntSetting((ArrayDeque) bVar2.f4369f, iVar);
            try {
                int i9 = yVarF.f516v;
                if (200 <= i9 && 299 >= i9) {
                    String strB = yVarF.f519y.formatFileSize();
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
            recovered.f6.Okhttp3DispatcherBucketTercampur bVar3 = iVar.H.f482s;
            bVar3.getIntSetting((ArrayDeque) bVar3.f4369f, iVar);
            throw th3;
        }
    }

    public static boolean isNetworkConnected(Activity activity) {
        System.out.println(r6."isOnline");
        ConnectivityManager connectivityManager = (ConnectivityManager) activity.getSystemService(r6."connectivity");
        NetworkInfo activeNetworkInfo = connectivityManager != null ? connectivityManager.getActiveNetworkInfo() : null;
        return activeNetworkInfo != null && activeNetworkInfo.isConnectedOrConnecting();
    }

    public static String readFileText(File file) throws IOException {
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

    public static void syncSettingsToJson(Context context) {
        System.out.println(r6."saveSettings");
        try {
            File file = new File(gameDataDir, r6."files/SAMP/settings.json");
            if (file.exists()) {
                file.delete();
            }
            SharedPreferences sharedPreferences = context.getSharedPreferences(r6."samp_settings", 0);
            SharedPreferences sharedPreferences2 = context.getSharedPreferences(r6."samp_server", 0);
            float fD = getFloatSetting(r6."chat_posx", -1.0f);
            float fD2 = getFloatSetting(r6."chat_posy", -1.0f);
            if (fD >= 0.0f) {
                sharedPreferences.edit().putInt(r6."chat_posx", (int) fD).apply();
            }
            if (fD2 >= 0.0f) {
                sharedPreferences.edit().putInt(r6."chat_posy", (int) fD2).apply();
            }
            int iE = getIntSetting(-1, r6."page_size");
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
            writeJsonFile(file, jSONObject);
            putFloatSetting(r6."chat_posx", sharedPreferences.getInt(r6."chat_posx", 100));
            putFloatSetting(r6."chat_posy", sharedPreferences.getInt(r6."chat_posy", 10));
            putIntSetting(sharedPreferences.getInt(r6."chat_strings", 10), r6."page_size");
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0075 A[Catch: Exception -> 0x005e, TryCatch #0 {Exception -> 0x005e, blocks: (B:2:0x0000, B:4:0x000f, B:5:0x001a, B:7:0x0020, B:9:0x003e, B:12:0x0060, B:13:0x0070, B:16:0x0093, B:15:0x0075), top: B:20:0x0000 }] */
    public static void putFloatSetting(String str, float f9) {
        try {
            File fileF = settingsIniFile();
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
    public static void putIntSetting(int i9, String str) {
        try {
            File fileF = settingsIniFile();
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

    public static void writeJsonFile(File file, JSONObject jSONObject) throws IOException {
        BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(file));
        bufferedWriter.write(jSONObject.toString(4));
        bufferedWriter.write(System.lineSeparator());
        bufferedWriter.close();
    }
}
