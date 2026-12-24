package f8;

import a8.r;
import a8.s;
import a8.y;
import e8.i;
import j.w;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4414a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i f4415b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f4416c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f4417d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final e8.d f4418e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final w f4419f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f4420g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f4421h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f4422i;

    public f(i iVar, List list, int i9, e8.d dVar, w wVar, int i10, int i11, int i12) {
        v4.d.m(iVar, "call");
        v4.d.m(list, "interceptors");
        v4.d.m(wVar, "request");
        this.f4415b = iVar;
        this.f4416c = list;
        this.f4417d = i9;
        this.f4418e = dVar;
        this.f4419f = wVar;
        this.f4420g = i10;
        this.f4421h = i11;
        this.f4422i = i12;
    }

    public static f a(f fVar, int i9, e8.d dVar, w wVar, int i10) {
        if ((i10 & 1) != 0) {
            i9 = fVar.f4417d;
        }
        int i11 = i9;
        if ((i10 & 2) != 0) {
            dVar = fVar.f4418e;
        }
        e8.d dVar2 = dVar;
        if ((i10 & 4) != 0) {
            wVar = fVar.f4419f;
        }
        w wVar2 = wVar;
        int i12 = (i10 & 8) != 0 ? fVar.f4420g : 0;
        int i13 = (i10 & 16) != 0 ? fVar.f4421h : 0;
        int i14 = (i10 & 32) != 0 ? fVar.f4422i : 0;
        fVar.getClass();
        v4.d.m(wVar2, "request");
        return new f(fVar.f4415b, fVar.f4416c, i11, dVar2, wVar2, i12, i13, i14);
    }

    public final y b(w wVar) {
        v4.d.m(wVar, "request");
        List list = this.f4416c;
        int size = list.size();
        int i9 = this.f4417d;
        if (i9 >= size) {
            throw new IllegalStateException("Check failed.".toString());
        }
        this.f4414a++;
        e8.d dVar = this.f4418e;
        if (dVar != null) {
            if (!dVar.f4235e.b((r) wVar.f5544c)) {
                throw new IllegalStateException(("network interceptor " + ((s) list.get(i9 - 1)) + " must retain the same host and port").toString());
            }
            if (this.f4414a != 1) {
                throw new IllegalStateException(("network interceptor " + ((s) list.get(i9 - 1)) + " must call proceed() exactly once").toString());
            }
        }
        int i10 = i9 + 1;
        f fVarA = a(this, i10, null, wVar, 58);
        s sVar = (s) list.get(i9);
        y yVarA = sVar.a(fVarA);
        if (yVarA == null) {
            throw new NullPointerException("interceptor " + sVar + " returned null");
        }
        if (dVar != null && i10 < list.size() && fVarA.f4414a != 1) {
            throw new IllegalStateException(("network interceptor " + sVar + " must call proceed() exactly once").toString());
        }
        if (yVarA.f519y != null) {
            return yVarA;
        }
        throw new IllegalStateException(("interceptor " + sVar + " returned a response with no body").toString());
    }
}
