package o2;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import androidx.recyclerview.widget.p0;
import j.r;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import o.k;

/* JADX INFO: loaded from: classes.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final o.f f6846a = new o.f(16);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ThreadPoolExecutor f6847b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f6848c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final k f6849d;

    static {
        j jVar = new j();
        jVar.f6856a = "fonts-androidx";
        jVar.f6857b = 10;
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 10000, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), jVar);
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        f6847b = threadPoolExecutor;
        f6848c = new Object();
        f6849d = new k();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001c A[EDGE_INSN: B:10:0x001c->B:26:0x003e BREAK  A[LOOP:0: B:18:0x002d->B:24:0x003a]] */
    public static f a(String str, Context context, r rVar, int i9) throws Throwable {
        o.f fVar = f6846a;
        Typeface typeface = (Typeface) fVar.b(str);
        if (typeface != null) {
            return new f(typeface);
        }
        try {
            p0 p0VarA = c.a(context, rVar);
            int i10 = p0VarA.f1839s;
            int i11 = 1;
            if (i10 == 0) {
                h[] hVarArr = (h[]) p0VarA.f1840t;
                if (hVarArr != null && hVarArr.length != 0) {
                    int length = hVarArr.length;
                    int i12 = 0;
                    while (true) {
                        if (i12 >= length) {
                            i11 = 0;
                            break;
                        }
                        int i13 = hVarArr[i12].f6854e;
                        if (i13 != 0) {
                            if (i13 >= 0) {
                                i11 = i13;
                                break;
                            }
                            i11 = -3;
                            break;
                        }
                        i12++;
                    }
                }
            } else {
                if (i10 != 1) {
                    i11 = -3;
                    break;
                }
                i11 = -2;
            }
            if (i11 != 0) {
                return new f(i11);
            }
            Typeface typefaceP = k2.g.f5905a.p(context, (h[]) p0VarA.f1840t, i9);
            if (typefaceP == null) {
                return new f(-3);
            }
            fVar.c(str, typefaceP);
            return new f(typefaceP);
        } catch (PackageManager.NameNotFoundException unused) {
            return new f(-1);
        }
    }
}
