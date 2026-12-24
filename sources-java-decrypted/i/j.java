package i;

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import com.nezukosamp.game.R;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class j extends BaseAdapter {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f5062s = -1;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ k f5063t;

    public j(k kVar) {
        this.f5063t = kVar;
        a();
    }

    public final void a() {
        o oVar = this.f5063t.f5066u;
        q qVar = oVar.f5098v;
        if (qVar != null) {
            oVar.i();
            ArrayList arrayList = oVar.f5086j;
            int size = arrayList.size();
            for (int i9 = 0; i9 < size; i9++) {
                if (((q) arrayList.get(i9)) == qVar) {
                    this.f5062s = i9;
                    return;
                }
            }
        }
        this.f5062s = -1;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final q getItem(int i9) {
        k kVar = this.f5063t;
        o oVar = kVar.f5066u;
        oVar.i();
        ArrayList arrayList = oVar.f5086j;
        kVar.getClass();
        int i10 = this.f5062s;
        if (i10 >= 0 && i9 >= i10) {
            i9++;
        }
        return (q) arrayList.get(i9);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        k kVar = this.f5063t;
        o oVar = kVar.f5066u;
        oVar.i();
        int size = oVar.f5086j.size();
        kVar.getClass();
        return this.f5062s < 0 ? size : size - 1;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i9) {
        return i9;
    }

    @Override // android.widget.Adapter
    public final View getView(int i9, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.f5063t.f5065t.inflate(R.layout.abc_list_menu_item_layout, viewGroup, false);
        }
        ((d0) view).e(getItem(i9));
        return view;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
