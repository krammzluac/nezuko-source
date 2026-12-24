package u;

import android.view.ViewGroup;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.platform.h3;
import androidx.compose.ui.platform.o0;
import c0.t1;
import g1.s1;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class p extends j7.i implements i7.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f8913s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ Object f8914t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ int f8915u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ Object f8916v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p(int i9, int i10, Object obj, Object obj2) {
        super(2);
        this.f8913s = i10;
        this.f8914t = obj;
        this.f8916v = obj2;
        this.f8915u = i9;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00d7  */
    @Override // i7.e
    public final Object invoke(Object obj, Object obj2) {
        int i9;
        boolean z;
        switch (this.f8913s) {
            case 0:
                invoke((c0.m) obj, ((Number) obj2).intValue());
                return y6.l.f10897a;
            case 1:
                e1.p pVar = (e1.p) obj;
                long j5 = ((w1.a) obj2).f9599a;
                v4.d.m(pVar, "$this$SubcomposeLayout");
                s sVar = new s(pVar, j5);
                y6.l lVar = y6.l.f10897a;
                j0.b bVarD = q4.a.D(new p(this.f8915u, 0, (i7.f) this.f8914t, sVar), true, -1945019079);
                e1.s sVar2 = pVar.f4135v;
                sVar2.getClass();
                sVar2.b();
                int i10 = sVar2.f4146a.Q.f4564b;
                if (i10 != 1 && i10 != 3) {
                    throw new IllegalStateException("subcompose can only be used inside the measure or layout blocks".toString());
                }
                LinkedHashMap linkedHashMap = sVar2.f4151f;
                Object obj3 = linkedHashMap.get(lVar);
                if (obj3 == null) {
                    obj3 = (g1.i0) sVar2.f4153h.remove(lVar);
                    if (obj3 != null) {
                        int i11 = sVar2.f4156k;
                        if (i11 <= 0) {
                            throw new IllegalStateException("Check failed.".toString());
                        }
                        sVar2.f4156k = i11 - 1;
                    } else {
                        if (sVar2.f4155j == 0) {
                            obj3 = null;
                        } else {
                            int size = sVar2.f4146a.j().size() - sVar2.f4156k;
                            int i12 = size - sVar2.f4155j;
                            int i13 = size - 1;
                            int i14 = i13;
                            while (true) {
                                if (i14 >= i12) {
                                    Object obj4 = sVar2.f4150e.get((g1.i0) sVar2.f4146a.j().get(i14));
                                    v4.d.j(obj4);
                                    if (v4.d.c(((e1.o) obj4).f4125a, lVar)) {
                                        i9 = i14;
                                    } else {
                                        i14--;
                                    }
                                } else {
                                    i9 = -1;
                                }
                            }
                            if (i9 == -1) {
                                while (i13 >= i12) {
                                    Object obj5 = sVar2.f4150e.get((g1.i0) sVar2.f4146a.j().get(i13));
                                    v4.d.j(obj5);
                                    sVar2.f4148c.getClass();
                                    i13--;
                                }
                                i14 = i13;
                            }
                            if (i9 == -1) {
                                obj3 = null;
                            } else {
                                if (i14 != i12) {
                                    g1.i0 i0Var = sVar2.f4146a;
                                    i0Var.B = true;
                                    i0Var.y(i14, i12, 1);
                                    i0Var.B = false;
                                }
                                sVar2.f4155j--;
                                obj3 = (g1.i0) sVar2.f4146a.j().get(i12);
                                Object obj6 = sVar2.f4150e.get(obj3);
                                v4.d.j(obj6);
                                e1.o oVar = (e1.o) obj6;
                                oVar.f4129e.a(Boolean.TRUE);
                                oVar.f4128d = true;
                                synchronized (l0.o.f6211b) {
                                    Set set = ((l0.b) l0.o.f6217h.get()).f6157g;
                                    z = set != null && (set.isEmpty() ^ true);
                                }
                                if (z) {
                                    l0.o.a();
                                }
                            }
                        }
                        if (obj3 == null) {
                            int i15 = sVar2.f4149d;
                            g1.i0 i0Var2 = new g1.i0(true, 2);
                            g1.i0 i0Var3 = sVar2.f4146a;
                            i0Var3.B = true;
                            i0Var3.o(i15, i0Var2);
                            i0Var3.B = false;
                            obj3 = i0Var2;
                        }
                    }
                    linkedHashMap.put(lVar, obj3);
                }
                g1.i0 i0Var4 = (g1.i0) obj3;
                int iIndexOf = sVar2.f4146a.j().indexOf(i0Var4);
                int i16 = sVar2.f4149d;
                if (iIndexOf < i16) {
                    throw new IllegalArgumentException(("Key \"" + lVar + "\" was already used. If you are using LazyColumn/Row please make sure you provide a unique key for each item.").toString());
                }
                if (i16 != iIndexOf) {
                    g1.i0 i0Var5 = sVar2.f4146a;
                    i0Var5.B = true;
                    i0Var5.y(iIndexOf, i16, 1);
                    i0Var5.B = false;
                }
                sVar2.f4149d++;
                LinkedHashMap linkedHashMap2 = sVar2.f4150e;
                Object oVar2 = linkedHashMap2.get(i0Var4);
                if (oVar2 == null) {
                    oVar2 = new e1.o(e1.h.f4102a);
                    linkedHashMap2.put(i0Var4, oVar2);
                }
                e1.o oVar3 = (e1.o) oVar2;
                c0.f0 f0Var = oVar3.f4127c;
                boolean zK = f0Var != null ? f0Var.k() : true;
                if (oVar3.f4126b != bVarD || zK || oVar3.f4128d) {
                    oVar3.f4126b = bVarD;
                    l0.i iVarG = l0.o.g((l0.i) l0.o.f6210a.s(), null, false);
                    try {
                        l0.i iVarI = iVarG.i();
                        try {
                            g1.i0 i0Var6 = sVar2.f4146a;
                            i0Var6.B = true;
                            i7.e eVar = oVar3.f4126b;
                            c0.f0 j0Var = oVar3.f4127c;
                            c0.g0 g0Var = sVar2.f4147b;
                            if (g0Var == null) {
                                throw new IllegalStateException("parent composition reference not set".toString());
                            }
                            j0.b bVarD2 = q4.a.D(new s.c0(oVar3, 6, eVar), true, -34810602);
                            if (j0Var == null || j0Var.g()) {
                                ViewGroup.LayoutParams layoutParams = h3.f1017a;
                                s1 s1Var = new s1((Object) i0Var4);
                                Object obj7 = c0.k0.f2528a;
                                j0Var = new c0.j0(g0Var, s1Var);
                            }
                            j0Var.e(bVarD2);
                            oVar3.f4127c = j0Var;
                            i0Var6.B = false;
                            l0.i.o(iVarI);
                            iVarG.c();
                            oVar3.f4128d = false;
                        } catch (Throwable th) {
                            l0.i.o(iVarI);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        iVarG.c();
                        throw th2;
                    }
                }
                return ((e1.v) this.f8916v).a(pVar, i0Var4.h(), j5);
            case 2:
                invoke((c0.m) obj, ((Number) obj2).intValue());
                return y6.l.f10897a;
            case 3:
                invoke((c0.m) obj, ((Number) obj2).intValue());
                return y6.l.f10897a;
            case 4:
                invoke((c0.m) obj, ((Number) obj2).intValue());
                return y6.l.f10897a;
            case 5:
                invoke((c0.m) obj, ((Number) obj2).intValue());
                return y6.l.f10897a;
            default:
                invoke((c0.m) obj, ((Number) obj2).intValue());
                return y6.l.f10897a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(e1.v vVar, i7.f fVar, int i9) {
        super(2);
        this.f8913s = 1;
        this.f8916v = vVar;
        this.f8914t = fVar;
        this.f8915u = i9;
    }

    public final void invoke(c0.m mVar, int i9) {
        int i10 = this.f8913s;
        int i11 = this.f8915u;
        Object obj = this.f8916v;
        Object obj2 = this.f8914t;
        switch (i10) {
            case 0:
                if ((i9 & 11) == 2) {
                    c0.d0 d0Var = (c0.d0) mVar;
                    if (d0Var.x()) {
                        d0Var.P();
                    }
                }
                ((i7.f) obj2).invoke((s) obj, mVar, Integer.valueOf((i11 >> 6) & 112));
                break;
            case 1:
            default:
                o0.a((AndroidComposeView) obj2, (i7.e) obj, mVar, c0.e0.H(i11 | 1));
                break;
            case 2:
                if ((i9 & 11) == 2) {
                    c0.d0 d0Var2 = (c0.d0) mVar;
                    if (d0Var2.x()) {
                        d0Var2.P();
                    }
                }
                androidx.compose.material3.c0.a(((androidx.compose.material3.d0) obj2).f767j, (i7.e) obj, mVar, (i11 >> 6) & 112);
                break;
            case 3:
                androidx.compose.material3.c0.a((k1.z) obj2, (i7.e) obj, mVar, c0.e0.H(i11 | 1));
                break;
            case 4:
                t1[] t1VarArr = (t1[]) obj2;
                c0.e0.a((t1[]) Arrays.copyOf(t1VarArr, t1VarArr.length), (i7.e) obj, mVar, c0.e0.H(i11 | 1));
                break;
            case 5:
                v4.d.m(mVar, "nc");
                ((j0.b) obj2).a(obj, mVar, i11 | 1);
                break;
        }
    }
}
