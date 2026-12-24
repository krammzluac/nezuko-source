package v6;

import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class e extends Thread {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f9270s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final String f9271t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final String f9272u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final String f9273v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f9274w = 0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f9275x = false;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final /* synthetic */ g f9276y;

    public e(g gVar, int i9, String str) {
        this.f9276y = gVar;
        this.f9270s = i9;
        this.f9271t = str;
        this.f9272u = str.split(r6.":")[0];
        this.f9273v = str.split(r6.":")[1];
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        int i9;
        g gVar;
        while (true) {
            int i10 = this.f9274w;
            i9 = this.f9270s;
            gVar = this.f9276y;
            if (i10 >= 10 || this.f9275x || isInterrupted()) {
                break;
            }
            try {
                this.f9275x = gVar.a(i9, this.f9271t);
            } catch (Exception e9) {
                Log.e(r6."LoadServers", r6."Exception occurred: " + e9.getMessage());
            }
            this.f9274w++;
            if (!this.f9275x) {
                try {
                    Thread.sleep(1000L);
                } catch (InterruptedException e10) {
                    Log.e(r6."LoadServers", r6."Thread interrupted while sleeping: " + e10.getMessage());
                    Thread.currentThread().interrupt();
                }
            }
        }
        if (this.f9275x) {
            return;
        }
        try {
            gVar.f9284t.set(i9, new x6.c(r6."Loading...", this.f9272u, this.f9273v, r6."0", r6."Mobile / PC", r6."0", r6."0", r6."English"));
            gVar.f9283s.runOnUiThread(new androidx.activity.b(19, this));
        } catch (Exception e11) {
            Log.e(r6."LoadServers", r6."Error updating UI: " + e11.getMessage());
        }
    }
}
