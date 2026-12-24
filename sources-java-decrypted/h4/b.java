package h4;

import j.j;
import q0.d;
import u6.i;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f4820a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f4821b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f4822c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4823d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f4824e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f4825f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f4826g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4827h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f4828i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public i f4829j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public d f4830k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f4831l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f4832m;

    public static int c() {
        g4.a aVar = g4.a.f4632f;
        if (aVar.f4634b == 0) {
            synchronized (g4.a.class) {
                try {
                    if (aVar.f4634b == 0) {
                        aVar.f4634b = 20000;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return aVar.f4634b;
    }

    public final void a(b1.b bVar) {
        if (this.f4832m != 5) {
            this.f4832m = 6;
            d4.a.a().f3980a.f3984c.execute(new j(this, 10, bVar));
        }
    }

    public final void b() {
        if (this.f4832m != 5) {
            d4.a.a().f3980a.f3984c.execute(new a(this, 1));
        }
    }
}
