package r7;

import java.io.Serializable;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class d implements Serializable {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Pattern f8002s;

    public d() {
        Pattern patternCompile = Pattern.compile("([0-9a-fA-F]*:[0-9a-fA-F:.]*)|([\\d.]+)");
        v4.d.l(patternCompile, "compile(pattern)");
        this.f8002s = patternCompile;
    }

    public final String toString() {
        String string = this.f8002s.toString();
        v4.d.l(string, "nativePattern.toString()");
        return string;
    }
}
