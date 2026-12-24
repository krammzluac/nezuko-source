package x;

import androidx.compose.ui.platform.f1;
import c0.d0;
import c0.m;
import c0.s2;
import k1.t;
import k1.z;
import n0.o;
import u.a0;
import u.k0;
import u.l0;

/* JADX INFO: loaded from: classes.dex */
public final class f extends j7.i implements i7.f {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f10514s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ int f10515t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ z f10516u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(int i9, int i10, z zVar) {
        super(3);
        this.f10514s = i9;
        this.f10515t = i10;
        this.f10516u = zVar;
    }

    @Override // i7.f
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Object l0Var;
        ((Number) obj3).intValue();
        v4.d.m((o) obj, "$this$composed");
        d0 d0Var = (d0) ((m) obj2);
        d0Var.U(408240218);
        int i9 = this.f10514s;
        int i10 = this.f10515t;
        q4.a.J0(i9, i10);
        if (i9 == 1 && i10 == Integer.MAX_VALUE) {
            l0Var = n0.l.f6638s;
        } else {
            w1.b bVar = (w1.b) d0Var.k(f1.f973e);
            p1.d dVar = (p1.d) d0Var.k(f1.f976h);
            w1.i iVar = (w1.i) d0Var.k(f1.f979k);
            d0Var.U(511388516);
            z zVar = this.f10516u;
            boolean zE = d0Var.e(zVar) | d0Var.e(iVar);
            Object objA = d0Var.A();
            s5.e eVar = c0.l.f2533s;
            if (zE || objA == eVar) {
                objA = a6.b.H(zVar, iVar);
                d0Var.e0(objA);
            }
            d0Var.q(false);
            z zVar2 = (z) objA;
            d0Var.U(511388516);
            boolean zE2 = d0Var.e(dVar) | d0Var.e(zVar2);
            Object objA2 = d0Var.A();
            if (zE2 || objA2 == eVar) {
                t tVar = zVar2.f5893a;
                p1.e eVar2 = tVar.f5857f;
                p1.l lVar = tVar.f5854c;
                if (lVar == null) {
                    lVar = p1.l.f7031u;
                }
                p1.j jVar = tVar.f5855d;
                int i11 = jVar != null ? jVar.f7028a : 0;
                p1.k kVar = tVar.f5856e;
                objA2 = ((p1.f) dVar).b(eVar2, lVar, i11, kVar != null ? kVar.f7029a : 1);
                d0Var.e0(objA2);
            }
            d0Var.q(false);
            s2 s2Var = (s2) objA2;
            Object[] objArr = {bVar, dVar, zVar, iVar, s2Var.getValue()};
            d0Var.U(-568225417);
            boolean zE3 = false;
            for (int i12 = 0; i12 < 5; i12++) {
                zE3 |= d0Var.e(objArr[i12]);
            }
            Object objA3 = d0Var.A();
            if (zE3 || objA3 == eVar) {
                objA3 = Integer.valueOf((int) (k.a(zVar2, bVar, dVar, k.f10537a, 1) & 4294967295L));
                d0Var.e0(objA3);
            }
            d0Var.q(false);
            int iIntValue = ((Number) objA3).intValue();
            Object[] objArr2 = {bVar, dVar, zVar, iVar, s2Var.getValue()};
            d0Var.U(-568225417);
            boolean zE4 = false;
            for (int i13 = 0; i13 < 5; i13++) {
                zE4 |= d0Var.e(objArr2[i13]);
            }
            Object objA4 = d0Var.A();
            if (zE4 || objA4 == eVar) {
                StringBuilder sb = new StringBuilder();
                String str = k.f10537a;
                sb.append(str);
                sb.append('\n');
                sb.append(str);
                objA4 = Integer.valueOf((int) (k.a(zVar2, bVar, dVar, sb.toString(), 2) & 4294967295L));
                d0Var.e0(objA4);
            }
            d0Var.q(false);
            int iIntValue2 = ((Number) objA4).intValue() - iIntValue;
            Integer numValueOf = i9 == 1 ? null : Integer.valueOf(((i9 - 1) * iIntValue2) + iIntValue);
            Integer numValueOf2 = i10 != Integer.MAX_VALUE ? Integer.valueOf(((i10 - 1) * iIntValue2) + iIntValue) : null;
            float fD = numValueOf != null ? bVar.D(numValueOf.intValue()) : Float.NaN;
            float fD2 = numValueOf2 != null ? bVar.D(numValueOf2.intValue()) : Float.NaN;
            a0 a0Var = k0.f8887a;
            l0Var = new l0(0.0f, fD, 0.0f, fD2, 5);
        }
        d0Var.q(false);
        return l0Var;
    }
}
