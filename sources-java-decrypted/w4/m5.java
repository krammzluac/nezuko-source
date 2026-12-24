package w4;

import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;

/* JADX INFO: loaded from: classes.dex */
public final class m5 extends FutureTask implements Comparable {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final long f10004s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final boolean f10005t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final String f10006u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ j5 f10007v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m5(j5 j5Var, Runnable runnable, boolean z, String str) {
        super(runnable, null);
        this.f10007v = j5Var;
        long andIncrement = j5.f9915k.getAndIncrement();
        this.f10004s = andIncrement;
        this.f10006u = str;
        this.f10005t = z;
        if (andIncrement == Long.MAX_VALUE) {
            j5Var.e().f10082f.d("Tasks index overflow");
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        m5 m5Var = (m5) obj;
        boolean z = m5Var.f10005t;
        boolean z8 = this.f10005t;
        if (z8 != z) {
            return z8 ? -1 : 1;
        }
        long j5 = this.f10004s;
        long j9 = m5Var.f10004s;
        if (j5 < j9) {
            return -1;
        }
        if (j5 > j9) {
            return 1;
        }
        this.f10007v.e().f10083g.c(Long.valueOf(j5), "Two tasks share the same index. index");
        return 0;
    }

    @Override // java.util.concurrent.FutureTask
    public final void setException(Throwable th) {
        p4 p4VarE = this.f10007v.e();
        p4VarE.f10082f.c(th, this.f10006u);
        super.setException(th);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m5(j5 j5Var, Callable callable, boolean z) {
        super(callable);
        this.f10007v = j5Var;
        long andIncrement = j5.f9915k.getAndIncrement();
        this.f10004s = andIncrement;
        this.f10006u = "Task exception on worker thread";
        this.f10005t = z;
        if (andIncrement == Long.MAX_VALUE) {
            j5Var.e().f10082f.d("Tasks index overflow");
        }
    }
}
