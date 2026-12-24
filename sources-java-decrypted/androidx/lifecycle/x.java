package androidx.lifecycle;

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class x extends p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f1606a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public l.a f1607b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public o f1608c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final WeakReference f1609d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1610e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f1611f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f1612g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f1613h;

    public x(v vVar) {
        v4.d.m(vVar, "provider");
        new AtomicReference();
        this.f1606a = true;
        this.f1607b = new l.a();
        this.f1608c = o.f1574t;
        this.f1613h = new ArrayList();
        this.f1609d = new WeakReference(vVar);
    }

    @Override // androidx.lifecycle.p
    public final void a(u uVar) {
        t reflectiveGenericLifecycleObserver;
        v vVar;
        v4.d.m(uVar, "observer");
        d("addObserver");
        o oVar = this.f1608c;
        o oVar2 = o.f1573s;
        if (oVar != oVar2) {
            oVar2 = o.f1574t;
        }
        w wVar = new w();
        HashMap map = y.f1614a;
        boolean z = uVar instanceof t;
        boolean z8 = uVar instanceof f;
        if (z && z8) {
            reflectiveGenericLifecycleObserver = new DefaultLifecycleObserverAdapter((f) uVar, (t) uVar);
        } else if (z8) {
            reflectiveGenericLifecycleObserver = new DefaultLifecycleObserverAdapter((f) uVar, null);
        } else if (z) {
            reflectiveGenericLifecycleObserver = (t) uVar;
        } else {
            Class<?> cls = uVar.getClass();
            if (y.b(cls) == 2) {
                Object obj = y.f1615b.get(cls);
                v4.d.j(obj);
                List list = (List) obj;
                if (list.size() == 1) {
                    y.a((Constructor) list.get(0), uVar);
                    throw null;
                }
                int size = list.size();
                i[] iVarArr = new i[size];
                if (size > 0) {
                    y.a((Constructor) list.get(0), uVar);
                    throw null;
                }
                reflectiveGenericLifecycleObserver = new CompositeGeneratedAdaptersObserver(iVarArr);
            } else {
                reflectiveGenericLifecycleObserver = new ReflectiveGenericLifecycleObserver(uVar);
            }
        }
        wVar.f1605b = reflectiveGenericLifecycleObserver;
        wVar.f1604a = oVar2;
        if (((w) this.f1607b.f(uVar, wVar)) == null && (vVar = (v) this.f1609d.get()) != null) {
            boolean z9 = this.f1610e != 0 || this.f1611f;
            o oVarC = c(uVar);
            this.f1610e++;
            while (wVar.f1604a.compareTo(oVarC) < 0 && this.f1607b.f6130w.containsKey(uVar)) {
                this.f1613h.add(wVar.f1604a);
                l lVar = n.Companion;
                o oVar3 = wVar.f1604a;
                lVar.getClass();
                n nVarB = l.b(oVar3);
                if (nVarB == null) {
                    throw new IllegalStateException("no event up from " + wVar.f1604a);
                }
                wVar.a(vVar, nVarB);
                ArrayList arrayList = this.f1613h;
                arrayList.remove(arrayList.size() - 1);
                oVarC = c(uVar);
            }
            if (!z9) {
                h();
            }
            this.f1610e--;
        }
    }

    @Override // androidx.lifecycle.p
    public final void b(u uVar) {
        v4.d.m(uVar, "observer");
        d("removeObserver");
        this.f1607b.d(uVar);
    }

    public final o c(u uVar) {
        w wVar;
        HashMap map = this.f1607b.f6130w;
        l.c cVar = map.containsKey(uVar) ? ((l.c) map.get(uVar)).f6135v : null;
        o oVar = (cVar == null || (wVar = (w) cVar.f6133t) == null) ? null : wVar.f1604a;
        ArrayList arrayList = this.f1613h;
        o oVar2 = arrayList.isEmpty() ^ true ? (o) arrayList.get(arrayList.size() - 1) : null;
        o oVar3 = this.f1608c;
        v4.d.m(oVar3, "state1");
        if (oVar == null || oVar.compareTo(oVar3) >= 0) {
            oVar = oVar3;
        }
        return (oVar2 == null || oVar2.compareTo(oVar) >= 0) ? oVar : oVar2;
    }

    public final void d(String str) {
        if (this.f1606a) {
            k.b.b0().f5735f.getClass();
            if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
                throw new IllegalStateException(a2.a.o("Method ", str, " must be called on the main thread").toString());
            }
        }
    }

    public final void e(n nVar) {
        v4.d.m(nVar, "event");
        d("handleLifecycleEvent");
        f(nVar.a());
    }

    public final void f(o oVar) {
        o oVar2 = this.f1608c;
        if (oVar2 == oVar) {
            return;
        }
        o oVar3 = o.f1574t;
        o oVar4 = o.f1573s;
        if (oVar2 == oVar3 && oVar == oVar4) {
            throw new IllegalStateException(("no event down from " + this.f1608c + " in component " + this.f1609d.get()).toString());
        }
        this.f1608c = oVar;
        if (this.f1611f || this.f1610e != 0) {
            this.f1612g = true;
            return;
        }
        this.f1611f = true;
        h();
        this.f1611f = false;
        if (this.f1608c == oVar4) {
            this.f1607b = new l.a();
        }
    }

    public final void g(o oVar) {
        v4.d.m(oVar, "state");
        d("setCurrentState");
        f(oVar);
    }

    public final void h() {
        v vVar = (v) this.f1609d.get();
        if (vVar == null) {
            throw new IllegalStateException("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
        }
        while (true) {
            l.a aVar = this.f1607b;
            if (aVar.f6144v != 0) {
                l.c cVar = aVar.f6141s;
                v4.d.j(cVar);
                o oVar = ((w) cVar.f6133t).f1604a;
                l.c cVar2 = this.f1607b.f6142t;
                v4.d.j(cVar2);
                o oVar2 = ((w) cVar2.f6133t).f1604a;
                if (oVar == oVar2 && this.f1608c == oVar2) {
                    break;
                }
                this.f1612g = false;
                o oVar3 = this.f1608c;
                l.c cVar3 = this.f1607b.f6141s;
                v4.d.j(cVar3);
                if (oVar3.compareTo(((w) cVar3.f6133t).f1604a) < 0) {
                    l.a aVar2 = this.f1607b;
                    l.b bVar = new l.b(aVar2.f6142t, aVar2.f6141s, 1);
                    aVar2.f6143u.put(bVar, Boolean.FALSE);
                    while (bVar.hasNext() && !this.f1612g) {
                        Map.Entry entry = (Map.Entry) bVar.next();
                        v4.d.l(entry, "next()");
                        u uVar = (u) entry.getKey();
                        w wVar = (w) entry.getValue();
                        while (wVar.f1604a.compareTo(this.f1608c) > 0 && !this.f1612g && this.f1607b.f6130w.containsKey(uVar)) {
                            l lVar = n.Companion;
                            o oVar4 = wVar.f1604a;
                            lVar.getClass();
                            n nVarA = l.a(oVar4);
                            if (nVarA == null) {
                                throw new IllegalStateException("no event down from " + wVar.f1604a);
                            }
                            this.f1613h.add(nVarA.a());
                            wVar.a(vVar, nVarA);
                            ArrayList arrayList = this.f1613h;
                            arrayList.remove(arrayList.size() - 1);
                        }
                    }
                }
                l.c cVar4 = this.f1607b.f6142t;
                if (!this.f1612g && cVar4 != null && this.f1608c.compareTo(((w) cVar4.f6133t).f1604a) > 0) {
                    l.a aVar3 = this.f1607b;
                    aVar3.getClass();
                    l.d dVar = new l.d(aVar3);
                    aVar3.f6143u.put(dVar, Boolean.FALSE);
                    while (dVar.hasNext() && !this.f1612g) {
                        Map.Entry entry2 = (Map.Entry) dVar.next();
                        u uVar2 = (u) entry2.getKey();
                        w wVar2 = (w) entry2.getValue();
                        while (wVar2.f1604a.compareTo(this.f1608c) < 0 && !this.f1612g && this.f1607b.f6130w.containsKey(uVar2)) {
                            this.f1613h.add(wVar2.f1604a);
                            l lVar2 = n.Companion;
                            o oVar5 = wVar2.f1604a;
                            lVar2.getClass();
                            n nVarB = l.b(oVar5);
                            if (nVarB == null) {
                                throw new IllegalStateException("no event up from " + wVar2.f1604a);
                            }
                            wVar2.a(vVar, nVarB);
                            ArrayList arrayList2 = this.f1613h;
                            arrayList2.remove(arrayList2.size() - 1);
                        }
                    }
                }
            } else {
                break;
            }
        }
        this.f1612g = false;
    }
}
