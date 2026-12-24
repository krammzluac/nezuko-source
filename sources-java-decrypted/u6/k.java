package u6;

import a8.y;
import android.content.pm.PackageManager;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import com.nezukosamp.launcher.UpdateService;
import java.util.ArrayList;
import java.util.Objects;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class k implements a8.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ UpdateService f9015a;

    public k(UpdateService updateService) {
        this.f9015a = updateService;
    }

    public final void a() {
        d dVar = d.f8989s;
        UpdateService updateService = this.f9015a;
        updateService.f3554w = dVar;
        Message messageObtain = Message.obtain(updateService.f3551t, 5);
        messageObtain.getData().putString(r6."status", updateService.f3554w.name());
        messageObtain.replyTo = updateService.f3550s;
        Messenger messenger = updateService.f3552u;
        if (messenger != null) {
            try {
                messenger.send(messageObtain);
            } catch (RemoteException e9) {
                e9.printStackTrace();
            }
        }
    }

    public final void b(y yVar) {
        d dVar;
        UpdateService updateService = this.f9015a;
        try {
            JSONObject jSONObject = new JSONObject(yVar.f519y.b());
            x6.e.f10625b = jSONObject.optBoolean(r6."app_server_status", true);
            x6.e.f10626c = jSONObject.optBoolean(r6."app_beta_status", false);
            updateService.B = jSONObject.optString(r6."game_version", jSONObject.optString(r6."clientVersion", r6."1.0.0"));
            jSONObject.optString(r6."game_url", jSONObject.optString(r6."client_url", r6.""));
            Log.i(r6."UpdateService", r6."mUpdateVersion = " + updateService.B);
            updateService.f3556y = new ArrayList();
            updateService.f3554w = d.f8989s;
            Message messageObtain = Message.obtain(updateService.f3551t, 10);
            messageObtain.replyTo = updateService.f3550s;
            Messenger messenger = updateService.f3552u;
            if (messenger != null) {
                try {
                    messenger.send(messageObtain);
                } catch (RemoteException e9) {
                    e9.printStackTrace();
                }
            }
            updateService.a(jSONObject.optString(r6."lite_list_url", jSONObject.optString(r6."data_lite_url", r6."")), jSONObject.optString(r6."samp_list_url", jSONObject.optString(r6."data_samp_url", r6."")));
            try {
                updateService.getPackageManager().getPackageInfo(r6."com.nezukosamp.game", 128);
                if (!updateService.c() || x6.e.f10626c) {
                    Log.i(r6."UpdateService", r6."isGameFilesUpdateExists");
                    dVar = updateService.f3556y.isEmpty() ^ true ? d.f8991u : d.f8992v;
                } else {
                    dVar = d.f8990t;
                }
            } catch (PackageManager.NameNotFoundException unused) {
                dVar = d.f8990t;
            }
            updateService.f3554w = dVar;
            updateService.d(h.f9000s);
        } catch (Exception e10) {
            String strA = r6."UpdateService";
            String message = e10.getMessage();
            Objects.requireNonNull(message);
            Log.e(strA, message);
            updateService.f3554w = d.f8989s;
            Message messageObtain2 = Message.obtain(updateService.f3551t, 5);
            messageObtain2.getData().putString(r6."status", updateService.f3554w.name());
            messageObtain2.replyTo = updateService.f3550s;
            Messenger messenger2 = updateService.f3552u;
            if (messenger2 != null) {
                try {
                    messenger2.send(messageObtain2);
                } catch (RemoteException e11) {
                    e11.printStackTrace();
                }
            }
        }
    }
}
