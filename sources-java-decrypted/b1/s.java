package b1;

import androidx.compose.ui.platform.AndroidComposeView;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f2229a;

    public s(int i9) {
        if (i9 == 1) {
            this.f2229a = new HashMap();
        } else if (i9 != 2) {
            this.f2229a = new LinkedHashMap();
        } else {
            this.f2229a = new HashMap();
        }
    }

    public final d a(t tVar, y yVar) {
        boolean z;
        long j5;
        long j9;
        s sVar = this;
        y yVar2 = yVar;
        v4.d.m(yVar2, "positionCalculator");
        List list = tVar.f2230a;
        LinkedHashMap linkedHashMap = new LinkedHashMap(list.size());
        int size = list.size();
        int i9 = 0;
        while (i9 < size) {
            u uVar = (u) list.get(i9);
            r rVar = (r) sVar.f2229a.get(new p(uVar.f2232a));
            if (rVar == null) {
                j9 = uVar.f2233b;
                j5 = uVar.f2235d;
                z = false;
            } else {
                long jD = ((AndroidComposeView) yVar2).D(rVar.f2227b);
                long j10 = rVar.f2226a;
                z = rVar.f2228c;
                j5 = jD;
                j9 = j10;
            }
            long j11 = uVar.f2232a;
            int i10 = i9;
            List list2 = list;
            int i11 = size;
            linkedHashMap.put(new p(j11), new q(j11, uVar.f2233b, uVar.f2235d, uVar.f2236e, uVar.f2237f, j9, j5, z, uVar.f2238g, uVar.f2240i, uVar.f2241j));
            boolean z8 = uVar.f2236e;
            long j12 = uVar.f2232a;
            if (z8) {
                this.f2229a.put(new p(j12), new r(uVar.f2233b, uVar.f2234c, z8));
            } else {
                this.f2229a.remove(new p(j12));
            }
            i9 = i10 + 1;
            yVar2 = yVar;
            sVar = this;
            list = list2;
            size = i11;
        }
        return new d(linkedHashMap, tVar);
    }
}
