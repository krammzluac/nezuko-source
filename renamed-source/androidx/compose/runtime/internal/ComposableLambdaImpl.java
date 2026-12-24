// [reconstructed] Original obfuscated name: j0.b
// [reconstructed] Recovered name: androidx.compose.runtime.internal.ComposableLambdaImpl (confidence: Tinggi)
// [reconstructed] Evidence: cast message `kotlin.Function3<@[ParameterName(name='p1')] Any?, @[ParameterName(name='c')] androidx.compose.runtime.Composer, @[ParameterName(name='changed')] Int, Any?>`; dibuat `q4.a.C(composer, key, lambda)`
// [reconstructed] This comment was written during decompilation recovery;
// [reconstructed] the developer's original name/comments are NOT stored in the APK.
package androidx.compose.runtime.internal;

import androidx.compose.runtime.ComposerImpl;
import c0.j0;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImpl;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import i7.g;
import i7.h;
import kotlin.jvm.internal.Lambda;
import recovererecovered.d.HandlerAppCompatDialogHandler7.CoroutinesCollectionsSocket;
import java.io.Serializable;
import java.util.ArrayList;
import p.s;
import r.u;
import u.p;

/* JADX INFO: loaded from: classes.dex */
public final class ComposableLambdaImpl implements a {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f5609s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final boolean f5610t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Object f5611u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public u1 f5612v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public ArrayList f5613w;

    public ComposableLambdaImpl(int i9, boolean z) {
        this.f5609s = i9;
        this.f5610t = z;
    }

