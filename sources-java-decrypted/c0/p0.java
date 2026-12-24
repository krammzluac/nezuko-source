package c0;

import android.view.Choreographer;
import java.util.Set;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class p0 extends j7.i implements i7.c {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f2579s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ Object f2580t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p0(int i9, Object obj) {
        super(1);
        this.f2579s = i9;
        this.f2580t = obj;
    }

    public final void a(Throwable th) {
        switch (this.f2579s) {
            case 0:
                r0.f2606t.removeFrameCallback((Choreographer.FrameCallback) this.f2580t);
                return;
            default:
                CancellationException cancellationException = new CancellationException("Recomposer effect job completed");
                cancellationException.initCause(th);
                b2 b2Var = (b2) this.f2580t;
                synchronized (b2Var.f2404b) {
                    try {
                        s7.x0 x0Var = b2Var.f2405c;
                        if (x0Var != null) {
                            b2Var.f2417o.k(v1.f2639t);
                            x0Var.a(cancellationException);
                            b2Var.f2415m = null;
                            ((s7.g1) x0Var).Q(false, true, new r.p(b2Var, 12, th));
                        } else {
                            b2Var.f2406d = cancellationException;
                            b2Var.f2417o.k(v1.f2638s);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return;
        }
    }

    @Override // i7.c
    public final Object invoke(Object obj) {
        y6.l lVar = y6.l.f10897a;
        Object obj2 = this.f2580t;
        int i9 = this.f2579s;
        switch (i9) {
            case 0:
                a((Throwable) obj);
                break;
            case 1:
                a((Throwable) obj);
                break;
            case 2:
                switch (i9) {
                    case 2:
                        v4.d.m(obj, "value");
                        ((j0) ((n0) obj2)).v(obj);
                        break;
                    default:
                        v4.d.m(obj, "it");
                        ((Set) obj2).add(obj);
                        break;
                }
                break;
            default:
                switch (i9) {
                    case 2:
                        v4.d.m(obj, "value");
                        ((j0) ((n0) obj2)).v(obj);
                        break;
                    default:
                        v4.d.m(obj, "it");
                        ((Set) obj2).add(obj);
                        break;
                }
                break;
        }
        return lVar;
    }
}
