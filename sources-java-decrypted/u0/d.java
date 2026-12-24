package u0;

import s0.p;
import s7.z;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f8946a;

    public d(b bVar) {
        this.f8946a = bVar;
    }

    public final void a(float f9, float f10, float f11, float f12) {
        b bVar = this.f8946a;
        p pVarA = bVar.a();
        long jI = z.i(r0.f.d(bVar.b()) - (f11 + f9), r0.f.b(bVar.b()) - (f12 + f10));
        if (r0.f.d(jI) < 0.0f || r0.f.b(jI) < 0.0f) {
            throw new IllegalArgumentException("Width and height must be greater than or equal to zero".toString());
        }
        bVar.c(jI);
        pVarA.o(f9, f10);
    }
}
