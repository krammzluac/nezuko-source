package y3;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class y {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final View f10815b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f10814a = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f10816c = new ArrayList();

    public y(View view) {
        this.f10815b = view;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        return this.f10815b == yVar.f10815b && this.f10814a.equals(yVar.f10814a);
    }

    public final int hashCode() {
        return this.f10814a.hashCode() + (this.f10815b.hashCode() * 31);
    }

    public final String toString() {
        String strN = a2.a.n(("TransitionValues@" + Integer.toHexString(hashCode()) + ":\n") + "    view = " + this.f10815b + "\n", "    values:");
        HashMap map = this.f10814a;
        for (String str : map.keySet()) {
            strN = strN + "    " + str + ": " + map.get(str) + "\n";
        }
        return strN;
    }
}
