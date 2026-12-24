package c0;

import android.view.Choreographer;
import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class q0 implements Choreographer.FrameCallback {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ s7.g f2588s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ i7.c f2589t;

    public q0(s7.h hVar, i7.c cVar) {
        this.f2588s = hVar;
        this.f2589t = cVar;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j5) {
        Object objI;
        r0 r0Var = r0.f2605s;
        try {
            objI = this.f2589t.invoke(Long.valueOf(j5));
        } catch (Throwable th) {
            objI = c6.i(th);
        }
        this.f2588s.resumeWith(objI);
    }
}
