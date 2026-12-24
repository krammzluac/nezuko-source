package androidx.compose.ui.platform;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.provider.Settings;
import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class z2 extends e7.i implements i7.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public u7.b f1159s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f1160t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public /* synthetic */ Object f1161u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ ContentResolver f1162v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final /* synthetic */ Uri f1163w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ a3 f1164x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final /* synthetic */ u7.g f1165y;
    public final /* synthetic */ Context z;

    public z2(ContentResolver r8, Uri r9, a3 r10, u7.g r11, Context r12, c7.e r13) {
        this.f1162v = r8;
        this.f1163w = r9;
        this.f1164x = r10;
        this.f1165y = r11;
        this.z = r12;
        super(2, r13);
    }

    @Override // e7.a
    public final c7.e create(Object r9, c7.e r10) {
        z2 r8 = new z2(this.f1162v, this.f1163w, this.f1164x, this.f1165y, this.z, r10);
        r8.f1161u = r9;
        return r8;
    }

    @Override // i7.e
    public final Object invoke(Object r8, Object r9) {
        return ((z2) create((v7.f) r8, (c7.e) r9)).invokeSuspend(y6.l.f10897a);
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x0082 -> B:35:0x0047). Please report as a decompilation issue!!! */
    @Override // e7.a
    public final Object invokeSuspend(Object r10) {
        d7.a r8 = d7.a.f4017s;
        int r9 = this.f1160t;
        if (r9 == 0) goto L16;
        if (r9 == 1) goto L13;
        if (r9 != 2) goto L12;
        u7.b r11 = this.f1159s;
        v7.f r12 = (v7.f) this.f1161u;
        c6.w(r10);     // Catch: Throwable -> L9
        v7.f r13 = r12;
    L18:
        z2 r14 = this;
    L35:
        r14.f1161u = r13;     // Catch: Throwable -> L29
        r14.f1159s = r11;     // Catch: Throwable -> L29
        r14.f1160t = 1;     // Catch: Throwable -> L29
        Object r15 = r11.b(r14);     // Catch: Throwable -> L29
        if (r15 != r8) goto L22;
        return r8;
    L22:
        v7.f r16 = r13;
        r10 = r15;
    L24:
        if (((Boolean) r10).booleanValue() == false) goto L31;
        r11.c();     // Catch: Throwable -> L29
        Float r17 = new Float(Settings.Global.getFloat(r14.z.getContentResolver(), "animator_duration_scale", 1.0f));     // Catch: Throwable -> L29
        r14.f1161u = r16;     // Catch: Throwable -> L29
        r14.f1159s = r11;     // Catch: Throwable -> L29
        r14.f1160t = 2;     // Catch: Throwable -> L29
        if (r16.e(r17, r14) != r8) goto L28;
        return r8;
    L28:
        r13 = r16;
        goto L35
    L31:
        r14.f1162v.unregisterContentObserver(r14.f1164x);
        return y6.l.f10897a;
    L29:
        th = th;
    L33:
        r14.f1162v.unregisterContentObserver(r14.f1164x);
        throw th;
    L12:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L13:
        r11 = this.f1159s;
        v7.f r18 = (v7.f) this.f1161u;
        c6.w(r10);     // Catch: Throwable -> L9
        r16 = r18;
        r14 = this;
        goto L24
    L16:
        c6.w(r10);
        r13 = (v7.f) this.f1161u;
        this.f1162v.registerContentObserver(this.f1163w, false, this.f1164x);
        r11 = iterator();     // Catch: Throwable -> L9
    L9:
        th = th;
        r14 = this;
        goto L33
    }
}
