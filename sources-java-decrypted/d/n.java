package d;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class n implements t3.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3731a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f3732b;

    public /* synthetic */ n(int i9, Object obj) {
        this.f3731a = i9;
        this.f3732b = obj;
    }

    @Override // t3.b
    public final Bundle a() {
        int i9 = this.f3731a;
        Object obj = this.f3732b;
        switch (i9) {
            case 0:
                Bundle bundle = new Bundle();
                ((p) obj).getDelegate().getClass();
                return bundle;
            case 1:
                Map mapB = ((k0.d) obj).b();
                Bundle bundle2 = new Bundle();
                for (Map.Entry entry : mapB.entrySet()) {
                    String str = (String) entry.getKey();
                    List list = (List) entry.getValue();
                    bundle2.putParcelableArrayList(str, list instanceof ArrayList ? (ArrayList) list : new ArrayList<>(list));
                }
                return bundle2;
            default:
                Bundle bundle3 = new Bundle();
                bundle3.putStringArrayList("classes_to_restore", new ArrayList<>((Set) obj));
                return bundle3;
        }
    }

    public n(t3.c cVar) {
        this.f3731a = 2;
        v4.d.m(cVar, "registry");
        this.f3732b = new LinkedHashSet();
        cVar.c("androidx.savedstate.Restarter", this);
    }
}
