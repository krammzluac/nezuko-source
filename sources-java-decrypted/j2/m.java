package j2;

import android.view.View;
import com.google.android.material.sidesheet.SideSheetBehavior;
import com.wardrumstudios.utils.WarGamepad;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class m implements Runnable {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f5646s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ int f5647t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ Object f5648u;

    public /* synthetic */ m(int i9, int i10, Object obj) {
        this.f5646s = i10;
        this.f5648u = obj;
        this.f5647t = i9;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i9 = this.f5646s;
        int i10 = this.f5647t;
        Object obj = this.f5648u;
        switch (i9) {
            case 0:
                ((i8.d) obj).P(i10);
                break;
            case 1:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) obj;
                View view = (View) sideSheetBehavior.f3430o.get();
                if (view != null) {
                    sideSheetBehavior.t(view, i10, false);
                }
                break;
            case 2:
                ((v6.g) obj).notifyItemChanged(i10);
                break;
            default:
                ((WarGamepad) obj).lambda$USBDeviceAttached$0(i10);
                break;
        }
    }
}
