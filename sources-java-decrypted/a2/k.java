package a2;

import b2.o;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class k extends e implements j {

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public e[] f251p0 = new e[4];

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public int f252q0 = 0;

    public final void N(int i9, o oVar, ArrayList arrayList) {
        for (int i10 = 0; i10 < this.f252q0; i10++) {
            e eVar = this.f251p0[i10];
            ArrayList arrayList2 = oVar.f2295a;
            if (!arrayList2.contains(eVar)) {
                arrayList2.add(eVar);
            }
        }
        for (int i11 = 0; i11 < this.f252q0; i11++) {
            a6.b.p(this.f251p0[i11], i9, arrayList, oVar);
        }
    }

    public void a() {
    }
}
