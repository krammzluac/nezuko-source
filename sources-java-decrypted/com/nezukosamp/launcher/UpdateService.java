package com.nezukosamp.launcher;

import a8.r;
import a8.u;
import a8.w;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import d.j;
import e8.f;
import e8.i;
import f6.b;
import i8.n;
import java.io.File;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONObject;
import r6.a;
import u6.d;
import u6.h;
import u6.k;
import x6.e;
import y3.z;

/* JADX INFO: loaded from: classes.dex */
public class UpdateService extends Service {
    public int A;
    public String B;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Messenger f3550s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public j f3551t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Messenger f3552u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public h f3553v = h.f9000s;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public d f3554w = d.f8989s;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f3555x = false;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public ArrayList f3556y = new ArrayList();
    public long z = 0;

    static {
        "com.nezukosamp.game";
        "app-game-release.apk";
    }

    public UpdateService() {
        "";
    }

    /* JADX WARN: Code duplicated, block: B:62:0x0271  */
    public final void a(String str, String str2) {
        Iterator it;
        File file;
        Log.d("UpdateService", "checkGameFilesUpdate");
        this.f3556y = new ArrayList();
        long j5 = 0;
        this.z = 0L;
        File file2 = new File(e.f10624a, "files");
        if (e.f10633j == x6.d.f10619s) {
            String string = getSharedPreferences("samp_settings", 0).getString("gpu_type", "");
            if (!string.isEmpty()) {
                try {
                    e.f10633j = x6.d.valueOf(string);
                    Log.i("UpdateService", "Restored GPU_TYPE from prefs: " + e.f10633j.name());
                } catch (Exception unused) {
                }
            }
        }
        ArrayList arrayListA = x6.a.a(new JSONObject(e.g(str)));
        arrayListA.addAll(x6.a.a(new JSONObject(e.g(str2))));
        boolean z = getSharedPreferences("samp_settings", 0).getBoolean("modify_files", true);
        Iterator it2 = arrayListA.iterator();
        while (it2.hasNext()) {
            x6.a aVar = (x6.a) it2.next();
            if (!aVar.f10602e.equalsIgnoreCase("all")) {
                String strA = "dxt";
                String str3 = aVar.f10602e;
                if (!str3.equalsIgnoreCase(strA) || e.f10633j == x6.d.f10620t) {
                    if (!str3.equalsIgnoreCase("pvr") || e.f10633j == x6.d.f10621u) {
                        if (!str3.equalsIgnoreCase("etc") || e.f10633j == x6.d.f10622v) {
                        }
                    }
                }
            }
            String str4 = aVar.f10599b;
            File file3 = new File(file2, str4);
            long j9 = aVar.f10600c;
            if (str4 != null) {
                String strReplace = str4.toLowerCase().replace("\\", "/");
                if (strReplace.equals("samp/settings.json") || strReplace.equals("samp/svlog.txt") || strReplace.equals("gta_sa.set") || strReplace.equals("gtasatelem.set") || strReplace.equals("servers.json")) {
                    file = file2;
                    it = it2;
                    if (file3.exists()) {
                        it2 = it;
                        file2 = file;
                        j5 = 0;
                    } else {
                        j5 = 0;
                        aVar.f10603f = 0L;
                        aVar.f10604g = "MISSING";
                        this.f3556y.add(aVar);
                        this.z += j9;
                        Log.w("UpdateService", "[MISSING DYNAMIC] " + str4 + " expected=" + j9);
                        it2 = it;
                        file2 = file;
                    }
                }
            }
            if (!file3.exists()) {
                aVar.f10603f = j5;
                aVar.f10604g = "MISSING";
                this.f3556y.add(aVar);
                this.z += j9;
                Log.w("UpdateService", "[MISSING] " + str4 + " | Expected: " + j9 + " bytes");
            } else if (!z) {
                long length = file3.length();
                if (length != j9) {
                    if (str4 == null) {
                        file = file2;
                        it = it2;
                        aVar.f10603f = length;
                        aVar.f10604g = "SIZE_MISMATCH";
                        this.f3556y.add(aVar);
                        this.z += j9;
                        Log.w("UpdateService", "[SIZE MISMATCH] " + str4 + " | Local: " + length + " != Expected: " + j9 + " bytes");
                    } else {
                        String lowerCase = str4.toLowerCase();
                        if ((lowerCase.endsWith(".dat") || lowerCase.endsWith(".txt") || lowerCase.endsWith(".cfg") || lowerCase.endsWith(".ini") || lowerCase.endsWith(".ide") || lowerCase.endsWith(".json")) && length > j5) {
                            long jAbs = Math.abs(length - j9);
                            file = file2;
                            it = it2;
                            if (jAbs <= Math.max(2048L, (long) (length * 0.05d))) {
                                Log.d("UpdateService", "[TOLERATED CRLF/LF] " + str4 + " | Local: " + length + " vs Expected: " + j9 + " (diff=" + jAbs + ")");
                            }
                        } else {
                            file = file2;
                            it = it2;
                        }
                        aVar.f10603f = length;
                        aVar.f10604g = "SIZE_MISMATCH";
                        this.f3556y.add(aVar);
                        this.z += j9;
                        Log.w("UpdateService", "[SIZE MISMATCH] " + str4 + " | Local: " + length + " != Expected: " + j9 + " bytes");
                    }
                    it2 = it;
                    file2 = file;
                    j5 = 0;
                }
            }
        }
    }

