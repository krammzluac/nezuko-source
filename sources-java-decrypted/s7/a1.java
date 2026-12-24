package s7;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public class a1 extends g1 {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final boolean f8599u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(x0 x0Var) {
        super(true);
        boolean z = true;
        P(x0Var);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = g1.f8621t;
        k kVar = (k) atomicReferenceFieldUpdater.get(this);
        l lVar = kVar instanceof l ? (l) kVar : null;
        if (lVar != null) {
            do {
                g1 g1VarK = lVar.k();
                if (!g1VarK.J()) {
                    k kVar2 = (k) atomicReferenceFieldUpdater.get(g1VarK);
                    lVar = kVar2 instanceof l ? (l) kVar2 : null;
                }
            } while (lVar != null);
            z = false;
        } else {
            z = false;
        }
        this.f8599u = z;
    }

    @Override // s7.g1
    public final boolean J() {
        return this.f8599u;
    }

    @Override // s7.g1
    public final boolean K() {
        return true;
    }
}
