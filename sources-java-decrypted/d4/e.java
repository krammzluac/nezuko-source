package d4;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
import w4.e6;

/* JADX INFO: loaded from: classes.dex */
public final class e implements Executor {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f3986s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final Object f3987t;

    public e() {
        this.f3986s = 0;
        this.f3987t = new Handler(Looper.getMainLooper());
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        int i9 = this.f3986s;
        Object obj = this.f3987t;
        switch (i9) {
            case 0:
                ((Handler) obj).post(runnable);
                break;
            case 1:
                ((Handler) obj).post(runnable);
                break;
            default:
                ((e6) obj).f().x(runnable);
                break;
        }
    }

    public e(e6 e6Var) {
        this.f3986s = 2;
        this.f3987t = e6Var;
    }
}
