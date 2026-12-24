package k3;

import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class o0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final LinkedHashMap f6024b = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f6025a = new LinkedHashMap();

    public final void a(n0 n0Var) {
        String strO = v1.s.o(n0Var.getClass());
        if (strO.length() <= 0) {
            throw new IllegalArgumentException("navigator name cannot be an empty string".toString());
        }
        LinkedHashMap linkedHashMap = this.f6025a;
        n0 n0Var2 = (n0) linkedHashMap.get(strO);
        if (v4.d.c(n0Var2, n0Var)) {
            return;
        }
        boolean z = false;
        if (n0Var2 != null && n0Var2.f6018b) {
            z = true;
        }
        if (!(!z)) {
            throw new IllegalStateException(("Navigator " + n0Var + " is replacing an already attached " + n0Var2).toString());
        }
        if (!n0Var.f6018b) {
            return;
        }
        throw new IllegalStateException(("Navigator " + n0Var + " is already attached to another NavController").toString());
    }

    public final n0 b(String str) {
        v4.d.m(str, "name");
        if (str.length() <= 0) {
            throw new IllegalArgumentException("navigator name cannot be an empty string".toString());
        }
        n0 n0Var = (n0) this.f6025a.get(str);
        if (n0Var != null) {
            return n0Var;
        }
        throw new IllegalStateException(a2.a.o("Could not find Navigator with name \"", str, "\". You must call NavController.addNavigator() for each navigation type."));
    }
}
