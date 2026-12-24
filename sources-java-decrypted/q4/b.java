package q4;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f7446b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public h.a f7447a;

    static {
        b bVar = new b();
        bVar.f7447a = null;
        f7446b = bVar;
    }

    public static h.a a(Context context) {
        h.a aVar;
        b bVar = f7446b;
        synchronized (bVar) {
            try {
                if (bVar.f7447a == null) {
                    if (context.getApplicationContext() != null) {
                        context = context.getApplicationContext();
                    }
                    bVar.f7447a = new h.a(context);
                }
                aVar = bVar.f7447a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return aVar;
    }
}
