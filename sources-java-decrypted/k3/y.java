package k3;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class y extends w implements Iterable, k7.a {
    public static final /* synthetic */ int G = 0;
    public final o.l C;
    public int D;
    public String E;
    public String F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(n0 n0Var) {
        super(n0Var);
        v4.d.m(n0Var, "navGraphNavigator");
        this.C = new o.l();
    }

    @Override // k3.w
    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof y)) {
            return false;
        }
        o.l lVar = this.C;
        q7.g gVarX = q7.j.x(s7.z.N(lVar));
        ArrayList arrayList = new ArrayList();
        Iterator it = gVarX.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        y yVar = (y) obj;
        o.l lVar2 = yVar.C;
        o.m mVarN = s7.z.N(lVar2);
        while (mVarN.hasNext()) {
            arrayList.remove((w) mVarN.next());
        }
        return super.equals(obj) && lVar.h() == lVar2.h() && this.D == yVar.D && arrayList.isEmpty();
    }

    @Override // k3.w
    public final v g(d.e eVar) {
        v vVarG = super.g(eVar);
        ArrayList arrayList = new ArrayList();
        x xVar = new x(this);
        while (xVar.hasNext()) {
            v vVarG2 = ((w) xVar.next()).g(eVar);
            if (vVarG2 != null) {
                arrayList.add(vVarG2);
            }
        }
        return (v) z6.o.L0(z6.k.I(new v[]{vVarG, (v) z6.o.L0(arrayList)}));
    }

    @Override // k3.w
    public final void h(Context context, AttributeSet attributeSet) {
        String strValueOf;
        v4.d.m(context, "context");
        super.h(context, attributeSet);
        TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attributeSet, l3.a.f6333d);
        v4.d.l(typedArrayObtainAttributes, "context.resources.obtain…vGraphNavigator\n        )");
        int resourceId = typedArrayObtainAttributes.getResourceId(0, 0);
        if (resourceId == this.z) {
            throw new IllegalArgumentException(("Start destination " + resourceId + " cannot use the same id as the graph " + this).toString());
        }
        if (this.F != null) {
            this.D = 0;
            this.F = null;
        }
        this.D = resourceId;
        this.E = null;
        if (resourceId <= 16777215) {
            strValueOf = String.valueOf(resourceId);
        } else {
            try {
                strValueOf = context.getResources().getResourceName(resourceId);
            } catch (Resources.NotFoundException unused) {
                strValueOf = String.valueOf(resourceId);
            }
            v4.d.l(strValueOf, "try {\n                co….toString()\n            }");
        }
        this.E = strValueOf;
        typedArrayObtainAttributes.recycle();
    }

    @Override // k3.w
    public final int hashCode() {
        int iF = this.D;
        o.l lVar = this.C;
        int iH = lVar.h();
        for (int i9 = 0; i9 < iH; i9++) {
            iF = (((iF * 31) + lVar.f(i9)) * 31) + ((w) lVar.i(i9)).hashCode();
        }
        return iF;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new x(this);
    }

    public final void n(w wVar) {
        v4.d.m(wVar, "node");
        int i9 = wVar.z;
        String str = wVar.A;
        if (i9 == 0 && str == null) {
            throw new IllegalArgumentException("Destinations must have an id or route. Call setId(), setRoute(), or include an android:id or app:route in your navigation XML.".toString());
        }
        String str2 = this.A;
        if (str2 != null && !(!v4.d.c(str, str2))) {
            throw new IllegalArgumentException(("Destination " + wVar + " cannot have the same route as graph " + this).toString());
        }
        if (i9 == this.z) {
            throw new IllegalArgumentException(("Destination " + wVar + " cannot have the same id as graph " + this).toString());
        }
        o.l lVar = this.C;
        w wVar2 = (w) lVar.e(i9, null);
        if (wVar2 == wVar) {
            return;
        }
        if (wVar.f6062t != null) {
            throw new IllegalStateException("Destination already has a parent set. Call NavGraph.remove() to remove the previous parent.".toString());
        }
        if (wVar2 != null) {
            wVar2.f6062t = null;
        }
        wVar.f6062t = this;
        lVar.g(wVar.z, wVar);
    }

    public final w o(int i9, boolean z) {
        y yVar;
        w wVar = (w) this.C.e(i9, null);
        if (wVar != null) {
            return wVar;
        }
        if (!z || (yVar = this.f6062t) == null) {
            return null;
        }
        return yVar.o(i9, true);
    }

    public final w p(String str, boolean z) {
        y yVar;
        v4.d.m(str, "route");
        w wVar = (w) this.C.e("android-app://androidx.navigation/".concat(str).hashCode(), null);
        if (wVar != null) {
            return wVar;
        }
        if (!z || (yVar = this.f6062t) == null || r7.i.J0(str)) {
            return null;
        }
        return yVar.p(str, true);
    }

    @Override // k3.w
    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        String str2 = this.F;
        w wVarP = (str2 == null || r7.i.J0(str2)) ? null : p(str2, true);
        if (wVarP == null) {
            wVarP = o(this.D, true);
        }
        sb.append(" startDestination=");
        if (wVarP == null) {
            str = this.F;
            if (str == null && (str = this.E) == null) {
                str = "0x" + Integer.toHexString(this.D);
            }
        } else {
            sb.append("{");
            sb.append(wVarP.toString());
            str = "}";
        }
        sb.append(str);
        String string = sb.toString();
        v4.d.l(string, "sb.toString()");
        return string;
    }
}
