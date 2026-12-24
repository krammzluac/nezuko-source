package j4;

import android.net.Uri;
import android.util.Log;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class b extends Thread {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ Map f5682s;

    public b(HashMap map) {
        this.f5682s = map;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        StringBuilder sb;
        Uri.Builder builderBuildUpon = Uri.parse("https://pagead2.googlesyndication.com/pagead/gen_204?id=gmob-apps").buildUpon();
        Map map = this.f5682s;
        for (String str : map.keySet()) {
            builderBuildUpon.appendQueryParameter(str, (String) map.get(str));
        }
        String string = builderBuildUpon.build().toString();
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(string).openConnection();
            try {
                int responseCode = httpURLConnection.getResponseCode();
                if (responseCode < 200 || responseCode >= 300) {
                    StringBuilder sb2 = new StringBuilder(String.valueOf(string).length() + 65);
                    sb2.append("Received non-success response code ");
                    sb2.append(responseCode);
                    sb2.append(" from pinging URL: ");
                    sb2.append(string);
                    Log.w("HttpUrlPinger", sb2.toString());
                }
            } finally {
                httpURLConnection.disconnect();
            }
        } catch (IOException e9) {
            e = e9;
            String message = e.getMessage();
            sb = new StringBuilder(String.valueOf(message).length() + String.valueOf(string).length() + 27);
            sb.append("Error while pinging URL: ");
            sb.append(string);
            sb.append(". ");
            sb.append(message);
            Log.w("HttpUrlPinger", sb.toString(), e);
        } catch (IndexOutOfBoundsException e10) {
            e = e10;
            String message2 = e.getMessage();
            sb = new StringBuilder(String.valueOf(message2).length() + String.valueOf(string).length() + 32);
            sb.append("Error while parsing ping URL: ");
            sb.append(string);
            sb.append(". ");
            sb.append(message2);
            Log.w("HttpUrlPinger", sb.toString(), e);
        } catch (RuntimeException e11) {
            e = e11;
            String message3 = e.getMessage();
            sb = new StringBuilder(String.valueOf(message3).length() + String.valueOf(string).length() + 27);
            sb.append("Error while pinging URL: ");
            sb.append(string);
            sb.append(". ");
            sb.append(message3);
            Log.w("HttpUrlPinger", sb.toString(), e);
        } catch (Throwable th) {
            throw th;
        }
    }
}
