package androidx.compose.ui.platform;

import android.view.Choreographer;
import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class t0 implements Choreographer.FrameCallback {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ s7.g f1096s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ i7.c f1097t;

    public t0(s7.h hVar, u0 u0Var, i7.c cVar) {
        this.f1096s = hVar;
        this.f1097t = cVar;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j5) {
        Object objI;
        try {
            objI = this.f1097t.invoke(Long.valueOf(j5));
        } catch (Throwable th) {
            objI = c6.i(th);
        }
        this.f1096s.resumeWith(objI);
    }
}