    public final void b() {
        f fVarD;
        Log.d("UpdateService", "checkUpdate()");
        d(h.f9001t);
        u uVar = new u();
        w wVar = new w();
        wVar.d(e.f10629f);
        i iVar = new i(uVar, wVar.a(), false);
        k kVar = new k(this);
        if (!iVar.f4256v.compareAndSet(false, true)) {
            throw new IllegalStateException("Already Executed".toString());
        }
        n nVar = n.f5268a;
        iVar.f4257w = n.f5268a.g();
        iVar.f4254t.getClass();
        b bVar = iVar.H.f482s;
        f fVar = new f(iVar, kVar);
        bVar.getClass();
        synchronized (bVar) {
            ((ArrayDeque) bVar.f4367d).add(fVar);
            if (!iVar.J && (fVarD = bVar.d(((r) iVar.I.f5544c).f473e)) != null) {
                fVar.f4247s = fVarD.f4247s;
            }
        }
        bVar.g();
    }

    public final boolean c() {
        PackageInfo packageInfo;
        Log.i("UpdateService", "isGameUpdateExists");
        PackageManager packageManager = getPackageManager();
        if (packageManager != null) {
            try {
                packageInfo = packageManager.getPackageInfo("com.nezukosamp.game", 1);
            } catch (PackageManager.NameNotFoundException unused) {
                return true;
            }
        } else {
            packageInfo = null;
        }
        String str = packageInfo != null ? packageInfo.versionName : null;
        Log.d("UpdateService", "isGameUpdateExists -> currentVersion " + str + " | mUpdateVersion " + this.B);
        return str == null || !str.equals(this.B);
    }

    public final void d(h hVar) {
        if (hVar.name().isEmpty() || this.f3553v == hVar) {
            return;
        }
        this.f3553v = hVar;
        Message messageObtain = Message.obtain(this.f3551t, 4);
        messageObtain.getData().putString("status", this.f3553v.name());
        messageObtain.replyTo = this.f3550s;
        Messenger messenger = this.f3552u;
        if (messenger != null) {
            try {
                messenger.send(messageObtain);
            } catch (RemoteException e9) {
                e9.printStackTrace();
            }
        }
    }

    public final void e() {
        d(h.f9000s);
        Message messageObtain = Message.obtain(this.f3551t, 2);
        messageObtain.getData().putBoolean("status", true);
        messageObtain.replyTo = this.f3550s;
        Messenger messenger = this.f3552u;
        if (messenger != null) {
            try {
                messenger.send(messageObtain);
            } catch (RemoteException e9) {
                e9.printStackTrace();
            }
        }
        d(h.f9000s);
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        Messenger messenger = this.f3550s;
        if (messenger != null) {
            return messenger.getBinder();
        }
        return null;
    }

    @Override // android.app.Service
    public final void onCreate() {
        HandlerThread handlerThread = new HandlerThread("ServiceStartArguments", 10);
        handlerThread.start();
        Context applicationContext = getApplicationContext();
        f4.a aVar = new f4.a();
        g4.a aVar2 = g4.a.f4632f;
        aVar2.f4633a = 30000;
        aVar2.f4634b = 30000;
        aVar2.f4635c = "PRDownloader";
        aVar2.f4636d = aVar;
        aVar2.f4637e = new z(applicationContext);
        d4.a.a().f3980a.f3983b.execute(new i4.a());
        g4.b.t();
        this.f3551t = new j(this, handlerThread.getLooper());
        this.f3550s = new Messenger(this.f3551t);
    }

    @Override // android.app.Service
    public final void onDestroy() {
    }

    @Override // android.app.Service
    public final void onRebind(Intent intent) {
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i9, int i10) {
        return 1;
    }

    @Override // android.app.Service
    public final boolean onUnbind(Intent intent) {
        return false;
    }
}
