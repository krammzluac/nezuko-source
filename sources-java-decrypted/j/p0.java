package j;

import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.widget.ListAdapter;
import androidx.appcompat.app.AlertController$RecycleListView;

/* JADX INFO: loaded from: classes.dex */
public final class p0 implements u0, DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public d.m f5435s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public ListAdapter f5436t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public CharSequence f5437u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ v0 f5438v;

    public p0(v0 v0Var) {
        this.f5438v = v0Var;
    }

    @Override // j.u0
    public final void a(int i9) {
        Log.e("AppCompatSpinner", "Cannot set horizontal offset for MODE_DIALOG, ignoring");
    }

    @Override // j.u0
    public final boolean b() {
        d.m mVar = this.f5435s;
        if (mVar != null) {
            return mVar.isShowing();
        }
        return false;
    }

    @Override // j.u0
    public final int c() {
        return 0;
    }

    @Override // j.u0
    public final void d(int i9, int i10) {
        if (this.f5436t == null) {
            return;
        }
        v0 v0Var = this.f5438v;
        androidx.recyclerview.widget.p0 p0Var = new androidx.recyclerview.widget.p0(v0Var.getPopupContext());
        CharSequence charSequence = this.f5437u;
        if (charSequence != null) {
            p0Var.n(charSequence);
        }
        ListAdapter listAdapter = this.f5436t;
        int selectedItemPosition = v0Var.getSelectedItemPosition();
        d.i iVar = (d.i) p0Var.f1840t;
        iVar.f3677m = listAdapter;
        iVar.f3678n = this;
        iVar.f3681q = selectedItemPosition;
        iVar.f3680p = true;
        d.m mVarA = p0Var.a();
        this.f5435s = mVarA;
        AlertController$RecycleListView alertController$RecycleListView = mVarA.f3728x.f3703g;
        n0.d(alertController$RecycleListView, i9);
        n0.c(alertController$RecycleListView, i10);
        this.f5435s.show();
    }

    @Override // j.u0
    public final void dismiss() {
        d.m mVar = this.f5435s;
        if (mVar != null) {
            mVar.dismiss();
            this.f5435s = null;
        }
    }

    @Override // j.u0
    public final int f() {
        return 0;
    }

    @Override // j.u0
    public final Drawable g() {
        return null;
    }

    @Override // j.u0
    public final CharSequence h() {
        return this.f5437u;
    }

    @Override // j.u0
    public final void j(CharSequence charSequence) {
        this.f5437u = charSequence;
    }

    @Override // j.u0
    public final void m(Drawable drawable) {
        Log.e("AppCompatSpinner", "Cannot set popup background for MODE_DIALOG, ignoring");
    }

    @Override // j.u0
    public final void n(int i9) {
        Log.e("AppCompatSpinner", "Cannot set vertical offset for MODE_DIALOG, ignoring");
    }

    @Override // j.u0
    public final void o(ListAdapter listAdapter) {
        this.f5436t = listAdapter;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i9) {
        v0 v0Var = this.f5438v;
        v0Var.setSelection(i9);
        if (v0Var.getOnItemClickListener() != null) {
            v0Var.performItemClick(null, i9, this.f5436t.getItemId(i9));
        }
        dismiss();
    }

    @Override // j.u0
    public final void p(int i9) {
        Log.e("AppCompatSpinner", "Cannot set horizontal (original) offset for MODE_DIALOG, ignoring");
    }
}
