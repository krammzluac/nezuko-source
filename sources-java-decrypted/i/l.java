package i;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class l extends BaseAdapter {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final o f5070s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f5071t = -1;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f5072u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final boolean f5073v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final LayoutInflater f5074w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final int f5075x;

    public l(o oVar, LayoutInflater layoutInflater, boolean z, int i9) {
        this.f5073v = z;
        this.f5074w = layoutInflater;
        this.f5070s = oVar;
        this.f5075x = i9;
        a();
    }

    public final void a() {
        o oVar = this.f5070s;
        q qVar = oVar.f5098v;
        if (qVar != null) {
            oVar.i();
            ArrayList arrayList = oVar.f5086j;
            int size = arrayList.size();
            for (int i9 = 0; i9 < size; i9++) {
                if (((q) arrayList.get(i9)) == qVar) {
                    this.f5071t = i9;
                    return;
                }
            }
        }
        this.f5071t = -1;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final q getItem(int i9) {
        ArrayList arrayListL;
        boolean z = this.f5073v;
        o oVar = this.f5070s;
        if (z) {
            oVar.i();
            arrayListL = oVar.f5086j;
        } else {
            arrayListL = oVar.l();
        }
        int i10 = this.f5071t;
        if (i10 >= 0 && i9 >= i10) {
            i9++;
        }
        return (q) arrayListL.get(i9);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        ArrayList arrayListL;
        boolean z = this.f5073v;
        o oVar = this.f5070s;
        if (z) {
            oVar.i();
            arrayListL = oVar.f5086j;
        } else {
            arrayListL = oVar.l();
        }
        int i9 = this.f5071t;
        int size = arrayListL.size();
        return i9 < 0 ? size : size - 1;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i9) {
        return i9;
    }

    @Override // android.widget.Adapter
    public final View getView(int i9, View view, ViewGroup viewGroup) {
        boolean z = false;
        if (view == null) {
            view = this.f5074w.inflate(this.f5075x, viewGroup, false);
        }
        int i10 = getItem(i9).f5105b;
        int i11 = i9 - 1;
        int i12 = i11 >= 0 ? getItem(i11).f5105b : i10;
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        if (this.f5070s.m() && i10 != i12) {
            z = true;
        }
        listMenuItemView.setGroupDividerEnabled(z);
        d0 d0Var = (d0) view;
        if (this.f5072u) {
            listMenuItemView.setForceShowIcon(true);
        }
        d0Var.e(getItem(i9));
        return view;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
