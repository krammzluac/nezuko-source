package w4;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class p5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public o5 f10091a;

    public /* synthetic */ p5(o5 o5Var) {
        this.f10091a = o5Var;
    }

    public final void a(String str, Bundle bundle) {
        String string;
        o5 o5Var = this.f10091a;
        j5 j5Var = o5Var.f10050j;
        o5.i(j5Var);
        j5Var.o();
        if (o5Var.j()) {
            return;
        }
        if (bundle.isEmpty()) {
            string = null;
        } else {
            if (str == null || str.isEmpty()) {
                str = "auto";
            }
            Uri.Builder builder = new Uri.Builder();
            builder.path(str);
            for (String str2 : bundle.keySet()) {
                builder.appendQueryParameter(str2, bundle.getString(str2));
            }
            string = builder.build().toString();
        }
        if (TextUtils.isEmpty(string)) {
            return;
        }
        x4 x4Var = o5Var.f10048h;
        o5.h(x4Var);
        x4Var.f10301x.g(string);
        o5.h(x4Var);
        o5Var.f10054n.getClass();
        x4Var.f10302y.b(System.currentTimeMillis());
    }

    public final boolean b() {
        o5 o5Var = this.f10091a;
        if (!TextUtils.isEmpty(o5Var.f10042b)) {
            return false;
        }
        p4 p4Var = o5Var.f10049i;
        o5.i(p4Var);
        return p4Var.w(3);
    }

    public final boolean c() {
        x4 x4Var = this.f10091a.f10048h;
        o5.h(x4Var);
        return x4Var.f10302y.a() > 0;
    }

    public final boolean d() {
        if (!c()) {
            return false;
        }
        o5 o5Var = this.f10091a;
        o5Var.f10054n.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        x4 x4Var = o5Var.f10048h;
        o5.h(x4Var);
        return jCurrentTimeMillis - x4Var.f10302y.a() > o5Var.f10047g.v(null, y.U);
    }
}
