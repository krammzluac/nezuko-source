package j6;

import android.content.Context;
import android.os.Build;
import j.j;
import java.util.Set;
import java.util.concurrent.Executor;
import x4.h;

/* JADX INFO: loaded from: classes.dex */
public final class c implements e, f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k6.a f5691a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f5692b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k6.a f5693c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Set f5694d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Executor f5695e;

    public c(Context context, String str, Set set, k6.a aVar, Executor executor) {
        this.f5691a = new a6.c(context, str);
        this.f5694d = set;
        this.f5695e = executor;
        this.f5693c = aVar;
        this.f5692b = context;
    }

    public final h a() {
        if (!(Build.VERSION.SDK_INT >= 24 ? n2.h.a(this.f5692b) : true)) {
            h hVar = new h();
            hVar.e("");
            return hVar;
        }
        b bVar = new b(this, 0);
        Executor executor = this.f5695e;
        if (executor == null) {
            throw new NullPointerException("Executor must not be null");
        }
        h hVar2 = new h();
        executor.execute(new j(hVar2, bVar, 26));
        return hVar2;
    }

    public final void b() {
        if (this.f5694d.size() <= 0) {
            new h().e(null);
            return;
        }
        int i9 = 1;
        if (!(Build.VERSION.SDK_INT >= 24 ? n2.h.a(this.f5692b) : true)) {
            new h().e(null);
            return;
        }
        b bVar = new b(this, i9);
        Executor executor = this.f5695e;
        if (executor == null) {
            throw new NullPointerException("Executor must not be null");
        }
        executor.execute(new j(new h(), bVar, 26));
    }
}
