package h8;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class p implements i7.a {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final x f4954s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ u f4955t;

    public p(u uVar, x xVar) {
        this.f4955t = uVar;
        this.f4954s = xVar;
    }

    @Override // i7.a
    public final Object invoke() throws Throwable {
        b bVar;
        u uVar = this.f4955t;
        x xVar = this.f4954s;
        b bVar2 = b.f4878v;
        IOException e9 = null;
        try {
            xVar.b(this);
            while (xVar.a(false, this)) {
            }
            bVar = b.f4876t;
            try {
                try {
                    uVar.a(bVar, b.f4881y, null);
                } catch (IOException e10) {
                    e9 = e10;
                    b bVar3 = b.f4877u;
                    uVar.a(bVar3, bVar3, e9);
                }
            } catch (Throwable th) {
                th = th;
                uVar.a(bVar, bVar2, e9);
                b8.c.b(xVar);
                throw th;
            }
        } catch (IOException e11) {
            e9 = e11;
            bVar = bVar2;
        } catch (Throwable th2) {
            th = th2;
            bVar = bVar2;
            uVar.a(bVar, bVar2, e9);
            b8.c.b(xVar);
            throw th;
        }
        b8.c.b(xVar);
        return y6.l.f10897a;
    }
}
