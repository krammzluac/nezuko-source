package m3;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import k3.w;

/* JADX INFO: loaded from: classes.dex */
public final class b extends w implements k3.e {
    public String C;

    @Override // k3.w
    public final boolean equals(Object obj) {
        return obj != null && (obj instanceof b) && super.equals(obj) && v4.d.c(this.C, ((b) obj).C);
    }

    @Override // k3.w
    public final void h(Context context, AttributeSet attributeSet) {
        v4.d.m(context, "context");
        super.h(context, attributeSet);
        TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attributeSet, f.f6378a);
        v4.d.l(typedArrayObtainAttributes, "context.resources.obtain…ntNavigator\n            )");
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
}
