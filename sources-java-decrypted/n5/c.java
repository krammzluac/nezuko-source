package n5;

import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class c extends z3.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f6686b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f6687c;

    public c(View view, int i9) {
        this.f6686b = i9;
        this.f6687c = view;
    }

    @Override // z3.c
    public final void a(Drawable drawable) {
        int i9 = this.f6686b;
        View view = this.f6687c;
        switch (i9) {
            case 0:
                d dVar = (d) view;
                dVar.setIndeterminate(false);
                dVar.a(dVar.f6689t, dVar.f6690u);
                break;
            case 1:
                d dVar2 = (d) view;
                if (!dVar2.f6694y) {
                    dVar2.setVisibility(dVar2.z);
                }
                break;
            default:
                ColorStateList colorStateList = ((g5.b) view).G;
                if (colorStateList != null) {
                    l2.b.h(drawable, colorStateList);
                }
                break;
        }
    }

    @Override // z3.c
    public final void b(Drawable drawable) {
        switch (this.f6686b) {
            case 2:
                g5.b bVar = (g5.b) this.f6687c;
                ColorStateList colorStateList = bVar.G;
                if (colorStateList != null) {
                    l2.b.g(drawable, colorStateList.getColorForState(bVar.K, colorStateList.getDefaultColor()));
                }
                break;
        }
    }
}
