package androidx.compose.ui.platform;

import android.view.Choreographer;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class r0 implements Choreographer.FrameCallback, Runnable {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ s0 f1070s;

    public r0(s0 s0Var) {
        this.f1070s = s0Var;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j5) {
        this.f1070s.f1083v.removeCallbacks(this);
        s0.K(this.f1070s);
        s0 s0Var = this.f1070s;
        synchronized (s0Var.f1084w) {
            if (s0Var.B) {
                s0Var.B = false;
                List list = s0Var.f1086y;
                s0Var.f1086y = s0Var.z;
                s0Var.z = list;
                int size = list.size();
                for (int i9 = 0; i9 < size; i9++) {
                    ((Choreographer.FrameCallback) list.get(i9)).doFrame(j5);
                }
                list.clear();
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        s0.K(this.f1070s);
        s0 s0Var = this.f1070s;
        synchronized (s0Var.f1084w) {
            if (s0Var.f1086y.isEmpty()) {
                s0Var.f1082u.removeFrameCallback(this);
                s0Var.B = false;
            }
        }
    }
}
