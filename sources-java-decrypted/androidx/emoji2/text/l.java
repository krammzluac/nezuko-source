package androidx.emoji2.text;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Object f1230j = new Object();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static volatile l f1231k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ReentrantReadWriteLock f1232a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final o.c f1233b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile int f1234c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Handler f1235d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final g f1236e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final k f1237f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final v1.u f1238g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f1239h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final e f1240i;

    public l(v vVar) {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.f1232a = reentrantReadWriteLock;
        this.f1234c = 3;
        this.f1237f = vVar.f1227a;
        int i9 = vVar.f1228b;
        this.f1239h = i9;
        this.f1240i = vVar.f1229c;
        this.f1235d = new Handler(Looper.getMainLooper());
        this.f1233b = new o.c();
        this.f1238g = new v1.u();
        g gVar = new g(23, this);
        this.f1236e = gVar;
        reentrantReadWriteLock.writeLock().lock();
        if (i9 == 0) {
            try {
                this.f1234c = 0;
            } catch (Throwable th) {
                this.f1232a.writeLock().unlock();
                throw th;
            }
        }
        reentrantReadWriteLock.writeLock().unlock();
        if (b() == 0) {
            gVar.A();
        }
    }

    public static l a() {
        l lVar;
        synchronized (f1230j) {
            try {
                lVar = f1231k;
                if (!(lVar != null)) {
                    throw new IllegalStateException("EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK's manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return lVar;
    }

    public static boolean c() {
        return f1231k != null;
    }

    public final int b() {
        this.f1232a.readLock().lock();
        try {
            return this.f1234c;
        } finally {
            this.f1232a.readLock().unlock();
        }
    }

    public final void d() {
        if (!(this.f1239h == 1)) {
            throw new IllegalStateException("Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading");
        }
        if (b() == 1) {
            return;
        }
        this.f1232a.writeLock().lock();
        try {
            if (this.f1234c == 0) {
                this.f1232a.writeLock().unlock();
                return;
            }
            this.f1234c = 0;
            this.f1232a.writeLock().unlock();
            this.f1236e.A();
        } catch (Throwable th) {
            this.f1232a.writeLock().unlock();
            throw th;
        }
    }

    public final void e(Throwable th) {
        ArrayList arrayList = new ArrayList();
        this.f1232a.writeLock().lock();
        try {
            this.f1234c = 2;
            arrayList.addAll(this.f1233b);
            this.f1233b.clear();
            this.f1232a.writeLock().unlock();
            this.f1235d.post(new androidx.activity.g(arrayList, this.f1234c, th));
        } catch (Throwable th2) {
            this.f1232a.writeLock().unlock();
            throw th2;
        }
    }

    public final void f() {
        ArrayList arrayList = new ArrayList();
        this.f1232a.writeLock().lock();
        try {
            this.f1234c = 1;
            arrayList.addAll(this.f1233b);
            this.f1233b.clear();
            this.f1232a.writeLock().unlock();
            this.f1235d.post(new androidx.activity.g(this.f1234c, arrayList));
        } catch (Throwable th) {
            this.f1232a.writeLock().unlock();
            throw th;
        }
    }

    public final CharSequence g(int i9, int i10, CharSequence charSequence) {
        if (!(b() == 1)) {
            throw new IllegalStateException("Not initialized yet");
        }
        if (i9 < 0) {
            throw new IllegalArgumentException("start cannot be negative");
        }
        if (i10 < 0) {
            throw new IllegalArgumentException("end cannot be negative");
        }
        s4.h.l("start should be <= than end", i9 <= i10);
        if (charSequence == null) {
            return null;
        }
        s4.h.l("start should be < than charSequence length", i9 <= charSequence.length());
        s4.h.l("end should be < than charSequence length", i10 <= charSequence.length());
        return (charSequence.length() == 0 || i9 == i10) ? charSequence : this.f1236e.B(charSequence, i9, i10, false);
    }

    public final void h(j jVar) {
        if (jVar == null) {
            throw new NullPointerException("initCallback cannot be null");
        }
        this.f1232a.writeLock().lock();
        try {
            if (this.f1234c == 1 || this.f1234c == 2) {
                this.f1235d.post(new androidx.activity.g(jVar, this.f1234c));
            } else {
                this.f1233b.add(jVar);
            }
        } finally {
            this.f1232a.writeLock().unlock();
        }
    }
}
