package h4;

import android.util.Log;
import com.nezukosamp.launcher.UpdateService;
import j7.r;
import java.util.Map;
import q0.d;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Runnable {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f4818s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ b f4819t;

    public /* synthetic */ a(b bVar, int i9) {
        this.f4818s = i9;
        this.f4819t = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i9 = this.f4818s;
        b bVar = this.f4819t;
        switch (i9) {
            case 0:
                d dVar = bVar.f4830k;
                if (dVar != null) {
                    Log.d(r6."UpdateService", r6."onDownloadComplete");
                    ((UpdateService) dVar.f7343w).f3555x = false;
                    ((r) dVar.f7339s).f5714s += ((x6.a) dVar.f7340t).f10600c;
                }
                bVar.f4829j = null;
                bVar.f4830k = null;
                ((Map) g4.b.t().f4640t).remove(Integer.valueOf(bVar.f4831l));
                break;
            case 1:
                bVar.getClass();
                break;
            default:
                bVar.getClass();
                break;
        }
    }
}
