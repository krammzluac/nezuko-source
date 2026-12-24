package s7;

import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes.dex */
public final class e extends f {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f8608s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final Object f8609t;

    public e(int i9, Object obj) {
        this.f8608s = i9;
        this.f8609t = obj;
    }

    @Override // s7.f
    public final void a(Throwable th) {
        int i9 = this.f8608s;
        Object obj = this.f8609t;
        switch (i9) {
            case 0:
                if (th != null) {
                    ((Future) obj).cancel(false);
                }
                break;
            case 1:
                ((i0) obj).a();
                break;
            default:
                ((i7.c) obj).invoke(th);
                break;
        }
    }

    @Override // i7.c
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        y6.l lVar = y6.l.f10897a;
        switch (this.f8608s) {
            case 0:
                a((Throwable) obj);
                break;
            case 1:
                a((Throwable) obj);
                break;
            default:
                a((Throwable) obj);
                break;
        }
        return lVar;
    }

    public final String toString() {
        int i9 = this.f8608s;
        Object obj = this.f8609t;
        switch (i9) {
            case 0:
                return "CancelFutureOnCancel[" + ((Future) obj) + ']';
            case 1:
                return "DisposeOnCancel[" + ((i0) obj) + ']';
            default:
                return "InvokeOnCancel[" + ((i7.c) obj).getClass().getSimpleName() + '@' + z.B(this) + ']';
        }
    }
}
