package w4;

import android.text.TextUtils;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class h5 extends o.f {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ e5 f9866f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h5(e5 e5Var) {
        super(20);
        this.f9866f = e5Var;
    }

    @Override // o.f
    public final Object a(Object obj) throws Throwable {
        LinkedHashMap linkedHashMap;
        com.google.android.gms.internal.measurement.q2 q2Var;
        String str = (String) obj;
        q4.a.r(str);
        e5 e5Var = this.f9866f;
        e5Var.s();
        q4.a.r(str);
        boolean z = false;
        if (!TextUtils.isEmpty(str) && (q2Var = (com.google.android.gms.internal.measurement.q2) e5Var.f9787h.getOrDefault(str, null)) != null && q2Var.r() != 0) {
            z = true;
        }
        if (!z) {
            return null;
        }
        if (!e5Var.f9787h.containsKey(str) || e5Var.f9787h.getOrDefault(str, null) == null) {
            e5Var.N(str);
        } else {
            e5Var.B(str, (com.google.android.gms.internal.measurement.q2) e5Var.f9787h.getOrDefault(str, null));
        }
        h5 h5Var = e5Var.f9789j;
        synchronized (h5Var) {
            linkedHashMap = new LinkedHashMap(h5Var.f6782a);
        }
        return (com.google.android.gms.internal.measurement.w) linkedHashMap.get(str);
    }
}
