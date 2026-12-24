package m3;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import k3.w;

/* JADX INFO: loaded from: classes.dex */
public final class d extends w {
    public String C;

    @Override // k3.w
    public final boolean equals(Object obj) {
        return obj != null && (obj instanceof d) && super.equals(obj) && v4.d.c(this.C, ((d) obj).C);
    }

    @Override // k3.w
    public final void h(Context context, AttributeSet attributeSet) {
        v4.d.m(context, "context");
        super.h(context, attributeSet);
        TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attributeSet, f.f6379b);
        v4.d.l(typedArrayObtainAttributes, "context.resources.obtain…leable.FragmentNavigator)");
        String string = typedArrayObtainAttributes.getString(0);
        if (string != null) {
            this.C = string;
        }
        typedArrayObtainAttributes.recycle();
    }

    @Override // k3.w
    public final int hashCode() {
        int iHashCode = super.hashCode() * 31;
        String str = this.C;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    @Override // k3.w
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(" class=");
        String str = this.C;
        if (str == null) {
            str = "null";
        }
        sb.append(str);
        String string = sb.toString();
        v4.d.l(string, "sb.toString()");
        return string;
    }
}
