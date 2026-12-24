package androidx.compose.ui.platform;

import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.Random;

/* JADX INFO: loaded from: classes.dex */
public final class q0 extends ThreadLocal {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1064a;

    public /* synthetic */ q0(int i9) {
        this.f1064a = i9;
    }

    @Override // java.lang.ThreadLocal
    public final Object initialValue() {
        switch (this.f1064a) {
            case 0:
                Choreographer choreographer = Choreographer.getInstance();
                v4.d.l(choreographer, "getInstance()");
                Looper looperMyLooper = Looper.myLooper();
                if (looperMyLooper == null) {
                    throw new IllegalStateException("no Looper on this thread".toString());
                }
                Handler handlerK = a6.b.k(looperMyLooper);
                v4.d.l(handlerK, "createAsync(\n           …d\")\n                    )");
                s0 s0Var = new s0(choreographer, handlerK);
                return s0Var.H(s0Var.D);
            case 1:
                return 0L;
            case 2:
                return new Random();
            default:
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss 'GMT'", Locale.US);
                simpleDateFormat.setLenient(false);
                simpleDateFormat.setTimeZone(b8.c.f2350e);
                return simpleDateFormat;
        }
    }
}
