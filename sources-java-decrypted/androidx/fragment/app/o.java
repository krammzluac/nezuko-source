package androidx.fragment.app;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class o extends i8.l {
    public final /* synthetic */ r z;

    public o(r rVar) {
        this.z = rVar;
    }

    @Override // i8.l
    public final View q(int i9) {
        r rVar = this.z;
        View view = rVar.X;
        if (view != null) {
            return view.findViewById(i9);
        }
        throw new IllegalStateException("Fragment " + rVar + " does not have a view");
    }

    @Override // i8.l
    public final boolean t() {
        return this.z.X != null;
    }
}
