package androidx.compose.ui.platform;

import android.content.Context;
import android.view.Choreographer;

/* JADX INFO: loaded from: classes.dex */
public final class e3 extends j7.i implements i7.c {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f963s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ Object f964t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ Object f965u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e3(Object obj, int i9, Object obj2) {
        super(1);
        this.f963s = i9;
        this.f964t = obj;
        this.f965u = obj2;
    }

    public final void a(Throwable th) {
        switch (this.f963s) {
            case 2:
                s0 s0Var = (s0) this.f964t;
                Choreographer.FrameCallback frameCallback = (Choreographer.FrameCallback) this.f965u;
                s0Var.getClass();
                v4.d.m(frameCallback, "callback");
                synchronized (s0Var.f1084w) {
                    s0Var.f1086y.remove(frameCallback);
                }
                return;
            default:
                ((u0) this.f964t).f1119s.removeFrameCallback((Choreographer.FrameCallback) this.f965u);
                return;
        }
    }

    @Override // i7.c
    public final Object invoke(Object obj) {
        y6.l lVar = y6.l.f10897a;
        int i9 = this.f963s;
        Object obj2 = this.f965u;
        Object obj3 = this.f964t;
        switch (i9) {
            case 0:
                r rVar = (r) obj;
                v4.d.m(rVar, "it");
                WrappedComposition wrappedComposition = (WrappedComposition) obj3;
                if (!wrappedComposition.f899u) {
                    androidx.lifecycle.p lifecycle = rVar.f1068a.getLifecycle();
                    i7.e eVar = (i7.e) obj2;
                    wrappedComposition.f901w = eVar;
                    if (wrappedComposition.f900v == null) {
                        wrappedComposition.f900v = lifecycle;
                        lifecycle.a(wrappedComposition);
                    } else if (((androidx.lifecycle.x) lifecycle).f1608c.compareTo(androidx.lifecycle.o.f1575u) >= 0) {
                        wrappedComposition.f898t.e(q4.a.D(new d3(wrappedComposition, eVar, 1), true, -2000640158));
                    }
                }
                return lVar;
            case 1:
                v4.d.m((c0.w0) obj, "$this$DisposableEffect");
                Context context = (Context) obj3;
                n0 n0Var = (n0) obj2;
                context.getApplicationContext().registerComponentCallbacks(n0Var);
                return new q.d1(context, 4, n0Var);
            case 2:
                a((Throwable) obj);
                return lVar;
            default:
                a((Throwable) obj);
                return lVar;
        }
    }
}
