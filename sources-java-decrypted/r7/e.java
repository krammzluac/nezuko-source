package r7;

import java.util.Collection;

/* JADX INFO: loaded from: classes.dex */
public abstract class e extends v4.d {
    public static int y0(Iterable iterable) {
        v4.d.m(iterable, "<this>");
        if (iterable instanceof Collection) {
            return ((Collection) iterable).size();
        }
        return 10;
    }
}
