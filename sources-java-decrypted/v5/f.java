package v5;

import com.google.android.material.internal.CheckableImageButton;

/* JADX INFO: loaded from: classes.dex */
public final class f extends p {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f9178e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f(o oVar, int i9) {
        super(oVar);
        this.f9178e = i9;
    }

    @Override // v5.p
    public final void r() {
        switch (this.f9178e) {
            case 0:
                o oVar = this.f9206b;
                oVar.G = null;
                CheckableImageButton checkableImageButton = oVar.f9204y;
                checkableImageButton.setOnLongClickListener(null);
                v4.d.j0(checkableImageButton, null);
                break;
        }
    }
}
