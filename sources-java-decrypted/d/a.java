package d;

import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public abstract class a extends ViewGroup.MarginLayoutParams {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3592a;

    public a(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.f3592a = 0;
    }

    public a(a aVar) {
        super((ViewGroup.MarginLayoutParams) aVar);
        this.f3592a = 0;
        this.f3592a = aVar.f3592a;
    }
}
