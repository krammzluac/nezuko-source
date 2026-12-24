package w;

import s0.d0;
import s0.v;
import s0.w;
import s0.z;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f9398a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f9399b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f9400c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b f9401d;

    public a(b bVar, b bVar2, b bVar3, b bVar4) {
        this.f9398a = bVar;
        this.f9399b = bVar2;
        this.f9400c = bVar3;
        this.f9401d = bVar4;
    }

    public static e b(a aVar, c cVar, c cVar2, c cVar3, int i9) {
        b bVar = cVar;
        if ((i9 & 1) != 0) {
            bVar = aVar.f9398a;
        }
        b bVar2 = (i9 & 2) != 0 ? aVar.f9399b : null;
        b bVar3 = cVar2;
        if ((i9 & 4) != 0) {
            bVar3 = aVar.f9400c;
        }
        b bVar4 = cVar3;
        if ((i9 & 8) != 0) {
            bVar4 = aVar.f9401d;
        }
        ((e) aVar).getClass();
        v4.d.m(bVar, "topStart");
        v4.d.m(bVar2, "topEnd");
        v4.d.m(bVar3, "bottomEnd");
        v4.d.m(bVar4, "bottomStart");
        return new e(bVar, bVar2, bVar3, bVar4);
    }

    @Override // s0.d0
    public final z a(long j5, i iVar, w1.b bVar) {
        v4.d.m(iVar, "layoutDirection");
        v4.d.m(bVar, "density");
        float fA = this.f9398a.a(j5, bVar);
        float fA2 = this.f9399b.a(j5, bVar);
        float fA3 = this.f9400c.a(j5, bVar);
        float fA4 = this.f9401d.a(j5, bVar);
        float fC = r0.f.c(j5);
        float f9 = fA + fA4;
        if (f9 > fC) {
            float f10 = fC / f9;
            fA *= f10;
            fA4 *= f10;
        }
        float f11 = fA2 + fA3;
        if (f11 > fC) {
            float f12 = fC / f11;
            fA2 *= f12;
            fA3 *= f12;
        }
        if (fA < 0.0f || fA2 < 0.0f || fA3 < 0.0f || fA4 < 0.0f) {
            throw new IllegalArgumentException(("Corner size in Px can't be negative(topStart = " + fA + ", topEnd = " + fA2 + ", bottomEnd = " + fA3 + ", bottomStart = " + fA4 + ")!").toString());
        }
        if (fA + fA2 + fA3 + fA4 == 0.0f) {
            return new v(q4.a.g(r0.c.f7783b, j5));
        }
        r0.d dVarG = q4.a.g(r0.c.f7783b, j5);
        i iVar2 = i.f9613s;
        float f13 = iVar == iVar2 ? fA : fA2;
        long jC = s7.z.c(f13, f13);
        if (iVar == iVar2) {
            fA = fA2;
        }
        long jC2 = s7.z.c(fA, fA);
        float f14 = iVar == iVar2 ? fA3 : fA4;
        long jC3 = s7.z.c(f14, f14);
        if (iVar != iVar2) {
            fA4 = fA3;
        }
        return new w(new r0.e(dVarG.f7789a, dVarG.f7790b, dVarG.f7791c, dVarG.f7792d, jC, jC2, jC3, s7.z.c(fA4, fA4)));
    }
}
