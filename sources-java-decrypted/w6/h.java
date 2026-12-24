package w6;

import android.content.DialogInterface;
import com.nezukosamp.launcher.ui.fragment.SettingsPageFragment;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f10441s;

    public /* synthetic */ h(int i9) {
        this.f10441s = i9;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i9) {
        switch (this.f10441s) {
            case 0:
                int i10 = SettingsPageFragment.K0;
                dialogInterface.dismiss();
                break;
            default:
                int i11 = SettingsPageFragment.K0;
                dialogInterface.dismiss();
                break;
        }
    }
}
