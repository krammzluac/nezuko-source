package androidx.emoji2.text;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import android.os.Handler;
import androidx.compose.ui.platform.a3;
import androidx.recyclerview.widget.p0;
import java.nio.MappedByteBuffer;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class u implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f1257a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j.r f1258b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final v1.s f1259c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f1260d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Handler f1261e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Executor f1262f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ThreadPoolExecutor f1263g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public a6.b f1264h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public a3 f1265i;

    public u(Context context, j.r rVar) {
        v1.s sVar = v.f1266d;
        this.f1260d = new Object();
        if (context == null) {
            throw new NullPointerException("Context cannot be null");
        }
        this.f1257a = context.getApplicationContext();
        this.f1258b = rVar;
        this.f1259c = sVar;
    }

    @Override // androidx.emoji2.text.k
    public final void a(a6.b bVar) {
        synchronized (this.f1260d) {
            this.f1264h = bVar;
        }
        c();
    }

    public final void b() {
        synchronized (this.f1260d) {
            try {
                this.f1264h = null;
                a3 a3Var = this.f1265i;
                if (a3Var != null) {
                    v1.s sVar = this.f1259c;
                    Context context = this.f1257a;
                    sVar.getClass();
                    context.getContentResolver().unregisterContentObserver(a3Var);
                    this.f1265i = null;
                }
                Handler handler = this.f1261e;
                if (handler != null) {
                    handler.removeCallbacks(null);
                }
                this.f1261e = null;
                ThreadPoolExecutor threadPoolExecutor = this.f1263g;
                if (threadPoolExecutor != null) {
                    threadPoolExecutor.shutdown();
                }
                this.f1262f = null;
                this.f1263g = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c() {
        synchronized (this.f1260d) {
            try {
                if (this.f1264h == null) {
                    return;
                }
                if (this.f1262f == null) {
                    ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new a("emojiCompat"));
                    threadPoolExecutor.allowCoreThreadTimeOut(true);
                    this.f1263g = threadPoolExecutor;
                    this.f1262f = threadPoolExecutor;
                }
                final int i9 = 0;
                this.f1262f.execute(new Runnable(this) { // from class: androidx.emoji2.text.t

                    /* JADX INFO: renamed from: t, reason: collision with root package name */
                    public final /* synthetic */ u f1256t;

                    {
                        this.f1256t = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i9) {
                            case 0:
                                u uVar = this.f1256t;
                                synchronized (uVar.f1260d) {
                                    try {
                                        if (uVar.f1264h == null) {
                                            return;
                                        }
                                        try {
                                            o2.h hVarD = uVar.d();
                                            int i10 = hVarD.f6854e;
                                            if (i10 == 2) {
                                                synchronized (uVar.f1260d) {
                                                }
                                            }
                                            if (i10 != 0) {
                                                throw new RuntimeException("fetchFonts result is not OK. (" + i10 + ")");
                                            }
                                            try {
                                                int i11 = n2.g.f6682a;
                                                n2.f.a("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                                                v1.s sVar = uVar.f1259c;
                                                Context context = uVar.f1257a;
                                                sVar.getClass();
                                                Typeface typefaceP = k2.g.f5905a.p(context, new o2.h[]{hVarD}, 0);
                                                MappedByteBuffer mappedByteBufferH0 = q4.a.h0(uVar.f1257a, hVarD.f6850a);
                                                if (mappedByteBufferH0 == null || typefaceP == null) {
                                                    throw new RuntimeException("Unable to open file.");
                                                }
                                                try {
                                                    n2.f.a("EmojiCompat.MetadataRepo.create");
                                                    h.h hVar = new h.h(typefaceP, i8.d.U(mappedByteBufferH0));
                                                    n2.f.b();
                                                    n2.f.b();
                                                    synchronized (uVar.f1260d) {
                                                        try {
                                                            a6.b bVar = uVar.f1264h;
                                                            if (bVar != null) {
                                                                bVar.C(hVar);
                                                            }
                                                        } catch (Throwable th) {
                                                            throw th;
                                                        }
                                                        break;
                                                    }
                                                    uVar.b();
                                                    return;
                                                } catch (Throwable th2) {
                                                    int i12 = n2.g.f6682a;
                                                    n2.f.b();
                                                    throw th2;
                                                }
                                            } catch (Throwable th3) {
                                                int i13 = n2.g.f6682a;
                                                n2.f.b();
                                                throw th3;
                                            }
                                            break;
                                        } catch (Throwable th4) {
                                            synchronized (uVar.f1260d) {
                                                try {
                                                    a6.b bVar2 = uVar.f1264h;
                                                    if (bVar2 != null) {
                                                        bVar2.B(th4);
                                                    }
                                                    uVar.b();
                                                    return;
                                                } catch (Throwable th5) {
                                                    throw th5;
                                                }
                                            }
                                        }
                                    } catch (Throwable th6) {
                                        throw th6;
                                    }
                                }
                            default:
                                this.f1256t.c();
                                return;
                        }
                    }
                });
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final o2.h d() throws Throwable {
        try {
            v1.s sVar = this.f1259c;
            Context context = this.f1257a;
            j.r rVar = this.f1258b;
            sVar.getClass();
            p0 p0VarA = o2.c.a(context, rVar);
            if (p0VarA.f1839s != 0) {
                throw new RuntimeException("fetchFonts failed (" + p0VarA.f1839s + ")");
            }
            o2.h[] hVarArr = (o2.h[]) p0VarA.f1840t;
            if (hVarArr == null || hVarArr.length == 0) {
                throw new RuntimeException("fetchFonts failed (empty result)");
            }
            return hVarArr[0];
        } catch (PackageManager.NameNotFoundException e9) {
            throw new RuntimeException("provider not found", e9);
        }
    }
}
