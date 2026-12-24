package w4;

import android.os.Bundle;
import android.text.TextUtils;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class z7 implements u4, f8 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ y7 f10424s;

    public /* synthetic */ z7(y7 y7Var) {
        this.f10424s = y7Var;
    }

    @Override // w4.f8
    public final void a(String str, String str2, Bundle bundle) {
        boolean zIsEmpty = TextUtils.isEmpty(str);
        y7 y7Var = this.f10424s;
        if (!zIsEmpty) {
            y7Var.f().x(new i.g(this, str, str2, bundle, 6));
            return;
        }
        o5 o5Var = y7Var.f10392l;
        if (o5Var != null) {
            p4 p4Var = o5Var.f10049i;
            o5.i(p4Var);
            p4Var.f10082f.c(str2, "AppId not known when logging event");
        }
    }

    @Override // w4.u4
    public final void b(String str, int i9, Throwable th, byte[] bArr, Map map) {
        this.f10424s.p(str, i9, th, bArr, map);
    }
}
