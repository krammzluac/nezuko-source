package d;

import android.content.DialogInterface;
import android.view.View;
import android.widget.AdapterView;
import j.s0;
import j.v0;

/* JADX INFO: loaded from: classes.dex */
public final class h implements AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f3662s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ Object f3663t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ Object f3664u;

    public /* synthetic */ h(Object obj, int i9, Object obj2) {
        this.f3662s = i9;
        this.f3664u = obj;
        this.f3663t = obj2;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i9, long j5) {
        int i10 = this.f3662s;
        Object obj = this.f3664u;
        switch (i10) {
            case 0:
                i iVar = (i) obj;
                DialogInterface.OnClickListener onClickListener = iVar.f3678n;
                l lVar = (l) this.f3663t;
                onClickListener.onClick(lVar.f3698b, i9);
                if (!iVar.f3680p) {
                    lVar.f3698b.dismiss();
                }
                break;
            default:
                s0 s0Var = (s0) obj;
                s0Var.Z.setSelection(i9);
                v0 v0Var = s0Var.Z;
                if (v0Var.getOnItemClickListener() != null) {
                    v0Var.performItemClick(view, i9, s0Var.W.getItemId(i9));
                }
                s0Var.dismiss();
                break;
        }
    }
}