    public final Object a(Object obj, m mVar, int i9) {
        recovered.v4.DiDalamnyaXLong.m(mVar, "c");
        d0 d0Var = (d0) mVar;
        d0Var.V(this.f5609s);
        d(d0Var);
        int iN = d0Var.e(this) ? recovered.q4.KBComposeRuntimeAndroidX.n(2, 1) : recovered.q4.KBComposeRuntimeAndroidX.n(1, 1);
        Object obj2 = this.f5611u;
        recovered.v4.DiDalamnyaXLong.k(obj2, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = 'p1')] kotlin.Any?, @[ParameterName(name = 'c')] androidx.compose.runtime.Composer, @[ParameterName(name = 'changed')] kotlin.Int, kotlin.Any?>");
        v.e(3, obj2);
        Object objInvoke = ((f) obj2).invoke(obj, d0Var, Integer.valueOf(iN | i9));
        u1 u1VarS = d0Vaandroidx.compose.foundation.BorderStroke();
        if (u1VarS != null) {
            u1VarS.f2632d = new p(i9, 5, this, obj);
        }
        return objInvoke;
    }

    public final Object ComposableLambdaImpl(Object obj, Object obj2, m mVar, int i9) {
        recovered.v4.DiDalamnyaXLong.m(mVar, "c");
        d0 d0Var = (d0) mVar;
        d0Var.V(this.f5609s);
        d(d0Var);
        int iN = d0Var.e(this) ? recovered.q4.KBComposeRuntimeAndroidX.n(2, 2) : recovered.q4.KBComposeRuntimeAndroidX.n(1, 2);
        Object obj3 = this.f5611u;
        recovered.v4.DiDalamnyaXLong.k(obj3, "null cannot be cast to non-null type kotlin.Function4<@[ParameterName(name = 'p1')] kotlin.Any?, @[ParameterName(name = 'p2')] kotlin.Any?, @[ParameterName(name = 'c')] androidx.compose.runtime.Composer, @[ParameterName(name = 'changed')] kotlin.Int, kotlin.Any?>");
        v.e(4, obj3);
        Object objZ = ((g) obj3).z(obj, obj2, d0Var, Integer.valueOf(iN | i9));
        u1 u1VarS = d0Vaandroidx.compose.foundation.BorderStroke();
        if (u1VarS != null) {
            u1VarS.f2632d = new u(this, obj, obj2, i9, 1);
        }
        return objZ;
    }

    public final Object c(Object obj, Object obj2, Object obj3, m mVar, int i9) {
        recovered.v4.DiDalamnyaXLong.m(mVar, "c");
        d0 d0Var = (d0) mVar;
        d0Var.V(this.f5609s);
        d(d0Var);
        int iN = d0Var.e(this) ? recovered.q4.KBComposeRuntimeAndroidX.n(2, 3) : recovered.q4.KBComposeRuntimeAndroidX.n(1, 3);
        Object obj4 = this.f5611u;
        recovered.v4.DiDalamnyaXLong.k(obj4, "null cannot be cast to non-null type kotlin.Function5<@[ParameterName(name = 'p1')] kotlin.Any?, @[ParameterName(name = 'p2')] kotlin.Any?, @[ParameterName(name = 'p3')] kotlin.Any?, @[ParameterName(name = 'c')] androidx.compose.runtime.Composer, @[ParameterName(name = 'changed')] kotlin.Int, kotlin.Any?>");
        v.e(5, obj4);
        Object objI = ((h) obj4).i(obj, obj2, obj3, d0Var, Integer.valueOf(iN | i9));
        u1 u1VarS = d0Vaandroidx.compose.foundation.BorderStroke();
        if (u1VarS != null) {
            u1VarS.f2632d = new s(this, obj, obj2, obj3, i9);
        }
        return objI;
    }

    public final void d(m mVar) {
        u1 u1VarV;
        if (!this.f5610t || (u1VarV = ((d0) mVar).v()) == null) {
            return;
        }
        u1VarV.f2629a |= 1;
        if (recovered.q4.KBComposeRuntimeAndroidX.t0(this.f5612v, u1VarV)) {
            this.f5612v = u1VarV;
            return;
        }
        ArrayList arrayList = this.f5613w;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.f5613w = arrayList;
        } else {
            int size = arrayList.size();
            for (int i9 = 0; i9 < size; i9++) {
                if (recovered.q4.KBComposeRuntimeAndroidX.t0((u1) arrayList.get(i9), u1VarV)) {
                    arrayList.set(i9, u1VarV);
                    return;
                }
            }
        }
        arrayList.add(u1VarV);
    }

    public final void e(i iVar) {
        recovered.v4.DiDalamnyaXLong.m(iVar, "block");
        if (recovered.v4.DiDalamnyaXLong.c(this.f5611u, iVar)) {
            return;
        }
        boolean z = this.f5611u == null;
        this.f5611u = iVar;
        if (z || !this.f5610t) {
            return;
        }
        u1 u1Var = this.f5612v;
        if (u1Var != null) {
            j0 j0Var = u1Var.f2630b;
            if (j0Var != null) {
                j0Var.q(u1Var, null);
            }
            this.f5612v = null;
        }
        ArrayList arrayList = this.f5613w;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i9 = 0; i9 < size; i9++) {
                u1 u1Var2 = (u1) arrayList.get(i9);
                j0 j0Var2 = u1Var2.f2630b;
                if (j0Var2 != null) {
                    j0Var2.q(u1Var2, null);
                }
            }
            arrayList.clear();
        }
    }

    @Override // i7.h
    public final /* bridge */ /* synthetic */ Object i(Object obj, Object obj2, Object obj3, Object obj4, Serializable serializable) {
        return c(obj, obj2, obj3, (m) obj4, ((Number) serializable).intValue());
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        m mVar = (m) obj;
        int iIntValue = ((Number) obj2).intValue();
        recovered.v4.DiDalamnyaXLong.m(mVar, "c");
        d0 d0Var = (d0) mVar;
        d0Var.V(this.f5609s);
        d(d0Var);
        int iN = iIntValue | (d0Var.e(this) ? recovered.q4.KBComposeRuntimeAndroidX.n(2, 0) : recovered.q4.KBComposeRuntimeAndroidX.n(1, 0));
        Object obj3 = this.f5611u;
        recovered.v4.DiDalamnyaXLong.k(obj3, "null cannot be cast to non-null type kotlin.Function2<@[ParameterName(name = 'c')] androidx.compose.runtime.Composer, @[ParameterName(name = 'changed')] kotlin.Int, kotlin.Any?>");
        v.e(2, obj3);
        Object objInvoke = ((e) obj3).invoke(d0Var, Integer.valueOf(iN));
        u1 u1VarS = d0Vaandroidx.compose.foundation.BorderStroke();
        if (u1VarS != null) {
            v.e(2, this);
            u1VarS.f2632d = this;
        }
        return objInvoke;
    }

    @Override // i7.g
    public final /* bridge */ /* synthetic */ Object z(Object obj, Object obj2, Object obj3, Object obj4) {
        return b(obj, obj2, (m) obj3, ((Number) obj4).intValue());
    }

    @Override // kotlin.jvm.functions.Function3
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return a(obj, (m) obj2, ((Number) obj3).intValue());
    }
}
