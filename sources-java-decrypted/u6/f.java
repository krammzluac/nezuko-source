package u6;

import android.content.Intent;
import android.os.Handler;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import android.widget.ProgressBar;
import androidx.recyclerview.widget.p0;
import com.google.android.material.textview.MaterialTextView;
import com.nezukosamp.game.R;
import com.nezukosamp.launcher.SplashActivity;
import com.nezukosamp.launcher.UpdateActivity;

/* JADX INFO: loaded from: classes.dex */
public final class f extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ UpdateActivity f8996a;

    public f(UpdateActivity updateActivity) {
        this.f8996a = updateActivity;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int i9 = message.what;
        int i10 = 0;
        UpdateActivity updateActivity = this.f8996a;
        if (i9 == 1) {
            Log.i(r6."UpdateActivity", r6."UpdateService.UPDATE_GAME");
            if (!message.getData().getBoolean(r6."status", false)) {
                Log.e(r6."UpdateActivity", r6."Error update game");
                return;
            }
            Message messageObtain = Message.obtain((Handler) null, 2);
            messageObtain.replyTo = updateActivity.f3544s;
            try {
                updateActivity.f3545t.send(messageObtain);
                return;
            } catch (RemoteException e9) {
                e = e9;
            }
        } else {
            if (i9 == 2) {
                Log.i(r6."UpdateActivity", r6."UpdateService.FINISH_UPDATE_GAME");
                UpdateActivity updateActivity2 = this.f8996a;
                int i11 = UpdateActivity.f3543y;
                updateActivity2.g(true, 100L, 100L);
                updateActivity.startActivity(new Intent(updateActivity, (Class<?>) SplashActivity.class));
                updateActivity.finish();
                return;
            }
            if (i9 == 4) {
                Log.i(r6."UpdateActivity", r6."UpdateService.UPDATE_STATUS");
                String string = message.getData().getString(r6."status", r6."");
                Log.i(r6."UpdateActivity", r6."statusname = " + string);
                if (string.length() >= 2) {
                    int iOrdinal = h.valueOf(string).ordinal();
                    if (iOrdinal == 0) {
                        if (updateActivity.f3547v) {
                            return;
                        }
                        Message messageObtain2 = Message.obtain((Handler) null, 1);
                        messageObtain2.replyTo = updateActivity.f3544s;
                        try {
                            updateActivity.f3545t.send(messageObtain2);
                        } catch (RemoteException e10) {
                            e10.printStackTrace();
                        }
                        updateActivity.f3547v = true;
                        return;
                    }
                    if (iOrdinal == 1 || iOrdinal == 2) {
                        ((MaterialTextView) updateActivity.findViewById(R.id.update_state)).setText(r6."Updating game...");
                        if (message.getData().getBoolean(r6."withProgress", false)) {
                            long j5 = message.getData().getLong(r6."total", 0L);
                            long j9 = message.getData().getLong(r6."current", 0L);
                            ProgressBar progressBar = (ProgressBar) updateActivity.findViewById(R.id.progressBar);
                            progressBar.setIndeterminate(false);
                            progressBar.setMax((int) (j5 / 1000));
                            progressBar.setProgress((int) (j9 / 1000));
                            ((MaterialTextView) updateActivity.findViewById(R.id.progress)).setText(((j9 * 100) / (j5 + 1)) + r6."%");
                            ((MaterialTextView) updateActivity.findViewById(R.id.filename)).setText(r6."");
                            ((MaterialTextView) updateActivity.findViewById(R.id.size)).setText(r6."");
                            return;
                        }
                        return;
                    }
                    if (iOrdinal != 3) {
                        return;
                    }
                    ((MaterialTextView) updateActivity.findViewById(R.id.update_state)).setText(r6."Updating game files...");
                    if (message.getData().getBoolean(r6."withProgress", false)) {
                        long j10 = message.getData().getLong(r6."total", 0L);
                        long j11 = message.getData().getLong(r6."current", 0L);
                        String strReplace = message.getData().getString(r6."filename", r6."").replace(r6."8.com.nezukosamp.game.", r6."");
                        message.getData().getLong(r6."totalfiles", 0L);
                        message.getData().getLong(r6."currentfile", 0L);
                        ProgressBar progressBar2 = (ProgressBar) updateActivity.findViewById(R.id.progressBar);
                        progressBar2.setIndeterminate(false);
                        progressBar2.setMax((int) (j10 / 1000));
                        progressBar2.setProgress((int) (j11 / 1000));
                        MaterialTextView materialTextView = (MaterialTextView) updateActivity.findViewById(R.id.progress);
                        StringBuilder sb = new StringBuilder();
                        long j12 = (100 * j11) / (1 + j10);
                        sb.append(j12);
                        sb.append(r6."%");
                        materialTextView.setText(sb.toString());
                        ((MaterialTextView) updateActivity.findViewById(R.id.filename)).setText(strReplace);
                        ((MaterialTextView) updateActivity.findViewById(R.id.size)).setText(x6.e.b(j11) + r6." / " + x6.e.b(j10));
                        Log.i(r6."UpdateActivity", "[" + strReplace + r6."] total = " + j10 + r6." | current = " + j11 + r6." + " + j12 + r6."%");
                        return;
                    }
                    return;
                }
                return;
            }
            if (i9 != 9) {
                return;
            }
            Log.e(r6."UpdateActivity", r6."UpdateActivity -> UpdateService.UPDATE_STATUS_ERROR");
            try {
                p0 p0Var = new p0(updateActivity);
                p0Var.n(r6."Update:");
                p0Var.k(r6."Failed to download the update!");
                p0Var.m(r6."Ok", new e(i10, this));
                ((d.i) p0Var.f1840t).f3675k = false;
                p0Var.o();
                return;
            } catch (Exception e11) {
                e = e11;
            }
        }
        e.printStackTrace();
    }
}
