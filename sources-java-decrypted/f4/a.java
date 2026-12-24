package f4;

import h4.b;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Cloneable {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public URLConnection f4359s;

    public final void a(b bVar) {
        URLConnection uRLConnectionOpenConnection = new URL(bVar.f4820a).openConnection();
        this.f4359s = uRLConnectionOpenConnection;
        uRLConnectionOpenConnection.setReadTimeout(bVar.f4826g);
        this.f4359s.setConnectTimeout(bVar.f4827h);
        this.f4359s.addRequestProperty("Range", String.format(Locale.ENGLISH, "bytes=%d-", Long.valueOf(bVar.f4824e)));
        URLConnection uRLConnection = this.f4359s;
        if (bVar.f4828i == null) {
            g4.a aVar = g4.a.f4632f;
            if (aVar.f4635c == null) {
                synchronized (g4.a.class) {
                    try {
                        if (aVar.f4635c == null) {
                            aVar.f4635c = "PRDownloader";
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            bVar.f4828i = aVar.f4635c;
        }
        uRLConnection.addRequestProperty("User-Agent", bVar.f4828i);
        this.f4359s.connect();
    }

    public final int b() {
        URLConnection uRLConnection = this.f4359s;
        if (uRLConnection instanceof HttpURLConnection) {
            return ((HttpURLConnection) uRLConnection).getResponseCode();
        }
        return 0;
    }

    public final Object clone() {
        return new a();
    }
}
