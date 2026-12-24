package j6;

import android.util.Base64OutputStream;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.Callable;
import java.util.zip.GZIPOutputStream;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5689a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c f5690b;

    public /* synthetic */ b(c cVar, int i9) {
        this.f5689a = i9;
        this.f5690b = cVar;
    }

    private final String a() {
        String string;
        c cVar = this.f5690b;
        synchronized (cVar) {
            try {
                g gVar = (g) cVar.f5691a.get();
                ArrayList arrayListC = gVar.c();
                gVar.b();
                JSONArray jSONArray = new JSONArray();
                for (int i9 = 0; i9 < arrayListC.size(); i9++) {
                    a aVar = (a) arrayListC.get(i9);
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("agent", aVar.f5687a);
                    jSONObject.put("dates", new JSONArray((Collection) aVar.f5688b));
                    jSONArray.put(jSONObject);
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("heartbeats", jSONArray);
                jSONObject2.put("version", "2");
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                Base64OutputStream base64OutputStream = new Base64OutputStream(byteArrayOutputStream, 11);
                try {
                    GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(base64OutputStream);
                    try {
                        gZIPOutputStream.write(jSONObject2.toString().getBytes("UTF-8"));
                        gZIPOutputStream.close();
                        base64OutputStream.close();
                        string = byteArrayOutputStream.toString("UTF-8");
                    } catch (Throwable th) {
                        try {
                            gZIPOutputStream.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    try {
                        base64OutputStream.close();
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                    throw th3;
                }
            } catch (Throwable th5) {
                throw th5;
            }
        }
        return string;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f5689a) {
            case 0:
                return a();
            default:
                c cVar = this.f5690b;
                synchronized (cVar) {
                    g gVar = (g) cVar.f5691a.get();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    q6.b bVar = (q6.b) cVar.f5693c.get();
                    q6.c cVar2 = bVar.f7456b;
                    boolean zIsEmpty = cVar2.b().isEmpty();
                    String str = bVar.f7455a;
                    if (!zIsEmpty) {
                        str = str + ' ' + q6.b.a(cVar2.b());
                    }
                    gVar.g(str, jCurrentTimeMillis);
                    break;
                }
                return null;
        }
    }
}
