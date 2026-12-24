package x;

import java.util.List;
import k1.z;
import z6.q;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k1.c f10526a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final z f10527b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f10528c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f10529d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f10530e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f10531f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final w1.b f10532g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p1.d f10533h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final List f10534i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public k1.i f10535j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public w1.i f10536k;

    public j(k1.c cVar, z zVar, int i9, int i10, boolean z, int i11, w1.b bVar, p1.d dVar) {
        q qVar = q.f11103s;
        this.f10526a = cVar;
        this.f10527b = zVar;
        this.f10528c = i9;
        this.f10529d = i10;
        this.f10530e = z;
        this.f10531f = i11;
        this.f10532g = bVar;
        this.f10533h = dVar;
        this.f10534i = qVar;
        if (i9 <= 0) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if (i10 <= 0) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if (i10 > i9) {
            throw new IllegalStateException("Check failed.".toString());
        }
    }

    public final void a(w1.i iVar) {
        k1.i iVar2 = this.f10535j;
        if (iVar2 == null || iVar != this.f10536k || iVar2.b()) {
            this.f10536k = iVar;
            iVar2 = new k1.i(this.f10526a, a6.b.H(this.f10527b, iVar), this.f10534i, this.f10532g, this.f10533h);
        }
        this.f10535j = iVar2;
    }
}
