package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import d.e;
import i.e0;
import i.n;
import i.o;
import i.q;

/* JADX INFO: loaded from: classes.dex */
public final class ExpandedMenuView extends ListView implements n, e0, AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final int[] f611t = {R.attr.background, R.attr.divider};

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public o f612s;

    public ExpandedMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setOnItemClickListener(this);
        e eVar = new e(context, context.obtainStyledAttributes(attributeSet, f611t, R.attr.listViewStyle, 0));
        if (eVar.v(0)) {
            setBackgroundDrawable(eVar.m(0));
        }
        if (eVar.v(1)) {
            setDivider(eVar.m(1));
        }
        eVar.z();
    }

    @Override // i.n
    public final boolean a(q qVar) {
        return this.f612s.q(qVar, null, 0);
    }

    @Override // i.e0
    public final void c(o oVar) {
        this.f612s = oVar;
    }

    public int getWindowAnimations() {
        return 0;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setChildrenDrawingCacheEnabled(false);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i9, long j5) {
        a((q) getAdapter().getItem(i9));
    }
}
