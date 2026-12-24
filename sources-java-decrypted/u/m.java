package u;

import android.os.Trace;
import c0.a2;
import c0.b2;
import c0.n0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class m extends j7.i implements i7.c {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f8901s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ List f8902t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ Object f8903u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ Object f8904v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final /* synthetic */ Object f8905w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ Object f8906x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final /* synthetic */ Object f8907y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m(Object obj, List list, Object obj2, Object obj3, Object obj4, Object obj5, int i9) {
        super(1);
        this.f8901s = i9;
        this.f8903u = obj;
        this.f8902t = list;
        this.f8904v = obj2;
        this.f8905w = obj3;
        this.f8906x = obj4;
        this.f8907y = obj5;
    }

    /* JADX WARN: Code duplicated, block: B:183:0x013a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:186:0x0104 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:193:0x0169 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:0x0111 A[Catch: all -> 0x011d, Exception -> 0x011f, TRY_LEAVE, TryCatch #6 {Exception -> 0x011f, blocks: (B:66:0x0104, B:67:0x010b, B:69:0x0111), top: B:186:0x0104, outer: #3 }] */
    /* JADX WARN: Code duplicated, block: B:81:0x0133 A[Catch: all -> 0x00e8, TRY_LEAVE, TryCatch #3 {all -> 0x00e8, blocks: (B:28:0x0073, B:29:0x0075, B:36:0x0099, B:37:0x009a, B:38:0x00a4, B:40:0x00ae, B:43:0x00ba, B:54:0x00e4, B:63:0x00fd, B:75:0x0121, B:81:0x0133, B:93:0x0154, B:99:0x0166, B:100:0x0168, B:102:0x016c, B:103:0x016d, B:106:0x0178, B:107:0x0179, B:97:0x0162, B:98:0x0165, B:96:0x015e, B:79:0x012f, B:80:0x0132, B:78:0x012b, B:61:0x00f9, B:62:0x00fc, B:59:0x00f1, B:119:0x01a2, B:121:0x01a9, B:122:0x01ab, B:143:0x0206, B:148:0x020c, B:154:0x0227, B:151:0x0213, B:153:0x021e, B:159:0x0235, B:145:0x0208, B:146:0x0209, B:166:0x024b, B:167:0x024e, B:162:0x0243, B:168:0x024f, B:169:0x0250, B:46:0x00c5, B:48:0x00d2, B:58:0x00eb, B:84:0x013a, B:85:0x013e, B:87:0x0144, B:95:0x0158, B:66:0x0104, B:67:0x010b, B:69:0x0111, B:30:0x0076, B:32:0x0082, B:35:0x0094, B:108:0x017a, B:110:0x0181, B:112:0x0190, B:101:0x0169, B:161:0x023d, B:123:0x01ac, B:125:0x01b5, B:127:0x01c3, B:128:0x01cd, B:130:0x01d7, B:132:0x01e5, B:136:0x01f2, B:77:0x0125), top: B:182:0x0073, inners: #0, #1, #4, #5, #6, #7, #9, #10, #11, #12, #13 }] */
    /* JADX WARN: Code duplicated, block: B:87:0x0144 A[Catch: all -> 0x0150, Exception -> 0x0152, TRY_LEAVE, TryCatch #4 {Exception -> 0x0152, blocks: (B:84:0x013a, B:85:0x013e, B:87:0x0144), top: B:183:0x013a, outer: #3 }] */
    /* JADX WARN: Code duplicated, block: B:99:0x0166 A[Catch: all -> 0x00e8, TryCatch #3 {all -> 0x00e8, blocks: (B:28:0x0073, B:29:0x0075, B:36:0x0099, B:37:0x009a, B:38:0x00a4, B:40:0x00ae, B:43:0x00ba, B:54:0x00e4, B:63:0x00fd, B:75:0x0121, B:81:0x0133, B:93:0x0154, B:99:0x0166, B:100:0x0168, B:102:0x016c, B:103:0x016d, B:106:0x0178, B:107:0x0179, B:97:0x0162, B:98:0x0165, B:96:0x015e, B:79:0x012f, B:80:0x0132, B:78:0x012b, B:61:0x00f9, B:62:0x00fc, B:59:0x00f1, B:119:0x01a2, B:121:0x01a9, B:122:0x01ab, B:143:0x0206, B:148:0x020c, B:154:0x0227, B:151:0x0213, B:153:0x021e, B:159:0x0235, B:145:0x0208, B:146:0x0209, B:166:0x024b, B:167:0x024e, B:162:0x0243, B:168:0x024f, B:169:0x0250, B:46:0x00c5, B:48:0x00d2, B:58:0x00eb, B:84:0x013a, B:85:0x013e, B:87:0x0144, B:95:0x0158, B:66:0x0104, B:67:0x010b, B:69:0x0111, B:30:0x0076, B:32:0x0082, B:35:0x0094, B:108:0x017a, B:110:0x0181, B:112:0x0190, B:101:0x0169, B:161:0x023d, B:123:0x01ac, B:125:0x01b5, B:127:0x01c3, B:128:0x01cd, B:130:0x01d7, B:132:0x01e5, B:136:0x01f2, B:77:0x0125), top: B:182:0x0073, inners: #0, #1, #4, #5, #6, #7, #9, #10, #11, #12, #13 }] */
    @Override // i7.c
    public final Object invoke(Object obj) {
        d0.c cVar;
        d0.c cVar2;
        Iterator it;
        Iterator it2;
        boolean z;
        boolean z8 = false;
        switch (this.f8901s) {
            case 0:
                v4.d.m((e1.h0) obj, "$this$layout");
                e1.i0[] i0VarArr = (e1.i0[]) this.f8903u;
                e1.y yVar = (e1.y) this.f8904v;
                j7.q qVar = (j7.q) this.f8905w;
                j7.q qVar2 = (j7.q) this.f8906x;
                n0.d dVar = (n0.d) this.f8907y;
                int length = i0VarArr.length;
                int i9 = 0;
                int i10 = 0;
                while (i9 < length) {
                    e1.i0 i0Var = i0VarArr[i9];
                    int i11 = i10 + 1;
                    v4.d.k(i0Var, "null cannot be cast to non-null type androidx.compose.ui.layout.Placeable");
                    e1.u uVar = (e1.u) this.f8902t.get(i10);
                    w1.i layoutDirection = yVar.getLayoutDirection();
                    int i12 = qVar.f5713s;
                    int i13 = qVar2.f5713s;
                    n nVar = o.f8911a;
                    uVar.n();
                    e1.h0.b(i0Var, ((n0.g) dVar).a(q4.a.e(i0Var.f4108s, i0Var.f4109t), q4.a.e(i12, i13), layoutDirection), 0.0f);
                    i9++;
                    i10 = i11;
                }
                return y6.l.f10897a;
            default:
                long jLongValue = ((Number) obj).longValue();
                boolean z9 = true;
                if (((b2) this.f8903u).f2403a.d()) {
                    b2 b2Var = (b2) this.f8903u;
                    Trace.beginSection("Recomposer:animation");
                    try {
                        b2Var.f2403a.h(jLongValue);
                        synchronized (l0.o.f6211b) {
                            Set set = ((l0.b) l0.o.f6217h.get()).f6157g;
                            z = set != null && (set.isEmpty() ^ true);
                        }
                        if (z) {
                            l0.o.a();
                        }
                        Trace.endSection();
                    } catch (Throwable th) {
                        Trace.endSection();
                        throw th;
                    }
                }
                b2 b2Var2 = (b2) this.f8903u;
                List list = this.f8902t;
                List list2 = (List) this.f8904v;
                Set set2 = (Set) this.f8905w;
                List list3 = (List) this.f8906x;
                Set set3 = (Set) this.f8907y;
                Trace.beginSection("Recomposer:recompose");
                try {
                    synchronized (b2Var2.f2404b) {
                        try {
                            b2.r(b2Var2);
                            ArrayList arrayList = b2Var2.f2409g;
                            int size = arrayList.size();
                            for (int i14 = 0; i14 < size; i14++) {
                                list.add((n0) arrayList.get(i14));
                            }
                            b2Var2.f2409g.clear();
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    d0.c cVar3 = new d0.c();
                    d0.c cVar4 = new d0.c();
                    while (true) {
                        if ((list.isEmpty() ^ z9) || (list2.isEmpty() ^ z9)) {
                            try {
                                try {
                                    int size2 = list.size();
                                    for (int i15 = 0; i15 < size2; i15++) {
                                        n0 n0Var = (n0) list.get(i15);
                                        cVar4.add(n0Var);
                                        n0 n0VarQ = b2.q(b2Var2, n0Var, cVar3);
                                        if (n0VarQ != null) {
                                            list3.add(n0VarQ);
                                        }
                                    }
                                    list.clear();
                                    if (cVar3.f3795s > 0) {
                                        synchronized (b2Var2.f2404b) {
                                            ArrayList arrayList2 = b2Var2.f2407e;
                                            int size3 = arrayList2.size();
                                            int i16 = 0;
                                            while (i16 < size3) {
                                                n0 n0Var2 = (n0) arrayList2.get(i16);
                                                if (cVar4.contains(n0Var2)) {
                                                    cVar2 = cVar4;
                                                } else {
                                                    c0.j0 j0Var = (c0.j0) n0Var2;
                                                    j0Var.getClass();
                                                    Iterator it3 = cVar3.iterator();
                                                    while (true) {
                                                        o.m mVar = (o.m) it3;
                                                        if (mVar.hasNext()) {
                                                            Object next = mVar.next();
                                                            cVar2 = cVar4;
                                                            if (!j0Var.f2523y.c(next) && !j0Var.A.c(next)) {
                                                                cVar4 = cVar2;
                                                            }
                                                            list.add(n0Var2);
                                                        } else {
                                                            cVar2 = cVar4;
                                                        }
                                                    }
                                                }
                                                i16++;
                                                cVar4 = cVar2;
                                            }
                                            cVar = cVar4;
                                        }
                                    } else {
                                        cVar = cVar4;
                                    }
                                    if (list.isEmpty()) {
                                        while (true) {
                                            try {
                                                a2.f(list2, b2Var2);
                                                if (!list2.isEmpty()) {
                                                    z6.m.A0(b2Var2.y(list2, cVar3), set2);
                                                }
                                            } catch (Exception e9) {
                                                b2.A(b2Var2, e9, true, 2);
                                                a2.d(list, list2, list3, set2, set3);
                                            }
                                        }
                                    }
                                    cVar4 = cVar;
                                    z8 = false;
                                    z9 = true;
                                } catch (Exception e10) {
                                    b2.A(b2Var2, e10, true, 2);
                                    a2.d(list, list2, list3, set2, set3);
                                    list.clear();
                                }
                            } catch (Throwable th3) {
                                list.clear();
                                throw th3;
                            }
                        } else {
                            try {
                                if (list3.isEmpty() ^ z9) {
                                    try {
                                        z6.m.A0(list3, set3);
                                        int size4 = list3.size();
                                        for (int i17 = 0; i17 < size4; i17++) {
                                            ((c0.j0) ((n0) list3.get(i17))).f();
                                        }
                                        list3.clear();
                                        if (set2.isEmpty() ^ z9) {
                                            try {
                                                try {
                                                    z6.m.A0(set2, set3);
                                                    it = set2.iterator();
                                                    while (it.hasNext()) {
                                                        ((c0.j0) ((n0) it.next())).i();
                                                    }
                                                    set2.clear();
                                                    if (set3.isEmpty() ^ z9) {
                                                        try {
                                                            try {
                                                                it2 = set3.iterator();
                                                                while (it2.hasNext()) {
                                                                    ((c0.j0) ((n0) it2.next())).j();
                                                                }
                                                                set3.clear();
                                                                synchronized (b2Var2.f2404b) {
                                                                    b2Var2.v();
                                                                }
                                                                l0.o.i().l();
                                                            } catch (Exception e11) {
                                                                b2.A(b2Var2, e11, z8, 6);
                                                                a2.d(list, list2, list3, set2, set3);
                                                                set3.clear();
                                                            }
                                                        } catch (Throwable th4) {
                                                            set3.clear();
                                                            throw th4;
                                                        }
                                                    } else {
                                                        synchronized (b2Var2.f2404b) {
                                                            b2Var2.v();
                                                            l0.o.i().l();
                                                        }
                                                    }
                                                } catch (Exception e12) {
                                                    b2.A(b2Var2, e12, z8, 6);
                                                    a2.d(list, list2, list3, set2, set3);
                                                    set2.clear();
                                                }
                                            } catch (Throwable th5) {
                                                set2.clear();
                                                throw th5;
                                            }
                                        } else if (set3.isEmpty() ^ z9) {
                                            it2 = set3.iterator();
                                            while (it2.hasNext()) {
                                                ((c0.j0) ((n0) it2.next())).j();
                                            }
                                            set3.clear();
                                            synchronized (b2Var2.f2404b) {
                                                b2Var2.v();
                                                l0.o.i().l();
                                            }
                                        } else {
                                            synchronized (b2Var2.f2404b) {
                                                b2Var2.v();
                                                l0.o.i().l();
                                            }
                                        }
                                    } catch (Exception e13) {
                                        b2.A(b2Var2, e13, z8, 6);
                                        a2.d(list, list2, list3, set2, set3);
                                        list3.clear();
                                    }
                                } else if (set2.isEmpty() ^ z9) {
                                    z6.m.A0(set2, set3);
                                    it = set2.iterator();
                                    while (it.hasNext()) {
                                        ((c0.j0) ((n0) it.next())).i();
                                    }
                                    set2.clear();
                                    if (set3.isEmpty() ^ z9) {
                                        it2 = set3.iterator();
                                        while (it2.hasNext()) {
                                            ((c0.j0) ((n0) it2.next())).j();
                                        }
                                        set3.clear();
                                        synchronized (b2Var2.f2404b) {
                                            b2Var2.v();
                                            l0.o.i().l();
                                        }
                                    } else {
                                        synchronized (b2Var2.f2404b) {
                                            b2Var2.v();
                                            l0.o.i().l();
                                        }
                                    }
                                } else if (set3.isEmpty() ^ z9) {
                                    it2 = set3.iterator();
                                    while (it2.hasNext()) {
                                        ((c0.j0) ((n0) it2.next())).j();
                                    }
                                    set3.clear();
                                    synchronized (b2Var2.f2404b) {
                                        b2Var2.v();
                                        l0.o.i().l();
                                    }
                                } else {
                                    synchronized (b2Var2.f2404b) {
                                        b2Var2.v();
                                        l0.o.i().l();
                                    }
                                }
                            } catch (Throwable th6) {
                                list3.clear();
                                throw th6;
                            }
                        }
                        Trace.endSection();
                        return y6.l.f10897a;
                    }
                } catch (Throwable th7) {
                    Trace.endSection();
                    throw th7;
                }
        }
    }
}
