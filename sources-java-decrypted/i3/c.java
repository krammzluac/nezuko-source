package i3;

import androidx.lifecycle.v;
import androidx.lifecycle.y0;

/* JADX INFO: loaded from: classes.dex */
public final class c extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v f5227a;

    public c(v vVar, y0 y0Var) {
        this.f5227a = vVar;
    }

    public final String toString() {
        String hexString;
        int iLastIndexOf;
        StringBuilder sb = new StringBuilder(128);
        sb.append("LoaderManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        v vVar = this.f5227a;
        if (vVar == null) {
            hexString = "null";
        } else {
            String simpleName = vVar.getClass().getSimpleName();
            if (simpleName.length() <= 0 && (iLastIndexOf = (simpleName = vVar.getClass().getName()).lastIndexOf(46)) > 0) {
                simpleName = simpleName.substring(iLastIndexOf + 1);
            }
            sb.append(simpleName);
            sb.append('{');
            hexString = Integer.toHexString(System.identityHashCode(vVar));
        }
        sb.append(hexString);
        sb.append("}}");
        return sb.toString();
    }
}
