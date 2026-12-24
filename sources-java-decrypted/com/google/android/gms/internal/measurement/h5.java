package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class h5 implements c7 {
    protected int zza;

    /* JADX WARN: Multi-variable type inference failed */
    public static void b(Iterable iterable, k6 k6Var) {
        Charset charset = e6.f2811a;
        iterable.getClass();
        if (iterable instanceof p6) {
            List listI = ((p6) iterable).i();
            p6 p6Var = (p6) k6Var;
            int size = k6Var.size();
            for (Object obj : listI) {
                if (obj == null) {
                    String strL = a2.a.l("Element at index ", p6Var.size() - size, " is null.");
                    for (int size2 = p6Var.size() - 1; size2 >= size; size2--) {
                        p6Var.remove(size2);
                    }
                    throw new NullPointerException(strL);
                }
                if (obj instanceof p5) {
                    p6Var.e((p5) obj);
                } else {
                    p6Var.add((String) obj);
                }
            }
            return;
        }
        if (iterable instanceof j7) {
            k6Var.addAll((Collection) iterable);
            return;
        }
        if ((k6Var instanceof ArrayList) && (iterable instanceof Collection)) {
            ((ArrayList) k6Var).ensureCapacity(((Collection) iterable).size() + k6Var.size());
        }
        int size3 = k6Var.size();
        for (Object obj2 : iterable) {
            if (obj2 == null) {
                String strL2 = a2.a.l("Element at index ", k6Var.size() - size3, " is null.");
                for (int size4 = k6Var.size() - 1; size4 >= size3; size4--) {
                    k6Var.remove(size4);
                }
                throw new NullPointerException(strL2);
            }
            k6Var.add(obj2);
        }
    }

    public abstract int a(n7 n7Var);

    public final byte[] c() {
        try {
            int iA = ((c6) this).a(null);
            byte[] bArr = new byte[iA];
            s5 s5Var = new s5(bArr, iA);
            ((c6) this).i(s5Var);
            if (s5Var.l() == 0) {
                return bArr;
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e9) {
            throw new RuntimeException(a2.a.o("Serializing ", getClass().getName(), " to a byte array threw an IOException (should never happen)."), e9);
        }
    }
}
