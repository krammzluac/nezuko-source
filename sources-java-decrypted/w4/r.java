package w4;

import android.os.Bundle;
import android.text.TextUtils;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f10116a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f10117b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f10118c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f10119d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f10120e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final u f10121f;

    public r(o5 o5Var, String str, String str2, String str3, long j5, long j9, u uVar) {
        q4.a.r(str2);
        q4.a.r(str3);
        q4.a.v(uVar);
        this.f10116a = str2;
        this.f10117b = str3;
        this.f10118c = TextUtils.isEmpty(str) ? null : str;
        this.f10119d = j5;
        this.f10120e = j9;
        if (j9 != 0 && j9 > j5) {
            p4 p4Var = o5Var.f10049i;
            o5.i(p4Var);
            p4Var.f10085i.b(p4.u(str2), p4.u(str3), "Event created with reverse previous/current timestamps. appId, name");
        }
        this.f10121f = uVar;
    }

    public final r a(o5 o5Var, long j5) {
        return new r(o5Var, this.f10118c, this.f10116a, this.f10117b, this.f10119d, j5, this.f10121f);
    }

    public final String toString() {
        return "Event{appId='" + this.f10116a + "', name='" + this.f10117b + "', params=" + String.valueOf(this.f10121f) + "}";
    }

    public r(o5 o5Var, String str, String str2, String str3, long j5, Bundle bundle) {
        u uVar;
        q4.a.r(str2);
        q4.a.r(str3);
        this.f10116a = str2;
        this.f10117b = str3;
        this.f10118c = TextUtils.isEmpty(str) ? null : str;
        this.f10119d = j5;
        this.f10120e = 0L;
        if (bundle.isEmpty()) {
            uVar = new u(new Bundle());
        } else {
            Bundle bundle2 = new Bundle(bundle);
            Iterator<String> it = bundle2.keySet().iterator();
            while (it.hasNext()) {
                String next = it.next();
                if (next == null) {
                    p4 p4Var = o5Var.f10049i;
                    o5.i(p4Var);
                    p4Var.f10082f.d("Param name can't be null");
                } else {
                    g8 g8Var = o5Var.f10052l;
                    o5.h(g8Var);
                    Object objI0 = g8Var.i0(bundle2.get(next), next);
                    if (objI0 == null) {
                        p4 p4Var2 = o5Var.f10049i;
                        o5.i(p4Var2);
                        p4Var2.f10085i.c(o5Var.f10053m.f(next), "Param value can't be null");
                    } else {
                        g8 g8Var2 = o5Var.f10052l;
                        o5.h(g8Var2);
                        g8Var2.H(bundle2, next, objI0);
                    }
                }
                it.remove();
            }
            uVar = new u(bundle2);
        }
        this.f10121f = uVar;
    }
}
