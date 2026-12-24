// [reconstructed] Original obfuscated name: d.j
// [reconstructed] Recovered name: recovered.d.HandlerAppCompatDialogHandler (confidence: Tinggi (bucket))
// [reconstructed] Evidence: case 0 = `DialogInterface.OnClickListener` WeakReference (AppCompat); case lain string `SplashActivity`, `Server down!`, `Versi client tidak didukung...`, `update_files_info`
// [reconstructed] This comment was written during decompilation recovery;
// [reconstructed] the developer's original name/comments are NOT stored in the APK.
package recovered.d;

import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import com.nezukosamp.launcher.SplashActivity;
import com.nezukosamp.launcher.UpdateActivity;
import com.nezukosamp.launcher.UpdateService;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class HandlerAppCompatDialogHandler extends Handler {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f3683c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3684a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f3685b;

    public HandlerAppCompatDialogHandler(DialogInterface dialogInterface) {
        this.f3685b = new WeakReference(dialogInterface);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        long j5;
        final int i9 = 2;
        final int i10 = 4;
        boolean z = true;
        switch (this.f3684a) {
            case 0:
                int i11 = message.what;
                if (i11 == -3 || i11 == -2 || i11 == -1) {
                    ((DialogInterface.OnClickListener) message.obj).onClick((DialogInterface) ((WeakReference) this.f3685b).get(), message.what);
                    return;
                } else {
                    if (i11 != 1) {
                        return;
                    }
                    ((DialogInterface) message.obj).dismiss();
                    return;
                }
            case 1:
                if (message.what != 1) {
                    super.handleMessage(message);
                    return;
                }
                u6.i iVar = (u6.i) this.f3685b;
                if (iVar != null) {
                    c4.a aVar = (c4.a) message.obj;
                    UpdateService updateService = iVar.f9004a;
                    updateService.f3555x = true;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    j7.r rVar = iVar.f9005b;
                    if (jCurrentTimeMillis - rVar.f5714s > 100) {
                        rVar.f5714s = System.currentTimeMillis();
                        Message messageObtain = Message.obtain(updateService.f3551t, 4);
                        messageObtain.getData().putString(r6."status", com.nezukosamp.recovered.UpdateServiceMode.f9002u.name());
                        messageObtain.getData().putBoolean(r6."withProgress", true);
                        messageObtain.getData().putLong(r6."current", iVar.f9006c.f5714s + aVar.f2712s);
                        messageObtain.getData().putLong(r6."total", updateService.z);
                        messageObtain.getData().putString(r6."filename", iVar.f9007d.f10598a);
                        messageObtain.getData().putLong(r6."totalfiles", ((long) iVar.f9008e.size()) - ((long) updateService.A));
                        messageObtain.getData().putLong(r6."currentfile", ((long) iVar.f9009f.f5713s) - ((long) updateService.A));
                        messageObtain.replyTo = updateService.f3550s;
                        Messenger messenger = updateService.f3552u;
                        if (messenger != null) {
                            try {
                                messengeandroidx.compose.foundation.BorderStrokeend(messageObtain);
                                return;
                            } catch (RemoteException e9) {
                                e9.printStackTrace();
                                return;
                            }
                        }
                        return;
                    }
                    return;
                }
                return;
            case 2:
                int i12 = message.what;
                if (i12 == 4) {
                    com.nezukosamp.recovered.UpdateServiceMode hVarValueOf = com.nezukosamp.recovered.UpdateServiceMode.valueOf(message.getData().getString(r6."status", r6.""));
                    try {
                        if (hVarValueOf == com.nezukosamp.recovered.UpdateServiceMode.f9000s) {
                            Message messageObtain2 = Message.obtain((Handler) null, 5);
                            SplashActivity splashActivity = (SplashActivity) this.f3685b;
                            messageObtain2.replyTo = splashActivity.f3538t;
                            splashActivity.f3539recovered.u.BoxWithConstraintsScopeImplend(messageObtain2);
                        } else {
                            if (hVarValueOf != com.nezukosamp.recovered.UpdateServiceMode.f9001t) {
                                return;
                            }
                            Message messageObtain3 = Message.obtain((Handler) null, 4);
                            SplashActivity splashActivity2 = (SplashActivity) this.f3685b;
                            messageObtain3.replyTo = splashActivity2.f3538t;
                            splashActivity2.f3539recovered.u.BoxWithConstraintsScopeImplend(messageObtain3);
                        }
                        return;
                    } catch (RemoteException e10) {
                        e10.printStackTrace();
                        return;
                    }
                }
                if (i12 == 5) {
                    com.nezukosamp.recovered.UpdateStatus dVarValueOf = com.nezukosamp.recovered.UpdateStatus.valueOf(message.getData().getString(r6."status", r6.""));
                    Log.i(r6."SplashActivity", r6."gameStatus = " + dVarValueOf);
                    Log.i(r6."SplashActivity", r6."Server status: " + com.nezukosamp.recovered.SettingsHelper.f10625b);
                    try {
                        if (!com.nezukosamp.recovered.SettingsHelper.f10625b) {
                            Log.e(r6."SplashActivity", r6."Server down!");
                            recovered.androidx.recyclerview.widget.AlertDialogBuilderRecyclerView p0Var = new recovered.androidx.recyclerview.widget.AlertDialogBuilderRecyclerView((SplashActivity) this.f3685b);
                            p0Var.n(r6."Status:");
                            p0Var.k(r6."App server is down, make sure you have the latest version of the client. If the problem persists, contact the developer.");
                            final int i13 = 0;
                            p0Var.m(r6."Exit", new DialogInterface.OnClickListener(this) { // from class: u6.c

                                /* JADX INFO: renamed from: t, reason: collision with root package name */
                                public final /* synthetic */ recovered.d.HandlerAppCompatDialogHandler f8988t;

                                {
                                    this.f8988t = this;
                                }

                                @Override // android.content.DialogInterface.OnClickListener
                                public final void onClick(DialogInterface dialogInterface, int i14) {
                                    int i15 = i13;
                                    recovered.d.HandlerAppCompatDialogHandler jVar = this.f8988t;
                                    switch (i15) {
                                        case 0:
                                            ((SplashActivity) jVar.f3685b).finish();
                                            break;
                                        case 1:
                                            int i16 = recovered.d.HandlerAppCompatDialogHandler.f3683c;
                                            jVar.getClass();
                                            ((SplashActivity) jVar.f3685b).startActivity(new Intent(r6."androirecovered.d.AndroidxAppcompatAppAlertDialogntent.action.VIEW", Uri.parse(com.nezukosamp.recovered.SettingsHelper.f10630g)));
                                            ((SplashActivity) jVar.f3685b).finish();
                                            break;
                                        case 2:
                                            ((SplashActivity) jVar.f3685b).finish();
                                            break;
                                        case 3:
                                            int i17 = recovered.d.HandlerAppCompatDialogHandler.f3683c;
                                            jVar.getClass();
                                            Intent intent = new Intent((SplashActivity) jVar.f3685b, (Class<?>) UpdateActivity.class);
                                            intent.putExtra(r6."mode", g.f8998t.name());
                                            ((SplashActivity) jVar.f3685b).startActivity(intent);
                                            ((SplashActivity) jVar.f3685b).finish();
                                            break;
                                        default:
                                            if (!com.nezukosamp.recovered.SettingsHelper.isNetworkConnected((SplashActivity) jVar.f3685b)) {
                                                Toaskotlinx.coroutines.sync.MutexImplakeText((SplashActivity) jVar.f3685b, r6."No internet connection!", 1).show();
                                            } else {
                                                SplashActivity.g((SplashActivity) jVar.f3685b);
                                            }
                                            break;
                                    }
                                }
                            });
                            ((i) p0Var.f1840t).f3675k = false;
                            p0Var.o();
                            return;
                        }
                        if (dVarValueOf == com.nezukosamp.recovered.UpdateStatus.f8990t && !com.nezukosamp.recovered.SettingsHelper.f10626c) {
                            recovered.androidx.recyclerview.widget.AlertDialogBuilderRecyclerView p0Var2 = new recovered.androidx.recyclerview.widget.AlertDialogBuilderRecyclerView((SplashActivity) this.f3685b);
                            p0Var2.n(r6."Update:");
                            p0Var2.k(r6."Versi client tidak didukung. Silakan join Discord untuk download client versi terbaru!");
                            final int i14 = 1;
                            p0Var2.m(r6."Join Discord", new DialogInterface.OnClickListener(this) { // from class: u6.c

                                /* JADX INFO: renamed from: t, reason: collision with root package name */
                                public final /* synthetic */ recovered.d.HandlerAppCompatDialogHandler f8988t;

                                {
                                    this.f8988t = this;
                                }

                                @Override // android.content.DialogInterface.OnClickListener
                                public final void onClick(DialogInterface dialogInterface, int i15) {
                                    int i16 = i14;
                                    recovered.d.HandlerAppCompatDialogHandler jVar = this.f8988t;
                                    switch (i16) {
                                        case 0:
                                            ((SplashActivity) jVar.f3685b).finish();
                                            break;
                                        case 1:
                                            int i17 = recovered.d.HandlerAppCompatDialogHandler.f3683c;
                                            jVar.getClass();
                                            ((SplashActivity) jVar.f3685b).startActivity(new Intent(r6."androirecovered.d.AndroidxAppcompatAppAlertDialogntent.action.VIEW", Uri.parse(com.nezukosamp.recovered.SettingsHelper.f10630g)));
                                            ((SplashActivity) jVar.f3685b).finish();
                                            break;
                                        case 2:
                                            ((SplashActivity) jVar.f3685b).finish();
                                            break;
                                        case 3:
                                            int i18 = recovered.d.HandlerAppCompatDialogHandler.f3683c;
                                            jVar.getClass();
                                            Intent intent = new Intent((SplashActivity) jVar.f3685b, (Class<?>) UpdateActivity.class);
                                            intent.putExtra(r6."mode", g.f8998t.name());
                                            ((SplashActivity) jVar.f3685b).startActivity(intent);
                                            ((SplashActivity) jVar.f3685b).finish();
                                            break;
                                        default:
                                            if (!com.nezukosamp.recovered.SettingsHelper.isNetworkConnected((SplashActivity) jVar.f3685b)) {
                                                Toaskotlinx.coroutines.sync.MutexImplakeText((SplashActivity) jVar.f3685b, r6."No internet connection!", 1).show();
                                            } else {
                                                SplashActivity.g((SplashActivity) jVar.f3685b);
                                            }
                                            break;
                                    }
                                }
                            });
                            p0Var2.l(r6."Keluar", new DialogInterface.OnClickListener(this) { // from class: u6.c

                                /* JADX INFO: renamed from: t, reason: collision with root package name */
                                public final /* synthetic */ recovered.d.HandlerAppCompatDialogHandler f8988t;

                                {
                                    this.f8988t = this;
                                }

                                @Override // android.content.DialogInterface.OnClickListener
                                public final void onClick(DialogInterface dialogInterface, int i15) {
                                    int i16 = i9;
                                    recovered.d.HandlerAppCompatDialogHandler jVar = this.f8988t;
                                    switch (i16) {
                                        case 0:
                                            ((SplashActivity) jVar.f3685b).finish();
                                            break;
                                        case 1:
                                            int i17 = recovered.d.HandlerAppCompatDialogHandler.f3683c;
                                            jVar.getClass();
                                            ((SplashActivity) jVar.f3685b).startActivity(new Intent(r6."androirecovered.d.AndroidxAppcompatAppAlertDialogntent.action.VIEW", Uri.parse(com.nezukosamp.recovered.SettingsHelper.f10630g)));
                                            ((SplashActivity) jVar.f3685b).finish();
                                            break;
                                        case 2:
                                            ((SplashActivity) jVar.f3685b).finish();
                                            break;
                                        case 3:
                                            int i18 = recovered.d.HandlerAppCompatDialogHandler.f3683c;
                                            jVar.getClass();
                                            Intent intent = new Intent((SplashActivity) jVar.f3685b, (Class<?>) UpdateActivity.class);
                                            intent.putExtra(r6."mode", g.f8998t.name());
                                            ((SplashActivity) jVar.f3685b).startActivity(intent);
                                            ((SplashActivity) jVar.f3685b).finish();
                                            break;
                                        default:
                                            if (!com.nezukosamp.recovered.SettingsHelper.isNetworkConnected((SplashActivity) jVar.f3685b)) {
                                                Toaskotlinx.coroutines.sync.MutexImplakeText((SplashActivity) jVar.f3685b, r6."No internet connection!", 1).show();
                                            } else {
                                                SplashActivity.g((SplashActivity) jVar.f3685b);
                                            }
                                            break;
                                    }
                                }
                            });
                            ((i) p0Var2.f1840t).f3675k = false;
                            p0Var2.o();
                            return;
                        }
                        if (dVarValueOf != com.nezukosamp.recovered.UpdateStatus.f8991u) {
                            if (com.nezukosamp.recovered.SettingsHelper.isNetworkConnected((SplashActivity) this.f3685b)) {
                                SplashActivity.g((SplashActivity) this.f3685b);
                                return;
                            } else {
                                Toaskotlinx.coroutines.sync.MutexImplakeText((SplashActivity) this.f3685b, r6."No internet connection!", 1).show();
                                return;
                            }
                        }
                        ArrayList<String> stringArrayList = message.getData().getStringArrayList(r6."update_files_info");
                        long j9 = message.getData().getLong(r6."update_files_total_size", 0L);
                        recovered.androidx.recyclerview.widget.AlertDialogBuilderRecyclerView p0Var3 = new recovered.androidx.recyclerview.widget.AlertDialogBuilderRecyclerView((SplashActivity) this.f3685b);
                        p0Var3.n(r6."Update Game Files");
                        if (stringArrayList == null || stringArrayList.isEmpty()) {
                            p0Var3.k(r6."Game files update required!");
                        } else {
                            LinearLayout linearLayout = new LinearLayout((SplashActivity) this.f3685b);
                            linearLayout.setOrientation(1);
                            int i15 = (int) (((SplashActivity) this.f3685b).getResources().getDisplayMetrics().density * 18.0f);
                            int i16 = (int) (((SplashActivity) this.f3685b).getResources().getDisplayMetrics().density * 10.0f);
                            linearLayout.setPadding(i15, i16, i15, i16);
                            TextView textView = new TextView((SplashActivity) this.f3685b);
                            textView.setText(String.format(r6."Ditemukan %d file yang perlu diperbarui (%s):", Integer.valueOf(stringArrayList.size()), com.nezukosamp.recovered.SettingsHelper.formatFileSize(j9)));
                            textView.setTextSize(14.0f);
                            textView.setTypeface(null, 1);
                            textView.setPadding(0, 0, 0, (int) (((SplashActivity) this.f3685b).getResources().getDisplayMetrics().density * 8.0f));
                            linearLayout.addView(textView);
                            ScrollView scrollView = new ScrollView((SplashActivity) this.f3685b);
                            scrollView.setLayoutParams(new LinearLayout.LayoutParams(-1, (int) (((SplashActivity) this.f3685b).getResources().getDisplayMetrics().density * 240.0f)));
                            TextView textView2 = new TextView((SplashActivity) this.f3685b);
                            textView2.setTextSize(12.0f);
                            textView2.setLineSpacing(4.0f, 1.15f);
                            StringBuilder sb = new StringBuilder();
                            int i17 = 0;
                            while (i17 < stringArrayList.size()) {
                                String str = stringArrayList.get(i17);
                                String[] strArrSplit = standroidx.compose.foundation.BorderStrokeplit(r6."\\|");
                                if (strArrSplit.length > 0) {
                                    str = strArrSplit[0];
                                }
                                try {
                                    j5 = strArrSplit.length > 2 ? Long.parseLong(strArrSplit[2]) : 0L;
                                    break;
                                } catch (NumberFormatException unused) {
                                }
                                i17++;
                                sb.append(i17);
                                sb.append(r6.". ");
                                sb.append(str);
                                sb.append(r6." (");
                                sb.append(com.nezukosamp.recovered.SettingsHelper.formatFileSize(j5));
                                sb.append(r6.")\n");
                            }
                            textView2.setText(sb.toString());
                            scrollView.addView(textView2);
                            linearLayout.addView(scrollView);
                            ((i) p0Var3.f1840t).f3679o = linearLayout;
                        }
                        final int i18 = 3;
                        p0Var3.m(r6."Update", new DialogInterface.OnClickListener(this) { // from class: u6.c

                            /* JADX INFO: renamed from: t, reason: collision with root package name */
                            public final /* synthetic */ recovered.d.HandlerAppCompatDialogHandler f8988t;

                            {
                                this.f8988t = this;
                            }

                            @Override // android.content.DialogInterface.OnClickListener
                            public final void onClick(DialogInterface dialogInterface, int i19) {
                                int i110 = i18;
                                recovered.d.HandlerAppCompatDialogHandler jVar = this.f8988t;
                                switch (i110) {
                                    case 0:
                                        ((SplashActivity) jVar.f3685b).finish();
                                        break;
                                    case 1:
                                        int i111 = recovered.d.HandlerAppCompatDialogHandler.f3683c;
                                        jVar.getClass();
                                        ((SplashActivity) jVar.f3685b).startActivity(new Intent(r6."androirecovered.d.AndroidxAppcompatAppAlertDialogntent.action.VIEW", Uri.parse(com.nezukosamp.recovered.SettingsHelper.f10630g)));
                                        ((SplashActivity) jVar.f3685b).finish();
                                        break;
                                    case 2:
                                        ((SplashActivity) jVar.f3685b).finish();
                                        break;
                                    case 3:
                                        int i112 = recovered.d.HandlerAppCompatDialogHandler.f3683c;
                                        jVar.getClass();
                                        Intent intent = new Intent((SplashActivity) jVar.f3685b, (Class<?>) UpdateActivity.class);
                                        intent.putExtra(r6."mode", g.f8998t.name());
                                        ((SplashActivity) jVar.f3685b).startActivity(intent);
                                        ((SplashActivity) jVar.f3685b).finish();
                                        break;
                                    default:
                                        if (!com.nezukosamp.recovered.SettingsHelper.isNetworkConnected((SplashActivity) jVar.f3685b)) {
                                            Toaskotlinx.coroutines.sync.MutexImplakeText((SplashActivity) jVar.f3685b, r6."No internet connection!", 1).show();
                                        } else {
                                            SplashActivity.g((SplashActivity) jVar.f3685b);
                                        }
                                        break;
                                }
                            }
                        });
                        p0Var3.l(r6."Lewati", new DialogInterface.OnClickListener(this) { // from class: u6.c

                            /* JADX INFO: renamed from: t, reason: collision with root package name */
                            public final /* synthetic */ recovered.d.HandlerAppCompatDialogHandler f8988t;

                            {
                                this.f8988t = this;
                            }

                            @Override // android.content.DialogInterface.OnClickListener
                            public final void onClick(DialogInterface dialogInterface, int i19) {
                                int i110 = i10;
                                recovered.d.HandlerAppCompatDialogHandler jVar = this.f8988t;
                                switch (i110) {
                                    case 0:
                                        ((SplashActivity) jVar.f3685b).finish();
                                        break;
                                    case 1:
                                        int i111 = recovered.d.HandlerAppCompatDialogHandler.f3683c;
                                        jVar.getClass();
                                        ((SplashActivity) jVar.f3685b).startActivity(new Intent(r6."androirecovered.d.AndroidxAppcompatAppAlertDialogntent.action.VIEW", Uri.parse(com.nezukosamp.recovered.SettingsHelper.f10630g)));
                                        ((SplashActivity) jVar.f3685b).finish();
                                        break;
                                    case 2:
                                        ((SplashActivity) jVar.f3685b).finish();
                                        break;
                                    case 3:
                                        int i112 = recovered.d.HandlerAppCompatDialogHandler.f3683c;
                                        jVar.getClass();
                                        Intent intent = new Intent((SplashActivity) jVar.f3685b, (Class<?>) UpdateActivity.class);
                                        intent.putExtra(r6."mode", g.f8998t.name());
                                        ((SplashActivity) jVar.f3685b).startActivity(intent);
                                        ((SplashActivity) jVar.f3685b).finish();
                                        break;
                                    default:
                                        if (!com.nezukosamp.recovered.SettingsHelper.isNetworkConnected((SplashActivity) jVar.f3685b)) {
                                            Toaskotlinx.coroutines.sync.MutexImplakeText((SplashActivity) jVar.f3685b, r6."No internet connection!", 1).show();
                                        } else {
                                            SplashActivity.g((SplashActivity) jVar.f3685b);
                                        }
                                        break;
                                }
                            }
                        });
                        ((i) p0Var3.f1840t).f3675k = false;
                        p0Var3.o();
                        return;
                    } catch (Exception e11) {
                        e11.printStackTrace();
                        return;
                    }
                }
                return;
            default:
                final UpdateService updateService2 = (UpdateService) this.f3685b;
                updateService2.f3552u = message.replyTo;
                int i19 = message.what;
                if (i19 == 0) {
                    updateService2.b();
                    return;
                }
                if (i19 != 1) {
                    if (i19 == 2) {
                        updateService2.e();
                        return;
                    }
                    try {
                        if (i19 == 4) {
                            Message messageObtain4 = Message.obtain(updateService2.f3551t, 4);
                            messageObtain4.getData().putString(r6."status", ((UpdateService) this.f3685b).f3553v.name());
                            Object obj = this.f3685b;
                            UpdateService updateService3 = (UpdateService) obj;
                            messageObtain4.replyTo = updateService3.f3550s;
                            if (updateService3.f3552u == null) {
                                return;
                            } else {
                                ((UpdateService) obj).f3552recovered.u.BoxWithConstraintsScopeImplend(messageObtain4);
                            }
                        } else {
                            if (i19 != 5) {
                                if (i19 == 7) {
                                    Log.i(r6."UpdateService", r6."UPDATE_STATUS_GAME");
                                    ((UpdateService) this.f3685b).b();
                                    return;
                                } else {
                                    if (i19 == 8) {
                                        updateService2.b();
                                        return;
                                    }
                                    return;
                                }
                            }
                            Message messageObtain5 = Message.obtain(updateService2.f3551t, 5);
                            messageObtain5.getData().putString(r6."status", ((UpdateService) this.f3685b).f3554w.name());
                            ArrayList<String> arrayList = new ArrayList<>();
                            for (com.nezukosamp.recovered.ServerFileEntry aVar2 : ((UpdateService) this.f3685b).f3556y) {
                                arrayList.add(aVar2.f10599b + r6."|" + aVar2.f10604g + r6."|" + aVar2.f10600c + r6."|" + aVar2.f10603f);
                            }
                            messageObtain5.getData().putStringArrayList(r6."update_files_info", arrayList);
                            messageObtain5.getData().putLong(r6."update_files_total_size", ((UpdateService) this.f3685b).z);
                            Object obj2 = this.f3685b;
                            UpdateService updateService4 = (UpdateService) obj2;
                            messageObtain5.replyTo = updateService4.f3550s;
                            if (updateService4.f3552u == null) {
                                return;
                            } else {
                                ((UpdateService) obj2).f3552recovered.u.BoxWithConstraintsScopeImplend(messageObtain5);
                            }
                        }
                        return;
                    } catch (RemoteException e12) {
                        e12.printStackTrace();
                        return;
                    }
                }
                Log.i(r6."UpdateService", r6."isGameFilesUpdateExists");
                if (!(!updateService2.f3556y.isEmpty())) {
                    Log.d(r6."UpdateService", r6."updateGameFiles");
                    Message messageObtain6 = Message.obtain(updateService2.f3551t, 1);
                    messageObtain6.getData().putBoolean(r6."status", true);
                    messageObtain6.replyTo = updateService2.f3550s;
                    Messenger messenger2 = updateService2.f3552u;
                    if (messenger2 != null) {
                        try {
                            messenger2.send(messageObtain6);
                            return;
                        } catch (RemoteException e13) {
                            e13.printStackTrace();
                            return;
                        }
                    }
                    return;
                }
                updateService2.d(com.nezukosamp.recovered.UpdateServiceMode.f9002u);
                Log.i(r6."UpdateService", r6."Download Game Files");
                File file = new File(com.nezukosamp.recovered.SettingsHelper.gameDataDir, r6."files/");
                updateService2.A = 0;
                ArrayList arrayList2 = new ArrayList(updateService2.f3556y);
                updateService2.f3556y.clear();
                j7.q qVar = new j7.q();
                j7.r rVar2 = new j7.r();
                rVar2.f5714s = 0L;
                final String strA = r6."";
                new Thread(new Runnable() { // from class: u6.j

                    /* JADX INFO: renamed from: u, reason: collision with root package name */
                    public final /* synthetic */ boolean f9012u = false;

                    /* JADX INFO: renamed from: v, reason: collision with root package name */
                    public final /* synthetic */ long f9013v = 0;

                    /* JADX INFO: renamed from: w, reason: collision with root package name */
                    public final /* synthetic */ long f9014w = 0;

                    @Override // java.lang.Runnable
                    public final void run() {
                        UpdateService updateService5 = updateService2;
                        Message messageObtain7 = Message.obtain(updateService5.f3551t, 4);
                        messageObtain7.getData().putString(r6."status", h.f9001t.name());
                        messageObtain7.getData().putBoolean(r6."withProgress", true);
                        messageObtain7.getData().putString(r6."filename", strA);
                        messageObtain7.getData().putBoolean(r6."unpacking", this.f9012u);
                        messageObtain7.getData().putLong(r6."current", this.f9013v);
                        messageObtain7.getData().putLong(r6."total", this.f9014w);
                        messageObtain7.replyTo = updateService5.f3550s;
                        Messenger messenger3 = updateService5.f3552u;
                        if (messenger3 != null) {
                            try {
                                messenger3.send(messageObtain7);
                            } catch (RemoteException e14) {
                                e14.printStackTrace();
                            }
                        }
                    }
                }).start();
                qVar.f5713s = 0;
                while (qVar.f5713s < arrayList2.size()) {
                    updateService2.f3555x = z;
                    com.nezukosamp.recovered.ServerFileEntry aVar3 = (com.nezukosamp.recovered.ServerFileEntry) arrayList2.get(qVar.f5713s);
                    Log.i(r6."UpdateService", qVar.f5713s + r6." | filePath = " + aVar3.f10599b);
                    Log.i(r6."UpdateService", r6."Request uri = " + aVar3.f10601d);
                    File parentFile = new File(file, aVar3.f10599b).getParentFile();
                    if (!parentFile.exists()) {
                        parentFile.mkdirs();
                    }
                    File file2 = new File(file, aVar3.f10599b);
                    if (file2.exists()) {
                        file2.delete();
                    }
                    j7.r rVar3 = new j7.r();
                    rVar3.f5714s = System.currentTimeMillis();
                    updateService2.f3555x = z;
                    String str2 = aVar3.f10601d;
                    String string = parentFile.toString();
                    String str3 = aVar3.f10598a;
                    h4.b bVar = new h4.b();
                    bVar.f4820a = str2;
                    bVar.f4821b = string;
                    bVar.f4822c = str3;
                    recovered.g4.PRDownloaderConfigFactoryHolder aVar4 = recovered.g4.PRDownloaderConfigFactoryHolder.f4632f;
                    if (aVar4.f4633a == 0) {
                        synchronized (recovered.g4.PRDownloaderConfigFactoryHolder.class) {
                            try {
                                if (aVar4.f4633a == 0) {
                                    aVar4.f4633a = 20000;
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                    bVar.f4826g = aVar4.f4633a;
                    bVar.f4827h = h4.b.c();
                    bVar.f4828i = null;
                    j7.r rVar4 = rVar2;
                    bVar.f4829j = new u6.i(updateService2, rVar3, rVar2, aVar3, arrayList2, qVar);
                    bVar.f4830k = new q0.d(updateService2, rVar4, aVar3, arrayList2, qVar);
                    StringBuilder sbR = recovered.a2.StringBuilderConstraintLayoutCompose.r(bVar.f4820a);
                    String str4 = File.separator;
                    sbR.append(str4);
                    sbR.append(string);
                    sbR.append(str4);
                    sbR.append(str3);
                    try {
                        byte[] bArrDigest = MessageDigest.getInstance("MD5").digest(sbR.toString().getBytes("UTF-8"));
                        StringBuilder sb2 = new StringBuilder(bArrDigest.length * 2);
                        for (byte b9 : bArrDigest) {
                            int i20 = b9 & 255;
                            if (i20 < 16) {
                                sb2.append("0");
                            }
                            sb2.append(Integer.toHexString(i20));
                        }
                        bVar.f4831l = sb2.toString().hashCode();
                        recovered.g4.FirebaseInstallationsGMSBucket bVarT = recovered.g4.FirebaseInstallationsGMSBucket.t();
                        ((Map) bVarT.f4640t).put(Integer.valueOf(bVar.f4831l), bVar);
                        bVar.f4832m = 1;
                        bVar.f4823d = ((AtomicInteger) bVarT.f4641u).incrementAndGet();
                        recovered.d4.PRDownloaderSingletonHolder.a().f3980a.f3982a.submit(new g4.c(bVar));
                        do {
                            try {
                                Thread.sleep(30L);
                            } catch (InterruptedException e14) {
                                e14.printStackTrace();
                            }
                            break;
                        } while (updateService2.f3555x);
                        qVar.f5713s++;
                        rVar2 = rVar4;
                        z = true;
                    } catch (UnsupportedEncodingException e15) {
                        throw new RuntimeException("UnsupportedEncodingException", e15);
                    } catch (NoSuchAlgorithmException e16) {
                        throw new RuntimeException("NoSuchAlgorithmException", e16);
                    }
                }
                updateService2.f3555x = false;
                final String strA2 = r6."";
                new Thread(new Runnable() { // from class: u6.j

                    /* JADX INFO: renamed from: u, reason: collision with root package name */
                    public final /* synthetic */ boolean f9012u = false;

                    /* JADX INFO: renamed from: v, reason: collision with root package name */
                    public final /* synthetic */ long f9013v = 0;

                    /* JADX INFO: renamed from: w, reason: collision with root package name */
                    public final /* synthetic */ long f9014w = 0;

                    @Override // java.lang.Runnable
                    public final void run() {
                        UpdateService updateService5 = updateService2;
                        Message messageObtain7 = Message.obtain(updateService5.f3551t, 4);
                        messageObtain7.getData().putString(r6."status", h.f9001t.name());
                        messageObtain7.getData().putBoolean(r6."withProgress", true);
                        messageObtain7.getData().putString(r6."filename", strA2);
                        messageObtain7.getData().putBoolean(r6."unpacking", this.f9012u);
                        messageObtain7.getData().putLong(r6."current", this.f9013v);
                        messageObtain7.getData().putLong(r6."total", this.f9014w);
                        messageObtain7.replyTo = updateService5.f3550s;
                        Messenger messenger3 = updateService5.f3552u;
                        if (messenger3 != null) {
                            try {
                                messenger3.send(messageObtain7);
                            } catch (RemoteException e17) {
                                e17.printStackTrace();
                            }
                        }
                    }
                }).start();
                if (updateService2.A <= 0) {
                    updateService2.e();
                    return;
                }
                Log.e(r6."UpdateService", r6."Download failed for " + updateService2.A + r6." files!");
                Message messageObtain7 = Message.obtain(updateService2.f3551t, 9);
                messageObtain7.replyTo = updateService2.f3550s;
                Messenger messenger3 = updateService2.f3552u;
                if (messenger3 != null) {
                    try {
                        messenger3.send(messageObtain7);
                        return;
                    } catch (RemoteException e17) {
                        e17.printStackTrace();
                        return;
                    }
                }
                return;
        }
    }

    public HandlerAppCompatDialogHandler(SplashActivity splashActivity) {
        this.f3685b = splashActivity;
    }

    public /* synthetic */ HandlerAppCompatDialogHandler(SplashActivity splashActivity, int i9) {
        this(splashActivity);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerAppCompatDialogHandler(UpdateService updateService, Looper looper) {
        super(looper);
        this.f3685b = updateService;
    }

    public HandlerAppCompatDialogHandler(u6.i iVar) {
        super(Looper.getMainLooper());
        this.f3685b = iVar;
    }
}
