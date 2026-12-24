package g4;

import v1.s;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f4632f = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4633a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4634b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f4635c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public f4.a f4636d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public e4.b f4637e;

    public final e4.b a() {
        if (this.f4637e == null) {
            synchronized (a.class) {
                try {
                    if (this.f4637e == null) {
                        this.f4637e = new s();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f4637e;
    }

    public final f4.a b() {
        if (this.f4636d == null) {
            synchronized (a.class) {
                try {
                    if (this.f4636d == null) {
                        this.f4636d = new f4.a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        this.f4636d.getClass();
        return new f4.a();
    }
}
