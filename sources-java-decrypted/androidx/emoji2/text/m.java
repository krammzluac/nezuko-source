package androidx.emoji2.text;

import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: loaded from: classes.dex */
public final class m extends a6.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a6.b f1241c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ThreadPoolExecutor f1242d;

    public m(a6.b bVar, ThreadPoolExecutor threadPoolExecutor) {
        this.f1241c = bVar;
        this.f1242d = threadPoolExecutor;
    }

    @Override // a6.b
    public final void B(Throwable th) {
        ThreadPoolExecutor threadPoolExecutor = this.f1242d;
        try {
            this.f1241c.B(th);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }

    @Override // a6.b
    public final void C(h.h hVar) {
        ThreadPoolExecutor threadPoolExecutor = this.f1242d;
        try {
            this.f1241c.C(hVar);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }
}
