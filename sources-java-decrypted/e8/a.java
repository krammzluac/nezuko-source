package e8;

import a8.s;
import a8.u;
import a8.y;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class a implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f4217a = new a();

    @Override // a8.s
    public final y a(f8.f fVar) throws IOException {
        i iVar = fVar.f4415b;
        iVar.getClass();
        synchronized (iVar) {
            try {
                if (!iVar.D) {
                    throw new IllegalStateException("released".toString());
                }
                if (!(!iVar.C)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                if (!(!iVar.B)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        e eVar = iVar.f4258x;
        v4.d.j(eVar);
        u uVar = iVar.H;
        v4.d.m(uVar, "client");
        try {
            d dVar = new d(iVar, iVar.f4254t, eVar, eVar.a(fVar.f4420g, fVar.f4421h, fVar.f4422i, uVar.f487x, !v4.d.c((String) fVar.f4419f.f5545d, "GET")).k(uVar, fVar));
            iVar.A = dVar;
            iVar.F = dVar;
            synchronized (iVar) {
                iVar.B = true;
                iVar.C = true;
            }
            if (iVar.E) {
                throw new IOException("Canceled");
            }
            return f8.f.a(fVar, 0, dVar, null, 61).b(fVar.f4419f);
        } catch (n e9) {
            eVar.c(e9.f4283s);
            throw e9;
        } catch (IOException e10) {
            eVar.c(e10);
            throw new n(e10);
        }
    }
}
