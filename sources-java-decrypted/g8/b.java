package g8;

import java.io.IOException;
import m8.i;
import m8.t;
import m8.v;

/* JADX INFO: loaded from: classes.dex */
public abstract class b implements t {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final i f4695s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f4696t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ h f4697u;

    public b(h hVar) {
        this.f4697u = hVar;
        this.f4695s = new i(hVar.f4716f.c());
    }

    @Override // m8.t
    public long C(m8.e eVar, long j5) {
        h hVar = this.f4697u;
        v4.d.m(eVar, "sink");
        try {
            return hVar.f4716f.C(eVar, j5);
        } catch (IOException e9) {
            hVar.f4715e.l();
            a();
            throw e9;
        }
    }

    public final void a() {
        h hVar = this.f4697u;
        int i9 = hVar.f4711a;
        if (i9 == 6) {
            return;
        }
        if (i9 != 5) {
            throw new IllegalStateException("state: " + hVar.f4711a);
        }
        i iVar = this.f4695s;
        v vVar = iVar.f6567e;
        iVar.f6567e = v.f6598d;
        vVar.a();
        vVar.b();
        hVar.f4711a = 6;
    }

    @Override // m8.t
    public final v c() {
        return this.f4695s;
    }
}
