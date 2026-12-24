package u6;

import android.content.DialogInterface;
import android.content.Intent;
import com.nezukosamp.launcher.SplashActivity;
import com.nezukosamp.launcher.UpdateActivity;
import com.wardrumstudios.utils.WarMedia;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f8994s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ Object f8995t;

    public /* synthetic */ e(int i9, Object obj) {
        this.f8994s = i9;
        this.f8995t = obj;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i9) {
        int i10 = this.f8994s;
        Object obj = this.f8995t;
        switch (i10) {
            case 0:
                f fVar = (f) obj;
                fVar.getClass();
                UpdateActivity updateActivity = fVar.f8996a;
                updateActivity.startActivity(new Intent(updateActivity, (Class<?>) SplashActivity.class));
                updateActivity.finish();
                break;
            default:
                ((WarMedia) obj).lambda$ShowSDErrorDialog$0(dialogInterface, i9);
                break;
        }
    }
}
