package com.google.android.gms.internal.measurement;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public abstract class a6 extends g5 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final c6 f2756s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public c6 f2757t;

    public a6(c6 c6Var) {
        this.f2756s = c6Var;
        if (c6Var.q()) {
            throw new IllegalArgumentException("Default instance must be immutable.");
        }
        this.f2757t = (c6) c6Var.g(4);
    }

    public final a6 a(c6 c6Var) {
        c6 c6Var2 = this.f2756s;
        if (c6Var2.equals(c6Var)) {
            return this;
        }
        if (!this.f2757t.q()) {
            c6 c6Var3 = (c6) c6Var2.g(4);
            c6 c6Var4 = this.f2757t;
            l7 l7Var = l7.f3014c;
            l7Var.getClass();
            l7Var.a(c6Var3.getClass()).c(c6Var3, c6Var4);
            this.f2757t = c6Var3;
        }
        c6 c6Var5 = this.f2757t;
        l7 l7Var2 = l7.f3014c;
        l7Var2.getClass();
        l7Var2.a(c6Var5.getClass()).c(c6Var5, c6Var);
        return this;
    }

    public final c6 b() {
        c6 c6VarC = c();
        c6VarC.getClass();
        if (c6.k(c6VarC, true)) {
            return c6VarC;
        }
        throw new androidx.fragment.app.q("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }

    public final c6 c() {
        if (this.f2757t.q()) {
            this.f2757t.o();
        }
        return this.f2757t;
    }

    public final /* synthetic */ Object clone() {
        a6 a6Var = (a6) this.f2756s.g(5);
        a6Var.f2757t = c();
        return a6Var;
    }

    public final void d() {
        if (this.f2757t.q()) {
            return;
        }
        c6 c6Var = (c6) this.f2756s.g(4);
        c6 c6Var2 = this.f2757t;
        l7 l7Var = l7.f3014c;
        l7Var.getClass();
        l7Var.a(c6Var.getClass()).c(c6Var, c6Var2);
        this.f2757t = c6Var;
    }

    public final void e(byte[] bArr, int i9, t5 t5Var) throws j6 {
        if (!this.f2757t.q()) {
            c6 c6Var = (c6) this.f2756s.g(4);
            c6 c6Var2 = this.f2757t;
            l7 l7Var = l7.f3014c;
            l7Var.getClass();
            l7Var.a(c6Var.getClass()).c(c6Var, c6Var2);
            this.f2757t = c6Var;
        }
        try {
            l7 l7Var2 = l7.f3014c;
            c6 c6Var3 = this.f2757t;
            l7Var2.getClass();
            n7 n7VarA = l7Var2.a(c6Var3.getClass());
            c6 c6Var4 = this.f2757t;
            l5 l5Var = new l5();
            t5Var.getClass();
            n7VarA.d(c6Var4, bArr, 0, i9, l5Var);
        } catch (j6 e9) {
            throw e9;
        } catch (IOException e10) {
            throw new RuntimeException("Reading from byte array should not throw IOException.", e10);
        } catch (IndexOutOfBoundsException unused) {
            throw j6.d();
        }
    }
}
