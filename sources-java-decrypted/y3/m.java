package y3;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.a1;
import com.google.android.gms.internal.measurement.r4;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class m extends a1 {
    @Override // androidx.fragment.app.a1
    public final void a(View view, Object obj) {
        ((r) obj).b(view);
    }

    @Override // androidx.fragment.app.a1
    public final void b(Object obj, ArrayList arrayList) {
        r rVar = (r) obj;
        if (rVar == null) {
            return;
        }
        int i9 = 0;
        if (rVar instanceof w) {
            w wVar = (w) rVar;
            int size = wVar.P.size();
            while (i9 < size) {
                b((i9 < 0 || i9 >= wVar.P.size()) ? null : (r) wVar.P.get(i9), arrayList);
                i9++;
            }
            return;
        }
        if (a1.h(rVar.f10802w) && a1.h(null) && a1.h(null) && a1.h(rVar.f10803x)) {
            int size2 = arrayList.size();
            while (i9 < size2) {
                rVar.b((View) arrayList.get(i9));
                i9++;
            }
        }
    }

    @Override // androidx.fragment.app.a1
    public final void c(ViewGroup viewGroup, Object obj) {
        u.a(viewGroup, (r) obj);
    }

    @Override // androidx.fragment.app.a1
    public final boolean e(Object obj) {
        return obj instanceof r;
    }

    @Override // androidx.fragment.app.a1
    public final Object f(Object obj) {
        if (obj != null) {
            return ((r) obj).clone();
        }
        return null;
    }

    @Override // androidx.fragment.app.a1
    public final Object i(Object obj, Object obj2, Object obj3) {
        r rVar = (r) obj;
        r rVar2 = (r) obj2;
        r rVar3 = (r) obj3;
        if (rVar != null && rVar2 != null) {
            w wVar = new w();
            wVar.I(rVar);
            wVar.I(rVar2);
            wVar.Q = false;
            rVar = wVar;
        } else if (rVar == null) {
            rVar = rVar2 != null ? rVar2 : null;
        }
        if (rVar3 == null) {
            return rVar;
        }
        w wVar2 = new w();
        if (rVar != null) {
            wVar2.I(rVar);
        }
        wVar2.I(rVar3);
        return wVar2;
    }

    @Override // androidx.fragment.app.a1
    public final Object j(Object obj, Object obj2) {
        w wVar = new w();
        if (obj != null) {
            wVar.I((r) obj);
        }
        wVar.I((r) obj2);
        return wVar;
    }

    @Override // androidx.fragment.app.a1
    public final void k(Object obj, View view, ArrayList arrayList) {
        ((r) obj).a(new j(view, arrayList));
    }

    @Override // androidx.fragment.app.a1
    public final void l(Object obj, Object obj2, ArrayList arrayList, Object obj3, ArrayList arrayList2) {
        ((r) obj).a(new k(this, obj2, arrayList, obj3, arrayList2));
    }

    @Override // androidx.fragment.app.a1
    public final void m(View view, Object obj) {
        if (view != null) {
            a1.g(view, new Rect());
            ((r) obj).B(new i());
        }
    }

    @Override // androidx.fragment.app.a1
    public final void n(Object obj, Rect rect) {
        ((r) obj).B(new i());
    }

    @Override // androidx.fragment.app.a1
    public final void o(Object obj, n2.d dVar, o2.a aVar) {
        r rVar = (r) obj;
        dVar.a(new r4(this, rVar, 7));
        rVar.a(new l(aVar));
    }

    @Override // androidx.fragment.app.a1
    public final void p(Object obj, View view, ArrayList arrayList) {
        w wVar = (w) obj;
        ArrayList arrayList2 = wVar.f10803x;
        arrayList2.clear();
        int size = arrayList.size();
        for (int i9 = 0; i9 < size; i9++) {
            a1.d((View) arrayList.get(i9), arrayList2);
        }
        arrayList2.add(view);
        arrayList.add(view);
        b(wVar, arrayList);
    }

    @Override // androidx.fragment.app.a1
    public final void q(Object obj, ArrayList arrayList, ArrayList arrayList2) {
        w wVar = (w) obj;
        if (wVar != null) {
            ArrayList arrayList3 = wVar.f10803x;
            arrayList3.clear();
            arrayList3.addAll(arrayList2);
            s(wVar, arrayList, arrayList2);
        }
    }

    @Override // androidx.fragment.app.a1
    public final Object r(Object obj) {
        if (obj == null) {
            return null;
        }
        w wVar = new w();
        wVar.I((r) obj);
        return wVar;
    }

    public final void s(Object obj, ArrayList arrayList, ArrayList arrayList2) {
        r rVar = (r) obj;
        int i9 = 0;
        if (rVar instanceof w) {
            w wVar = (w) rVar;
            int size = wVar.P.size();
            while (i9 < size) {
                s((i9 < 0 || i9 >= wVar.P.size()) ? null : (r) wVar.P.get(i9), arrayList, arrayList2);
                i9++;
            }
            return;
        }
        if (a1.h(rVar.f10802w) && a1.h(null) && a1.h(null)) {
            ArrayList arrayList3 = rVar.f10803x;
            if (arrayList3.size() == arrayList.size() && arrayList3.containsAll(arrayList)) {
                int size2 = arrayList2 == null ? 0 : arrayList2.size();
                while (i9 < size2) {
                    rVar.b((View) arrayList2.get(i9));
                    i9++;
                }
                for (int size3 = arrayList.size() - 1; size3 >= 0; size3--) {
                    rVar.x((View) arrayList.get(size3));
                }
            }
        }
    }
}
