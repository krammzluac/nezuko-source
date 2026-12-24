package k3;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.TypedArray;
import android.net.Uri;
import android.util.AttributeSet;

/* JADX INFO: loaded from: classes.dex */
public final class a extends w {
    public Intent C;
    public String D;

    @Override // k3.w
    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof a) || !super.equals(obj)) {
            return false;
        }
        Intent intent = this.C;
        if (intent != null) {
            if (!intent.filterEquals(((a) obj).C)) {
                return false;
            }
        } else if (((a) obj).C != null) {
            return false;
        }
        return v4.d.c(this.D, ((a) obj).D);
    }

    @Override // k3.w
    public final void h(Context context, AttributeSet attributeSet) {
        v4.d.m(context, "context");
        super.h(context, attributeSet);
        TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attributeSet, q0.f6034a);
        v4.d.l(typedArrayObtainAttributes, "context.resources.obtain…tyNavigator\n            )");
        String string = typedArrayObtainAttributes.getString(4);
        if (string != null) {
            String packageName = context.getPackageName();
            v4.d.l(packageName, "context.packageName");
            string = r7.i.Q0(string, "${applicationId}", packageName);
        }
        if (this.C == null) {
            this.C = new Intent();
        }
        Intent intent = this.C;
        v4.d.j(intent);
        intent.setPackage(string);
        String string2 = typedArrayObtainAttributes.getString(0);
        if (string2 != null) {
            if (string2.charAt(0) == '.') {
                string2 = context.getPackageName() + string2;
            }
            ComponentName componentName = new ComponentName(context, string2);
            if (this.C == null) {
                this.C = new Intent();
            }
            Intent intent2 = this.C;
            v4.d.j(intent2);
            intent2.setComponent(componentName);
        }
        String string3 = typedArrayObtainAttributes.getString(1);
        if (this.C == null) {
            this.C = new Intent();
        }
        Intent intent3 = this.C;
        v4.d.j(intent3);
        intent3.setAction(string3);
        String string4 = typedArrayObtainAttributes.getString(2);
        if (string4 != null) {
            Uri uri = Uri.parse(string4);
            if (this.C == null) {
                this.C = new Intent();
            }
            Intent intent4 = this.C;
            v4.d.j(intent4);
            intent4.setData(uri);
        }
        this.D = typedArrayObtainAttributes.getString(3);
        typedArrayObtainAttributes.recycle();
    }

    @Override // k3.w
    public final int hashCode() {
        int iHashCode = super.hashCode() * 31;
        Intent intent = this.C;
        int iFilterHashCode = (iHashCode + (intent != null ? intent.filterHashCode() : 0)) * 31;
        String str = this.D;
        return iFilterHashCode + (str != null ? str.hashCode() : 0);
    }

    @Override // k3.w
    public final String toString() {
        Intent intent = this.C;
        ComponentName component = intent != null ? intent.getComponent() : null;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        if (component != null) {
            sb.append(" class=");
            sb.append(component.getClassName());
        } else {
            Intent intent2 = this.C;
            String action = intent2 != null ? intent2.getAction() : null;
            if (action != null) {
                sb.append(" action=");
                sb.append(action);
            }
        }
        String string = sb.toString();
        v4.d.l(string, "sb.toString()");
        return string;
    }
}
