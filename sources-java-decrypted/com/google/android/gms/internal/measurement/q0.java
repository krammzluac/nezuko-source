package com.google.android.gms.internal.measurement;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Looper;
import android.os.StrictMode;
import android.util.Log;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class q0 {
    public q0() {
        Object obj = v4.f3173g;
    }

    public static p4 a(Context context, File file) {
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file)));
            try {
                o.k kVar = new o.k();
                HashMap map = new HashMap();
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        Log.w("HermeticFileOverrides", "Parsed " + String.valueOf(file) + " for Android package " + context.getPackageName());
                        p4 p4Var = new p4(kVar);
                        bufferedReader.close();
                        return p4Var;
                    }
                    String[] strArrSplit = line.split(" ", 3);
                    if (strArrSplit.length != 3) {
                        Log.e("HermeticFileOverrides", "Invalid: " + line);
                    } else {
                        String str = new String(strArrSplit[0]);
                        String strDecode = Uri.decode(new String(strArrSplit[1]));
                        String strDecode2 = (String) map.get(strArrSplit[2]);
                        if (strDecode2 == null) {
                            String str2 = new String(strArrSplit[2]);
                            strDecode2 = Uri.decode(str2);
                            if (strDecode2.length() < 1024 || strDecode2 == str2) {
                                map.put(str2, strDecode2);
                            }
                        }
                        o.k kVar2 = (o.k) kVar.getOrDefault(str, null);
                        if (kVar2 == null) {
                            kVar2 = new o.k();
                            kVar.put(str, kVar2);
                        }
                        kVar2.put(strDecode, strDecode2);
                    }
                    throw new RuntimeException(e);
                }
            } catch (Throwable th) {
                try {
                    bufferedReader.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException e9) {
            throw new RuntimeException(e9);
        }
    }

    public static String b(ContentResolver contentResolver, String str) {
        Cursor cursorQuery = contentResolver.query(g4.f2896a, null, null, new String[]{str}, null);
        try {
            if (cursorQuery == null) {
                throw new m4("Failed to connect to GservicesProvider");
            }
            if (!cursorQuery.moveToFirst()) {
                cursorQuery.close();
                return null;
            }
            String string = cursorQuery.getString(1);
            cursorQuery.close();
            return string;
        } catch (Throwable th) {
            if (cursorQuery != null) {
                try {
                    cursorQuery.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public static HashMap c(ContentResolver contentResolver, String[] strArr) {
        Cursor cursorQuery = contentResolver.query(g4.f2897b, null, null, strArr, null);
        try {
            if (cursorQuery == null) {
                throw new m4("Failed to connect to GservicesProvider");
            }
            HashMap map = new HashMap(cursorQuery.getCount(), 1.0f);
            while (cursorQuery.moveToNext()) {
                map.put(cursorQuery.getString(0), cursorQuery.getString(1));
            }
            cursorQuery.close();
            return map;
        } catch (Throwable th) {
            if (cursorQuery != null) {
                try {
                    cursorQuery.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public static x5.d d(Context context) {
        x5.d eVar;
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            StrictMode.allowThreadDiskWrites();
            x5.d eVar2 = x5.a.f10586s;
            try {
                File file = new File(context.getDir("phenotype_hermetic", 0), "overrides.txt");
                eVar = file.exists() ? new x5.e(file) : eVar2;
            } catch (RuntimeException e9) {
                Log.e("HermeticFileOverrides", "no data dir", e9);
            }
            if (eVar.b()) {
                eVar2 = new x5.e(a(context, (File) eVar.a()));
            }
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
            return eVar2;
        } catch (Throwable th) {
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
            throw th;
        }
    }

    public static synchronized void e() {
    }

    public static boolean f() {
        return Looper.myLooper() == Looper.getMainLooper();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean g(int i9, byte[] bArr, int i10) {
        while (i9 < i10 && bArr[i9] >= 0) {
            i9++;
        }
        if (i9 < i10) {
            while (i9 < i10) {
                int i11 = i9 + 1;
                int iA = bArr[i9];
                if (iA < 0) {
                    if (iA < -32) {
                        if (i11 >= i10) {
                            if (iA == 0) {
                                break;
                            }
                        } else if (iA >= -62) {
                            i9 += 2;
                            if (bArr[i11] > -65) {
                            }
                        }
                        return false;
                    }
                    if (iA < -16) {
                        if (i11 >= i10 - 1) {
                            iA = c8.a(i11, bArr, i10);
                        } else {
                            int i12 = i9 + 2;
                            char c9 = bArr[i11];
                            if (c9 <= -65 && ((iA != -32 || c9 >= -96) && (iA != -19 || c9 < -96))) {
                                i9 += 3;
                                if (bArr[i12] > -65) {
                                }
                            }
                        }
                        return false;
                    }
                    if (i11 >= i10 - 2) {
                        iA = c8.a(i11, bArr, i10);
                    } else {
                        int i13 = i9 + 2;
                        int i14 = bArr[i11];
                        if (i14 <= -65) {
                            if ((((i14 + 112) + (iA << 28)) >> 30) == 0) {
                                int i15 = i9 + 3;
                                if (bArr[i13] <= -65) {
                                    i9 += 4;
                                    if (bArr[i15] > -65) {
                                    }
                                }
                            }
                        }
                    }
                    return false;
                    if (iA == 0) {
                        break;
                    }
                    return false;
                }
                i9 = i11;
            }
        }
        return true;
    }
}
