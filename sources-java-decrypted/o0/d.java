package o0;

import android.view.ViewStructure;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f6817a = new d();

    public final int a(ViewStructure viewStructure, int i9) {
        v4.d.m(viewStructure, "structure");
        return viewStructure.addChildCount(i9);
    }

    public final ViewStructure b(ViewStructure viewStructure, int i9) {
        v4.d.m(viewStructure, "structure");
        return viewStructure.newChild(i9);
    }

    public final void c(ViewStructure viewStructure, int i9, int i10, int i11, int i12, int i13, int i14) {
        v4.d.m(viewStructure, "structure");
        viewStructure.setDimens(i9, i10, i11, i12, i13, i14);
    }

    public final void d(ViewStructure viewStructure, int i9, String str, String str2, String str3) {
        v4.d.m(viewStructure, "structure");
        viewStructure.setId(i9, str, str2, str3);
    }
}
