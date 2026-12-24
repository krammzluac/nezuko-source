package f6;

import android.os.Build;
import android.os.StrictMode;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import java.util.Collections;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h implements k6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4379a;

    @Override // k6.a
    public final Object get() {
        switch (this.f4379a) {
            case 0:
                return Collections.emptySet();
            case 1:
                return null;
            case 2:
                p pVar = ExecutorsRegistrar.f3507a;
                StrictMode.ThreadPolicy.Builder builderDetectNetwork = new StrictMode.ThreadPolicy.Builder().detectNetwork();
                int i9 = Build.VERSION.SDK_INT;
                if (i9 >= 23) {
                    builderDetectNetwork.detectResourceMismatches();
                    if (i9 >= 26) {
                        builderDetectNetwork.detectUnbufferedIo();
                    }
                }
                return new g6.g(Executors.newFixedThreadPool(4, new g6.a("Firebase Background", 10, builderDetectNetwork.penaltyLog().build())), (ScheduledExecutorService) ExecutorsRegistrar.f3510d.get());
            case 3:
                p pVar2 = ExecutorsRegistrar.f3507a;
                return new g6.g(Executors.newFixedThreadPool(Math.max(2, Runtime.getRuntime().availableProcessors()), new g6.a("Firebase Lite", 0, new StrictMode.ThreadPolicy.Builder().detectAll().penaltyLog().build())), (ScheduledExecutorService) ExecutorsRegistrar.f3510d.get());
            case 4:
                p pVar3 = ExecutorsRegistrar.f3507a;
                return new g6.g(Executors.newCachedThreadPool(new g6.a("Firebase Blocking", 11, null)), (ScheduledExecutorService) ExecutorsRegistrar.f3510d.get());
            default:
                p pVar4 = ExecutorsRegistrar.f3507a;
                return Executors.newSingleThreadScheduledExecutor(new g6.a("Firebase Scheduler", 0, null));
        }
    }
}
