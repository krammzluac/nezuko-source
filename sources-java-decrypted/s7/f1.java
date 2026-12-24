package s7;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public final class f1 extends x7.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final x7.l f8615b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public x7.l f8616c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g1 f8617d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f8618e;

    public f1(x7.l lVar, g1 g1Var, Object obj) {
        this.f8617d = g1Var;
        this.f8618e = obj;
        this.f8615b = lVar;
    }

    @Override // x7.b
    public final void b(Object obj, Object obj2) {
        x7.l lVar = (x7.l) obj;
        boolean z = obj2 == null;
        x7.l lVar2 = this.f8615b;
        x7.l lVar3 = z ? lVar2 : this.f8616c;
        if (lVar3 != null) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = x7.l.f10661s;
            while (!atomicReferenceFieldUpdater.compareAndSet(lVar, this, lVar3)) {
                if (atomicReferenceFieldUpdater.get(lVar) != this) {
                    return;
                }
            }
            if (z) {
                x7.l lVar4 = this.f8616c;
                v4.d.j(lVar4);
                lVar2.f(lVar4);
            }
        }
    }

    @Override // x7.b
    public final androidx.emoji2.text.r c(Object obj) {
        if (this.f8617d.M() == this.f8618e) {
            return null;
        }
        return x7.a.f10638e;
    }
}
