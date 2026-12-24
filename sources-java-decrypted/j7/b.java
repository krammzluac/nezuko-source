package j7;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public abstract class b implements p7.a, Serializable {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public transient p7.a f5698s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final Object f5699t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final Class f5700u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final String f5701v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final String f5702w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final boolean f5703x;

    public b(Object obj, Class cls, String str, String str2, boolean z) {
        this.f5699t = obj;
        this.f5700u = cls;
        this.f5701v = str;
        this.f5702w = str2;
        this.f5703x = z;
    }

    public abstract p7.a a();

    public final c b() {
        Class cls = this.f5700u;
        if (cls == null) {
            return null;
        }
        if (!this.f5703x) {
            return t.a(cls);
        }
        t.f5716a.getClass();
        return new l(cls);
    }
}
