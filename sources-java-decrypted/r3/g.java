package r3;

import android.view.Choreographer;

/* JADX INFO: loaded from: classes.dex */
public abstract class g {
    public static void a(final Runnable runnable) {
        final int i9 = 1;
        Choreographer.getInstance().postFrameCallback(new Choreographer.FrameCallback() { // from class: q1.d0
            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long j5) {
                int i10 = i9;
                Runnable runnable2 = runnable;
                switch (i10) {
                    case 0:
                        runnable2.run();
                        break;
                    default:
                        runnable2.run();
                        break;
                }
            }
        });
    }
}
