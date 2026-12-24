package a0;

import android.content.Context;
import android.view.ViewGroup;
import com.google.android.gms.internal.measurement.r4;
import com.nezukosamp.game.R;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class r extends ViewGroup {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f87s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final ArrayList f88t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final ArrayList f89u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final r4 f90v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f91w;

    public r(Context context) {
        super(context);
        this.f87s = 5;
        ArrayList arrayList = new ArrayList();
        this.f88t = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.f89u = arrayList2;
        this.f90v = new r4(2);
        setClipChildren(false);
        s sVar = new s(context);
        addView(sVar);
        arrayList.add(sVar);
        arrayList2.add(sVar);
        this.f91w = 1;
        setTag(R.id.hide_in_inspector_tag, Boolean.TRUE);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i9, int i10, int i11, int i12) {
    }

    @Override // android.view.View
    public final void onMeasure(int i9, int i10) {
        setMeasuredDimension(0, 0);
    }
}
