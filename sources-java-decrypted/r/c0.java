package r;

import android.view.KeyEvent;
import c0.s2;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class c0 extends j7.i implements i7.c {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f7515s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ Object f7516t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ Object f7517u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ i7.a f7518v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final /* synthetic */ boolean f7519w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ Object f7520x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final /* synthetic */ Object f7521y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(i1.c cVar, String str, boolean z, i7.a aVar) {
        super(1);
        this.f7515s = 1;
        this.f7516t = cVar;
        this.f7517u = str;
        this.f7518v = null;
        this.f7520x = null;
        this.f7519w = z;
        this.f7521y = aVar;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x008a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:20:0x008c  */
    @Override // i7.c
    public final Object invoke(Object obj) {
        int iF;
        boolean z;
        int iF2;
        int i9 = this.f7515s;
        i7.a aVar = this.f7518v;
        Object obj2 = this.f7516t;
        boolean z8 = this.f7519w;
        Object obj3 = this.f7517u;
        Object obj4 = this.f7520x;
        Object obj5 = this.f7521y;
        switch (i9) {
            case 1:
                i1.r rVar = (i1.r) obj;
                v4.d.m(rVar, "$this$semantics");
                i1.c cVar = (i1.c) obj2;
                if (cVar != null) {
                    i1.p.a(rVar, cVar.f5149a);
                }
                e0 e0Var = new e0((i7.a) obj5, 0);
                p7.e[] eVarArr = i1.p.f5220a;
                i1.f fVar = (i1.f) rVar;
                fVar.f(i1.e.f5154b, new i1.a((String) obj3, e0Var));
                if (aVar != null) {
                    fVar.f(i1.e.f5155c, new i1.a((String) obj4, new e0(aVar, 1)));
                }
                y6.l lVar = y6.l.f10897a;
                if (!z8) {
                    fVar.f(i1.n.f5203i, lVar);
                }
                return lVar;
            default:
                KeyEvent keyEvent = ((z0.b) obj).f10948a;
                v4.d.m(keyEvent, "keyEvent");
                if (z8) {
                    int i10 = k0.f7640b;
                    if (j7.h.o(keyEvent) == 2 && ((iF2 = (int) (q4.a.f(keyEvent.getKeyCode()) >> 32)) == 23 || iF2 == 66 || iF2 == 160)) {
                        Map map = (Map) obj3;
                        if (map.containsKey(new z0.a(q4.a.f(keyEvent.getKeyCode())))) {
                            z = false;
                        } else {
                            t.o oVar = new t.o(((r0.c) ((s2) obj2).getValue()).f7787a);
                            map.put(new z0.a(q4.a.f(keyEvent.getKeyCode())), oVar);
                            j7.v.o((s7.y) obj4, null, 0, new f0((t.m) obj5, oVar, null), 3);
                            z = true;
                        }
                    } else {
                        if (z8) {
                            int i11 = k0.f7640b;
                            if (j7.h.o(keyEvent) != 1 && ((iF = (int) (q4.a.f(keyEvent.getKeyCode()) >> 32)) == 23 || iF == 66 || iF == 160)) {
                                t.o oVar2 = (t.o) ((Map) obj3).remove(new z0.a(q4.a.f(keyEvent.getKeyCode())));
                                if (oVar2 != null) {
                                    j7.v.o((s7.y) obj4, null, 0, new g0((t.m) obj5, oVar2, null), 3);
                                }
                                aVar.invoke();
                                z = true;
                            }
                        }
                        z = false;
                    }
                } else {
                    if (z8) {
                        int i12 = k0.f7640b;
                        if (j7.h.o(keyEvent) != 1) {
                        }
                    }
                    z = false;
                }
                return Boolean.valueOf(z);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(boolean z, Map map, c0.j1 j1Var, s7.y yVar, i7.a aVar, t.m mVar) {
        super(1);
        this.f7515s = 2;
        this.f7519w = z;
        this.f7517u = map;
        this.f7516t = j1Var;
        this.f7520x = yVar;
        this.f7518v = aVar;
        this.f7521y = mVar;
    }
}
