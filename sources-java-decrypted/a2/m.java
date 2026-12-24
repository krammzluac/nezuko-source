package a2;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class m extends e {

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public ArrayList f254p0;

    @Override // a2.e
    public void A() {
        this.f254p0.clear();
        super.A();
    }

    @Override // a2.e
    public final void D(h.h hVar) {
        super.D(hVar);
        int size = this.f254p0.size();
        for (int i9 = 0; i9 < size; i9++) {
            ((e) this.f254p0.get(i9)).D(hVar);
        }
    }

    public abstract void N();
}
