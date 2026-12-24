package i;

import android.view.CollapsibleActionView;
import android.view.View;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes.dex */
public final class t extends FrameLayout implements h.d {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final CollapsibleActionView f5132s;

    /* JADX WARN: Multi-variable type inference failed */
    public t(View view) {
        super(view.getContext());
        this.f5132s = (CollapsibleActionView) view;
        addView(view);
    }

    @Override // h.d
    public final void b() {
        this.f5132s.onActionViewExpanded();
    }

    @Override // h.d
    public final void d() {
        this.f5132s.onActionViewCollapsed();
    }
}
