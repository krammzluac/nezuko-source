package y3;

import android.view.View;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class j implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f10778a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayList f10779b;

    public j(View view, ArrayList arrayList) {
        this.f10778a = view;
        this.f10779b = arrayList;
    }

    @Override // y3.q
    public final void a() {
    }

    @Override // y3.q
    public final void b(r rVar) {
        rVar.w(this);
        this.f10778a.setVisibility(8);
        ArrayList arrayList = this.f10779b;
        int size = arrayList.size();
        for (int i9 = 0; i9 < size; i9++) {
            ((View) arrayList.get(i9)).setVisibility(0);
        }
    }

    @Override // y3.q
    public final void c() {
    }

    @Override // y3.q
    public final void d(r rVar) {
        rVar.w(this);
        rVar.a(this);
    }

    @Override // y3.q
    public final void e() {
    }
}
