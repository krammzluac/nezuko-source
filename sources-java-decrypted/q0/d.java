package q0;

import android.graphics.Path;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.e1;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import s0.x;
import w0.s;
import w0.t;
import w0.u;

/* JADX INFO: loaded from: classes.dex */
public final class d implements n2.c {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Object f7339s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Object f7340t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Object f7341u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Object f7342v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Object f7343w;

    public d(int i9) {
        if (i9 != 3) {
            this.f7339s = new ArrayList();
            this.f7340t = new u();
            this.f7341u = new u();
            this.f7342v = new u();
            this.f7343w = new u();
        }
    }

    public final void a(Set set, Object obj) {
        if (set.contains(obj)) {
            return;
        }
        set.add(obj);
        if (((Set) this.f7342v).size() + ((Set) this.f7341u).size() + ((Set) this.f7340t).size() == 1) {
            ((i7.c) this.f7339s).invoke((i7.a) this.f7343w);
        }
    }

    public final void b(x xVar) {
        u uVar;
        float f9;
        v4.d.m(xVar, "target");
        s0.g gVar = (s0.g) xVar;
        gVar.c();
        u uVar2 = (u) this.f7340t;
        uVar2.f9571a = 0.0f;
        uVar2.f9572b = 0.0f;
        u uVar3 = (u) this.f7341u;
        uVar3.f9571a = 0.0f;
        uVar3.f9572b = 0.0f;
        u uVar4 = (u) this.f7342v;
        uVar4.f9571a = 0.0f;
        uVar4.f9572b = 0.0f;
        u uVar5 = (u) this.f7343w;
        uVar5.f9571a = 0.0f;
        uVar5.f9572b = 0.0f;
        List list = (List) this.f7339s;
        int size = list.size();
        t tVar = null;
        int i9 = 0;
        while (i9 < size) {
            t tVar2 = (t) list.get(i9);
            if (tVar == null) {
                tVar = tVar2;
            }
            boolean z = tVar2 instanceof w0.h;
            Path path = gVar.f8379a;
            if (z) {
                u uVar6 = (u) this.f7340t;
                u uVar7 = (u) this.f7342v;
                uVar6.f9571a = uVar7.f9571a;
                uVar6.f9572b = uVar7.f9572b;
                u uVar8 = (u) this.f7341u;
                uVar8.f9571a = uVar7.f9571a;
                uVar8.f9572b = uVar7.f9572b;
                path.close();
                u uVar9 = (u) this.f7340t;
                path.moveTo(uVar9.f9571a, uVar9.f9572b);
            } else if (tVar2 instanceof w0.l) {
                w0.l lVar = (w0.l) tVar2;
                u uVar10 = (u) this.f7340t;
                float f10 = lVar.f9540b;
                uVar10.f9571a = f10;
                float f11 = lVar.f9541c;
                uVar10.f9572b = f11;
                path.moveTo(f10, f11);
                u uVar11 = (u) this.f7342v;
                u uVar12 = (u) this.f7340t;
                uVar11.f9571a = uVar12.f9571a;
                uVar11.f9572b = uVar12.f9572b;
            } else if (tVar2 instanceof w0.p) {
                w0.p pVar = (w0.p) tVar2;
                float f12 = pVar.f9557b;
                float f13 = pVar.f9558c;
                path.rLineTo(f12, f13);
                u uVar13 = (u) this.f7340t;
                uVar13.f9571a += pVar.f9557b;
                uVar13.f9572b += f13;
            } else if (tVar2 instanceof w0.k) {
                w0.k kVar = (w0.k) tVar2;
                float f14 = kVar.f9537b;
                float f15 = kVar.f9538c;
                path.lineTo(f14, f15);
                u uVar14 = (u) this.f7340t;
                uVar14.f9571a = kVar.f9537b;
                uVar14.f9572b = f15;
            } else if (tVar2 instanceof w0.o) {
                w0.o oVar = (w0.o) tVar2;
                path.rLineTo(oVar.f9555b, 0.0f);
                ((u) this.f7340t).f9571a += oVar.f9555b;
            } else if (tVar2 instanceof w0.j) {
                w0.j jVar = (w0.j) tVar2;
                path.lineTo(jVar.f9535b, ((u) this.f7340t).f9572b);
                ((u) this.f7340t).f9571a = jVar.f9535b;
            } else if (tVar2 instanceof w0.r) {
                w0.r rVar = (w0.r) tVar2;
                path.rLineTo(0.0f, rVar.f9565b);
                ((u) this.f7340t).f9572b += rVar.f9565b;
            } else if (tVar2 instanceof s) {
                s sVar = (s) tVar2;
                path.lineTo(((u) this.f7340t).f9571a, sVar.f9567b);
                ((u) this.f7340t).f9572b = sVar.f9567b;
            } else if (tVar2 instanceof w0.n) {
                w0.n nVar = (w0.n) tVar2;
                gVar.f8379a.rCubicTo(nVar.f9548b, nVar.f9549c, nVar.f9550d, nVar.f9551e, nVar.f9552f, nVar.f9553g);
                u uVar15 = (u) this.f7341u;
                u uVar16 = (u) this.f7340t;
                uVar15.f9571a = uVar16.f9571a + nVar.f9550d;
                uVar15.f9572b = uVar16.f9572b + nVar.f9551e;
                uVar16.f9571a += nVar.f9552f;
                uVar16.f9572b += nVar.f9553g;
            } else if (tVar2 instanceof w0.i) {
                w0.i iVar = (w0.i) tVar2;
                gVar.f8379a.cubicTo(iVar.f9522b, iVar.f9523c, iVar.f9524d, iVar.f9525e, iVar.f9526f, iVar.f9527g);
                u uVar17 = (u) this.f7341u;
                uVar17.f9571a = iVar.f9524d;
                uVar17.f9572b = iVar.f9525e;
                u uVar18 = (u) this.f7340t;
                uVar18.f9571a = iVar.f9526f;
                uVar18.f9572b = iVar.f9527g;
            } else if (tVar2 instanceof w0.q) {
                w0.q qVar = (w0.q) tVar2;
                v4.d.j(tVar);
                if (tVar.f9569a) {
                    u uVar19 = (u) this.f7343w;
                    u uVar20 = (u) this.f7340t;
                    float f16 = uVar20.f9571a;
                    u uVar21 = (u) this.f7341u;
                    uVar19.f9571a = f16 - uVar21.f9571a;
                    uVar19.f9572b = uVar20.f9572b - uVar21.f9572b;
                } else {
                    u uVar22 = (u) this.f7343w;
                    uVar22.f9571a = 0.0f;
                    uVar22.f9572b = 0.0f;
                }
                u uVar23 = (u) this.f7343w;
                gVar.f8379a.rCubicTo(uVar23.f9571a, uVar23.f9572b, qVar.f9560b, qVar.f9561c, qVar.f9562d, qVar.f9563e);
                u uVar24 = (u) this.f7341u;
                u uVar25 = (u) this.f7340t;
                uVar24.f9571a = uVar25.f9571a + qVar.f9560b;
                uVar24.f9572b = uVar25.f9572b + qVar.f9561c;
                uVar25.f9571a += qVar.f9562d;
                uVar25.f9572b += qVar.f9563e;
            } else if (tVar2 instanceof w0.m) {
                w0.m mVar = (w0.m) tVar2;
                v4.d.j(tVar);
                if (tVar.f9569a) {
                    uVar = (u) this.f7343w;
                    float f17 = 2;
                    u uVar26 = (u) this.f7340t;
                    float f18 = uVar26.f9571a * f17;
                    u uVar27 = (u) this.f7341u;
                    uVar.f9571a = f18 - uVar27.f9571a;
                    f9 = (f17 * uVar26.f9572b) - uVar27.f9572b;
                } else {
                    uVar = (u) this.f7343w;
                    u uVar28 = (u) this.f7340t;
                    uVar.f9571a = uVar28.f9571a;
                    f9 = uVar28.f9572b;
                }
                uVar.f9572b = f9;
                u uVar29 = (u) this.f7343w;
                gVar.f8379a.cubicTo(uVar29.f9571a, uVar29.f9572b, mVar.f9543b, mVar.f9544c, mVar.f9545d, mVar.f9546e);
                u uVar30 = (u) this.f7341u;
                uVar30.f9571a = mVar.f9543b;
                uVar30.f9572b = mVar.f9544c;
                u uVar31 = (u) this.f7340t;
                uVar31.f9571a = mVar.f9545d;
                uVar31.f9572b = mVar.f9546e;
            }
            i9++;
            tVar = tVar2;
        }
    }

    @Override // n2.c
    public final void n() {
        ((View) this.f7339s).clearAnimation();
        ((ViewGroup) this.f7340t).endViewTransition((View) this.f7339s);
        ((androidx.fragment.app.g) this.f7341u).b();
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "Animation from operation " + ((e1) this.f7342v) + " has been cancelled.");
        }
    }

    public /* synthetic */ d(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        this.f7343w = obj;
        this.f7339s = obj2;
        this.f7340t = obj3;
        this.f7341u = obj4;
        this.f7342v = obj5;
    }
}
