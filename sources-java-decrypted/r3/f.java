package r3;

import android.content.Context;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements Runnable {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f7963s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ Context f7964t;

    public /* synthetic */ f(Context context, int i9) {
        this.f7963s = i9;
        this.f7964t = context;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        int i9 = this.f7963s;
        Context context = this.f7964t;
        switch (i9) {
            case 0:
                new ThreadPoolExecutor(0, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue()).execute(new f(context, 1));
                break;
            default:
                e.p(context, new k.a(11), e.f7953a, false);
                break;
        }
    }
}
