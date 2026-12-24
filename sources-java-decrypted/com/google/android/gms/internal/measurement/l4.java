package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.os.UserManager;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public abstract class l4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static UserManager f3002a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile boolean f3003b = !a();

    public static boolean a() {
        return Build.VERSION.SDK_INT >= 24;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0049 A[Catch: all -> 0x000f, TryCatch #1 {all -> 0x000f, blocks: (B:7:0x0009, B:9:0x000d, B:16:0x0017, B:18:0x001b, B:19:0x0023, B:22:0x0028, B:24:0x002e, B:31:0x0049, B:33:0x004d, B:34:0x004f, B:28:0x003a), top: B:40:0x0009, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x004d A[Catch: all -> 0x000f, TryCatch #1 {all -> 0x000f, blocks: (B:7:0x0009, B:9:0x000d, B:16:0x0017, B:18:0x001b, B:19:0x0023, B:22:0x0028, B:24:0x002e, B:31:0x0049, B:33:0x004d, B:34:0x004f, B:28:0x003a), top: B:40:0x0009, inners: #0 }] */
    public static boolean b(Context context) {
        boolean z = true;
        if (f3003b) {
            return true;
        }
        synchronized (l4.class) {
            try {
                if (f3003b) {
                    return true;
                }
                int i9 = 1;
                while (true) {
                    if (i9 <= 2) {
                        if (f3002a == null) {
                            f3002a = (UserManager) context.getSystemService(UserManager.class);
                        }
                        UserManager userManager = f3002a;
                        if (userManager != null) {
                            try {
                                if (!userManager.isUserUnlocked() && userManager.isUserRunning(Process.myUserHandle())) {
                                }
                                if (z) {
                                    f3002a = null;
                                }
                            } catch (NullPointerException e9) {
                                Log.w("DirectBootUtils", "Failed to check if user is unlocked.", e9);
                                f3002a = null;
                                i9++;
                            }
                        }
                        if (z) {
                            f3003b = z;
                        }
                        return z;
                    }
                    z = false;
                    if (z) {
                        f3002a = null;
                    }
                    if (z) {
                        f3003b = z;
                    }
                    return z;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
