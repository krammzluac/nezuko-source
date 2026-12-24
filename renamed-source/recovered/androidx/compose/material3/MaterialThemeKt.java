// [reconstructed] Original obfuscated name: androidx.compose.material3.g
// [reconstructed] Recovered name: recovered.androidx.compose.material3.MaterialThemeKt (confidence: Tinggi (bucket))
// [reconstructed] Evidence: `g.a(colorScheme, typography/shapes, content, composer,...)` dipanggil NezukoStateKt
// [reconstructed] This comment was written during decompilation recovery;
// [reconstructed] the developer's original name/comments are NOT stored in the APK.
package recovered.androidx.compose.material3;

import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.StaticCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImpl;
import r.q1;

/* JADX INFO: loaded from: classes.dex */
public abstract class MaterialThemeKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k1.p f776a = new k1.p(new k1.o());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a0.h f777b = new a0.h(0.16f, 0.12f, 0.08f, 0.12f);

    public static final void a(c cVar, u uVar, d0 d0Var, kotlin.jvm.functions.Function2 eVar, androidx.compose.runtime.Composer mVar, int i9, int i10) {
        c cVar2;
        int i11;
        u uVar2;
        d0 d0Var2;
        u uVar3;
        recovered.v4.DiDalamnyaXLong.m(eVar, "content");
        androidx.compose.runtime.ComposerImpl d0Var3 = (androidx.compose.runtime.ComposerImpl) mVar;
        d0Var3.V(-2127166334);
        if ((i9 & 14) == 0) {
            if ((i10 & 1) == 0) {
                cVar2 = cVar;
                int i12 = d0Var3.e(cVar2) ? 4 : 2;
                i11 = i12 | i9;
            } else {
                cVar2 = cVar;
            }
            i11 = i12 | i9;
        } else {
            cVar2 = cVar;
            i11 = i9;
        }
        if ((i9 & 112) == 0) {
            if ((i10 & 2) == 0) {
                uVar2 = uVar;
                int i13 = d0Var3.e(uVar2) ? 32 : 16;
                i11 |= i13;
            } else {
                uVar2 = uVar;
            }
            i11 |= i13;
        } else {
            uVar2 = uVar;
        }
        if ((i9 & 896) == 0) {
            if ((i10 & 4) == 0) {
                d0Var2 = d0Var;
                int i14 = d0Var3.e(d0Var2) ? 256 : 128;
                i11 |= i14;
            } else {
                d0Var2 = d0Var;
            }
            i11 |= i14;
        } else {
            d0Var2 = d0Var;
        }
        if ((i10 & 8) != 0) {
            i11 |= 3072;
        } else if ((i9 & 7168) == 0) {
            i11 |= d0Var3.g(eVar) ? 2048 : 1024;
        }
        if ((i11 & 5851) == 1170 && d0Var3.x()) {
            d0Var3.P();
            uVar3 = uVar2;
        } else {
            d0Var3.R();
            if ((i9 & 1) == 0 || d0Var3.w()) {
                if ((i10 & 1) != 0) {
                    cVar2 = (c) d0Var3.k(e.f773a);
                    i11 &= -15;
                }
                if ((i10 & 2) != 0) {
                    uVar2 = (u) d0Var3.k(v.f826a);
                    i11 &= -113;
                }
                if ((i10 & 4) != 0) {
                    d0Var2 = (d0) d0Var3.k(e0.f774a);
                    i11 &= -897;
                }
            } else {
                d0Var3.P();
                if ((i10 & 1) != 0) {
                    i11 &= -15;
                }
                if ((i10 & 2) != 0) {
                    i11 &= -113;
                }
                if ((i10 & 4) != 0) {
                    i11 &= -897;
                }
            }
            d0Var3.r();
            d0Var3.U(-492369756);
            Object objA = d0Var3.A();
            recovered.s5.CaseComposerEmptySentinel eVar2 = recovered.c0.AndroidxComposeRuntimeComposerKt.f2533s;
            if (objA == eVar2) {
                c cVar3 = new c(cVar2.a(), ((recovered.s0.AndroidxComposeUiGraphics) cVar2.f726b.getValue()).f8404a, ((recovered.s0.AndroidxComposeUiGraphics) cVar2.f727c.getValue()).f8404a, ((recovered.s0.AndroidxComposeUiGraphics) cVar2.f728d.getValue()).f8404a, ((recovered.s0.AndroidxComposeUiGraphics) cVar2.f729e.getValue()).f8404a, ((recovered.s0.AndroidxComposeUiGraphics) cVar2.f730f.getValue()).f8404a, ((recovered.s0.AndroidxComposeUiGraphics) cVar2.f731g.getValue()).f8404a, ((recovered.s0.AndroidxComposeUiGraphics) cVar2.f732h.getValue()).f8404a, ((recovered.s0.AndroidxComposeUiGraphics) cVar2.f733i.getValue()).f8404a, ((recovered.s0.AndroidxComposeUiGraphics) cVar2.f734j.getValue()).f8404a, ((recovered.s0.AndroidxComposeUiGraphics) cVar2.f735k.getValue()).f8404a, ((recovered.s0.AndroidxComposeUiGraphics) cVar2.f736l.getValue()).f8404a, ((recovered.s0.AndroidxComposeUiGraphics) cVar2.f737m.getValue()).f8404a, ((recovered.s0.AndroidxComposeUiGraphics) cVar2.f738n.getValue()).f8404a, ((recovered.s0.AndroidxComposeUiGraphics) cVar2.f739o.getValue()).f8404a, cVar2.b(), ((recovered.s0.AndroidxComposeUiGraphics) cVar2.f741recovered.q.AnimateAsStateKtetValue()).f8404a, ((recovered.s0.AndroidxComposeUiGraphics) cVar2.f742r.getValue()).f8404a, ((recovered.s0.AndroidxComposeUiGraphics) cVar2.f743s.getValue()).f8404a, ((recovered.s0.AndroidxComposeUiGraphics) cVar2.f744t.getValue()).f8404a, ((recovered.s0.AndroidxComposeUiGraphics) cVar2.f745u.getValue()).f8404a, ((recovered.s0.AndroidxComposeUiGraphics) cVar2.f746v.getValue()).f8404a, ((recovered.s0.AndroidxComposeUiGraphics) cVar2.f747w.getValue()).f8404a, ((recovered.s0.AndroidxComposeUiGraphics) cVar2.f748x.getValue()).f8404a, ((recovered.s0.AndroidxComposeUiGraphics) cVar2.f749y.getValue()).f8404a, ((recovered.s0.AndroidxComposeUiGraphics) cVar2.z.getValue()).f8404a, ((recovered.s0.AndroidxComposeUiGraphics) cVar2.A.getValue()).f8404a, ((recovered.s0.AndroidxComposeUiGraphics) cVar2.B.getValue()).f8404a, ((recovered.s0.AndroidxComposeUiGraphics) cVar2.C.getValue()).f8404a);
                d0Var3 = d0Var3;
                d0Var3.e0(cVar3);
                objA = cVar3;
            }
            d0Var3.q(false);
            c cVar4 = (c) objA;
            t2 t2Var = e.f773a;
            recovered.v4.DiDalamnyaXLong.m(cVar4, "<this>");
            c cVar5 = cVar2;
            recovered.v4.DiDalamnyaXLong.m(cVar5, "other");
            cVar4.f725a.a(new recovered.s0.AndroidxComposeUiGraphics(cVar5.a()));
            cVar4.f726b.a(new recovered.s0.AndroidxComposeUiGraphics(((recovered.s0.AndroidxComposeUiGraphics) cVar5.f726b.getValue()).f8404a));
            cVar4.f727c.a(new recovered.s0.AndroidxComposeUiGraphics(((recovered.s0.AndroidxComposeUiGraphics) cVar5.f727c.getValue()).f8404a));
            cVar4.f728d.a(new recovered.s0.AndroidxComposeUiGraphics(((recovered.s0.AndroidxComposeUiGraphics) cVar5.f728d.getValue()).f8404a));
            cVar4.f729e.a(new recovered.s0.AndroidxComposeUiGraphics(((recovered.s0.AndroidxComposeUiGraphics) cVar5.f729e.getValue()).f8404a));
            cVar4.f730f.a(new recovered.s0.AndroidxComposeUiGraphics(((recovered.s0.AndroidxComposeUiGraphics) cVar5.f730f.getValue()).f8404a));
            cVar4.f731g.a(new recovered.s0.AndroidxComposeUiGraphics(((recovered.s0.AndroidxComposeUiGraphics) cVar5.f731g.getValue()).f8404a));
            cVar4.f732h.a(new recovered.s0.AndroidxComposeUiGraphics(((recovered.s0.AndroidxComposeUiGraphics) cVar5.f732h.getValue()).f8404a));
            cVar4.f733i.a(new recovered.s0.AndroidxComposeUiGraphics(((recovered.s0.AndroidxComposeUiGraphics) cVar5.f733i.getValue()).f8404a));
            cVar4.f734j.a(new recovered.s0.AndroidxComposeUiGraphics(((recovered.s0.AndroidxComposeUiGraphics) cVar5.f734j.getValue()).f8404a));
            cVar4.f735k.a(new recovered.s0.AndroidxComposeUiGraphics(((recovered.s0.AndroidxComposeUiGraphics) cVar5.f735k.getValue()).f8404a));
            cVar4.f736l.a(new recovered.s0.AndroidxComposeUiGraphics(((recovered.s0.AndroidxComposeUiGraphics) cVar5.f736l.getValue()).f8404a));
            cVar4.f737m.a(new recovered.s0.AndroidxComposeUiGraphics(((recovered.s0.AndroidxComposeUiGraphics) cVar5.f737m.getValue()).f8404a));
            cVar4.f738n.a(new recovered.s0.AndroidxComposeUiGraphics(((recovered.s0.AndroidxComposeUiGraphics) cVar5.f738n.getValue()).f8404a));
            cVar4.f739o.a(new recovered.s0.AndroidxComposeUiGraphics(((recovered.s0.AndroidxComposeUiGraphics) cVar5.f739o.getValue()).f8404a));
            cVar4.f740p.a(new recovered.s0.AndroidxComposeUiGraphics(cVar5.b()));
            cVar4.f741q.a(new recovered.s0.AndroidxComposeUiGraphics(((recovered.s0.AndroidxComposeUiGraphics) cVar5.f741recovered.q.AnimateAsStateKtetValue()).f8404a));
            cVar4.f742r.a(new recovered.s0.AndroidxComposeUiGraphics(((recovered.s0.AndroidxComposeUiGraphics) cVar5.f742r.getValue()).f8404a));
            cVar4.f743s.a(new recovered.s0.AndroidxComposeUiGraphics(((recovered.s0.AndroidxComposeUiGraphics) cVar5.f743s.getValue()).f8404a));
            cVar4.f744t.a(new recovered.s0.AndroidxComposeUiGraphics(((recovered.s0.AndroidxComposeUiGraphics) cVar5.f744t.getValue()).f8404a));
            cVar4.f745u.a(new recovered.s0.AndroidxComposeUiGraphics(((recovered.s0.AndroidxComposeUiGraphics) cVar5.f745u.getValue()).f8404a));
            cVar4.f746v.a(new recovered.s0.AndroidxComposeUiGraphics(((recovered.s0.AndroidxComposeUiGraphics) cVar5.f746v.getValue()).f8404a));
            cVar4.f747w.a(new recovered.s0.AndroidxComposeUiGraphics(((recovered.s0.AndroidxComposeUiGraphics) cVar5.f747w.getValue()).f8404a));
            cVar4.f748x.a(new recovered.s0.AndroidxComposeUiGraphics(((recovered.s0.AndroidxComposeUiGraphics) cVar5.f748x.getValue()).f8404a));
            cVar4.f749y.a(new recovered.s0.AndroidxComposeUiGraphics(((recovered.s0.AndroidxComposeUiGraphics) cVar5.f749y.getValue()).f8404a));
            cVar4.z.a(new recovered.s0.AndroidxComposeUiGraphics(((recovered.s0.AndroidxComposeUiGraphics) cVar5.z.getValue()).f8404a));
            cVar4.A.a(new recovered.s0.AndroidxComposeUiGraphics(((recovered.s0.AndroidxComposeUiGraphics) cVar5.A.getValue()).f8404a));
            cVar4.B.a(new recovered.s0.AndroidxComposeUiGraphics(((recovered.s0.AndroidxComposeUiGraphics) cVar5.B.getValue()).f8404a));
            cVar4.C.a(new recovered.s0.AndroidxComposeUiGraphics(((recovered.s0.AndroidxComposeUiGraphics) cVar5.C.getValue()).f8404a));
            a0.e eVarA = a0.u.a(0.0f, d0Var3, 0, 7);
            d0Var3.U(1866455512);
            long jA = cVar4.a();
            recovered.s0.AndroidxComposeUiGraphics rVar = new recovered.s0.AndroidxComposeUiGraphics(jA);
            d0Var3.U(1157296644);
            boolean zE = d0Var3.e(rVar);
            Object objA2 = d0Var3.A();
            if (zE || objA2 == eVar2) {
                objA2 = new y.c(jA, recovered.s0.AndroidxComposeUiGraphics.b(jA, 0.4f));
                d0Var3.e0(objA2);
            }
            d0Var3.q(false);
            d0Var3.q(false);
            uVar3 = uVar2;
            d0Var2 = d0Var2;
            recovered.c0.AndroidxComposeRuntimeCompositionLocalKt.a(new t1[]{e.f773a.b(cVar4), q1.f7696a.b(eVarA), a0.x.f102a.b(q.f808a), v.f826a.b(uVar3), y.d.f10692a.b((y.c) objA2), e0.f774a.b(d0Var2)}, recovered.q4.KBComposeRuntimeAndroidX.C(d0Var3, -1066563262, new u.p(i11, 2, d0Var2, eVar)), d0Var3, 56);
            cVar2 = cVar5;
        }
        d0 d0Var4 = d0Var2;
        u1 u1VarS = d0Var3.s();
        if (u1VarS == null) {
            return;
        }
        u1VarS.f2632d = new r(cVar2, uVar3, d0Var4, eVar, i9, i10);
    }

    public static a b(long j5, androidx.compose.runtime.Composer mVar, int i9, int i10) {
        androidx.compose.runtime.ComposerImpl d0Var = (androidx.compose.runtime.ComposerImpl) mVar;
        d0Var.U(-1589582123);
        if ((i10 & 1) != 0) {
            float f9 = b0.e.f2036a;
            j5 = e.c(27, d0Var);
        }
        long j9 = j5;
        a aVar = new a(j9, (i10 & 2) != 0 ? e.a(j9, d0Var) : 0L, (i10 & 4) != 0 ? androidx.compose.ui.graphics.a.f(recovered.s0.AndroidxComposeUiGraphics.b(e.c(b0.e.f2038c, d0Var), 0.38f), e.b((c) d0Var.k(e.f773a), b0.e.f2039d)) : 0L, (i10 & 8) != 0 ? recovered.s0.AndroidxComposeUiGraphics.b(e.a(j9, d0Var), 0.38f) : 0L);
        d0Var.q(false);
        return aVar;
    }
}
