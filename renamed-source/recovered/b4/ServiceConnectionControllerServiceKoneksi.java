// [reconstructed] Original obfuscated name: b4.d
// [reconstructed] Recovered name: recovered.b4.ServiceConnectionControllerServiceKoneksi (confidence: Tinggi (bucket))
// [reconstructed] Evidence: case 0 string `com.bda.controller.IControllerService`; case 1/2 dipakai Splash/UpdateActivity `new d(1/2,this)`
// [reconstructed] This comment was written during decompilation recovery;
// [reconstructed] the developer's original name/comments are NOT stored in the APK.
package recovered.b4;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.widget.Toast;
import com.nezukosamp.launcher.SplashActivity;
import com.nezukosamp.launcher.UpdateActivity;

/* JADX INFO: loaded from: classes.dex */
public final class ServiceConnectionControllerServiceKoneksi implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2318a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2319b;

    public /* synthetic */ ServiceConnectionControllerServiceKoneksi(int i9, Object obj) {
        this.f2318a = i9;
        this.f2319b = obj;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        int i9 = this.f2318a;
        i iVar = null;
        Object obj = this.f2319b;
        switch (i9) {
            case 0:
                e eVar = (e) obj;
                int i10 = h.f2330a;
                if (iBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.bda.controller.IControllerService");
                    if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof i)) {
                        g gVar = new g();
                        gVar.f2329a = iBinder;
                        iVar = gVar;
                    } else {
                        iVar = (i) iInterfaceQueryLocalInterface;
                    }
                }
                eVar.f2322c = iVar;
                eVar.c();
                if (eVar.f2326g == 5) {
                    eVar.d(5);
                    eVar.d(7);
                }
                break;
            case 1:
                SplashActivity splashActivity = (SplashActivity) obj;
                splashActivity.f3539u = new Messenger(iBinder);
                if (!com.nezukosamp.recovered.SettingsHelper.isNetworkConnected(splashActivity)) {
                    Toaskotlinx.coroutines.sync.MutexImplakeText(splashActivity, r6."No internet connection!", 1).show();
                } else {
                    Message messageObtain = Message.obtain((Handler) null, 0);
                    messageObtain.replyTo = splashActivity.f3538t;
                    try {
                        splashActivity.f3539recovered.u.BoxWithConstraintsScopeImplend(messageObtain);
                    } catch (RemoteException e9) {
                        e9.printStackTrace();
                        return;
                    }
                }
                break;
            default:
                UpdateActivity updateActivity = (UpdateActivity) obj;
                updateActivity.f3545t = new Messenger(iBinder);
                if (updateActivity.f3546u == com.nezukosamp.recovered.UpdateActivityMode.f8998t) {
                    Message messageObtain2 = Message.obtain((Handler) null, 7);
                    messageObtain2.replyTo = updateActivity.f3544s;
                    try {
                        ((UpdateActivity) obj).f3545t.send(messageObtain2);
                    } catch (RemoteException e10) {
                        e10.printStackTrace();
                    }
                }
                break;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        int i9 = this.f2318a;
        Object obj = this.f2319b;
        switch (i9) {
            case 0:
                ((e) obj).f2322c = null;
                break;
            case 1:
                ((SplashActivity) obj).f3539u = null;
                break;
            default:
                ((UpdateActivity) obj).f3545t = null;
                break;
        }
    }
}
