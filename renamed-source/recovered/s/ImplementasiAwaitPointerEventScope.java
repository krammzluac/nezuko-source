// [reconstructed] Original obfuscated name: s.x0
// [reconstructed] Recovered name: recovered.s.ImplementasiAwaitPointerEventScope (confidence: Sedang)
// [reconstructed] Evidence: string `The press gesture was canceled.`, method await suspend `a/b/c(Continuation)`
// [reconstructed] This comment was written during decompilation recovery;
// [reconstructed] the developer's original name/comments are NOT stored in the APK.
package recovered.s;

import recovered.w4.FirebaseAnalyticsAndroidXDrawable;

/* JADX INFO: loaded from: classes.dex */
public final class ImplementasiAwaitPointerEventScope implements t0, androidx.compose.ui.unit.Density {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.unit.Density f8306s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f8307t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f8308u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final z7.d f8309v;

    public ImplementasiAwaitPointerEventScope(androidx.compose.ui.input.pointer.PointerInputScope wVar) {
        recovered.v4.DiDalamnyaXLong.m(wVar, "density");
        this.f8306s = wVar;
        this.f8309v = new z7.d(false);
    }

    @Override // androidx.compose.ui.unit.Density
    public final float D(int i9) {
        return this.f8306s.D(i9);
    }

    @Override // androidx.compose.ui.unit.Density
    public final float E(float f9) {
        return this.f8306s.E(f9);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(kotlin.coroutines.Continuation eVar) {
        u0 u0Var;
        if (eVar instanceof u0) {
            u0Var = (u0) eVar;
            int i9 = u0Var.f8256u;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                u0Var.f8256u = i9 - Integer.MIN_VALUE;
            } else {
                u0Var = new u0(this, eVar);
            }
        } else {
            u0Var = new u0(this, eVar);
        }
        Object objC = u0Var.f8254s;
        Object obj = kotlin.coroutines.intrinsics.CoroutineSingletons.f4017s;
        int i10 = u0Var.f8256u;
        if (i10 == 0) {
            c6.w(objC);
            u0Var.f8256u = 1;
            objC = c(u0Var);
            if (objC == obj) {
                return obj;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c6.w(objC);
        }
        if (((Boolean) objC).booleanValue()) {
            return kotlin.Unit.f10897a;
        }
        throw new p0("The press gesture was canceled.");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(kotlin.coroutines.Continuation eVar) {
        v0 v0Var;
        x0 x0Var;
        if (eVar instanceof v0) {
            v0Var = (v0) eVar;
            int i9 = v0Var.f8280v;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                v0Var.f8280v = i9 - Integer.MIN_VALUE;
            } else {
                v0Var = new v0(this, eVar);
            }
        } else {
            v0Var = new v0(this, eVar);
        }
        Object obj = v0Var.f8278t;
        kotlin.coroutines.intrinsics.CoroutineSingletons aVar = kotlin.coroutines.intrinsics.CoroutineSingletons.f4017s;
        int i10 = v0Var.f8280v;
        if (i10 == 0) {
            c6.w(obj);
            v0Var.f8277s = this;
            v0Var.f8280v = 1;
            if (this.f8309v.d(null, v0Var) == aVar) {
                return aVar;
            }
            x0Var = this;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            x0Var = v0Var.f8277s;
            c6.w(obj);
        }
        x0Var.f8307t = false;
        x0Var.f8308u = false;
        return kotlin.Unit.f10897a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(kotlin.coroutines.Continuation eVar) {
        w0 w0Var;
        x0 x0Var;
        if (eVar instanceof w0) {
            w0Var = (w0) eVar;
            int i9 = w0Var.f8295v;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                w0Var.f8295v = i9 - Integer.MIN_VALUE;
            } else {
                w0Var = new w0(this, eVar);
            }
        } else {
            w0Var = new w0(this, eVar);
        }
        Object obj = w0Var.f8293t;
        kotlin.coroutines.intrinsics.CoroutineSingletons aVar = kotlin.coroutines.intrinsics.CoroutineSingletons.f4017s;
        int i10 = w0Var.f8295v;
        if (i10 == 0) {
            c6.w(obj);
            if (this.f8307t || this.f8308u) {
                x0Var = this;
            } else {
                w0Var.f8292s = this;
                w0Var.f8295v = 1;
                if (this.f8309v.d(null, w0Var) == aVar) {
                    return aVar;
                }
                x0Var = this;
            }
            return Boolean.valueOf(x0Var.f8307t);
        }
        if (i10 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        x0Var = w0Var.f8292s;
        c6.w(obj);
        x0Var.f8309v.e(null);
        return Boolean.valueOf(x0Var.f8307t);
    }

    @Override // androidx.compose.ui.unit.Density
    public final int g(float f9) {
        return this.f8306s.g(f9);
    }

    @Override // androidx.compose.ui.unit.Density
    public final float getDensity() {
        return this.f8306s.getDensity();
    }

    @Override // androidx.compose.ui.unit.Density
    public final float k() {
        return this.f8306s.k();
    }

    @Override // androidx.compose.ui.unit.Density
    public final long p(long j5) {
        return this.f8306s.p(j5);
    }

    @Override // androidx.compose.ui.unit.Density
    public final float r(float f9) {
        return this.f8306s.r(f9);
    }

    @Override // androidx.compose.ui.unit.Density
    public final float s(long j5) {
        return this.f8306s.s(j5);
    }
}
