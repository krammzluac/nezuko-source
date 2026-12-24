package e8;

import a8.x;
import h8.g0;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f4231a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k f4232b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i f4233c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a8.m f4234d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final e f4235e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final f8.d f4236f;

    public d(i iVar, a8.m mVar, e eVar, f8.d dVar) {
        v4.d.m(mVar, "eventListener");
        this.f4233c = iVar;
        this.f4234d = mVar;
        this.f4235e = eVar;
        this.f4236f = dVar;
        this.f4232b = dVar.h();
    }

    public final IOException a(boolean z, boolean z8, IOException iOException) {
        if (iOException != null) {
            c(iOException);
        }
        a8.m mVar = this.f4234d;
        i iVar = this.f4233c;
        if (z8) {
            if (iOException != null) {
                mVar.getClass();
                v4.d.m(iVar, "call");
            } else {
                mVar.getClass();
                v4.d.m(iVar, "call");
            }
        }
        if (z) {
            mVar.getClass();
            if (iOException != null) {
                v4.d.m(iVar, "call");
            } else {
                v4.d.m(iVar, "call");
            }
        }
        return iVar.g(this, z8, z, iOException);
    }

    public final x b(boolean z) throws IOException {
        try {
            x xVarF = this.f4236f.f(z);
            if (xVarF != null) {
                xVarF.f512m = this;
            }
            return xVarF;
        } catch (IOException e9) {
            this.f4234d.getClass();
            v4.d.m(this.f4233c, "call");
            c(e9);
            throw e9;
        }
    }

    public final void c(IOException iOException) {
        int i9;
        this.f4235e.c(iOException);
        k kVarH = this.f4236f.h();
        i iVar = this.f4233c;
        synchronized (kVarH) {
            try {
                v4.d.m(iVar, "call");
                if (iOException instanceof g0) {
                    if (((g0) iOException).f4931s == h8.b.f4880x) {
                        int i10 = kVarH.f4272m + 1;
                        kVarH.f4272m = i10;
                        if (i10 > 1) {
                            kVarH.f4268i = true;
                            kVarH.f4270k++;
                        }
                    } else if (((g0) iOException).f4931s != h8.b.f4881y || !iVar.E) {
                        kVarH.f4268i = true;
                        i9 = kVarH.f4270k;
                        kVarH.f4270k = i9 + 1;
                    }
                } else if (kVarH.f4265f == null || (iOException instanceof h8.a)) {
                    kVarH.f4268i = true;
                    if (kVarH.f4271l == 0) {
                        k.d(iVar.H, kVarH.f4276q, iOException);
                        i9 = kVarH.f4270k;
                        kVarH.f4270k = i9 + 1;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
