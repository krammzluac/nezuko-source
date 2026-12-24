package x5;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f10587a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d.e f10588b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public d.e f10589c;

    public c(String str) {
        d.e eVar = new d.e();
        this.f10588b = eVar;
        this.f10589c = eVar;
        this.f10587a = str;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(32);
        sb.append(this.f10587a);
        sb.append('{');
        d.e eVar = (d.e) this.f10588b.f3641v;
        String str = "";
        while (eVar != null) {
            Object obj = eVar.f3640u;
            sb.append(str);
            Object obj2 = eVar.f3639t;
            if (((String) obj2) != null) {
                sb.append((String) obj2);
                sb.append('=');
            }
            if (obj == null || !obj.getClass().isArray()) {
                sb.append(obj);
            } else {
                String strDeepToString = Arrays.deepToString(new Object[]{obj});
                sb.append((CharSequence) strDeepToString, 1, strDeepToString.length() - 1);
            }
            eVar = (d.e) eVar.f3641v;
            str = ", ";
        }
        sb.append('}');
        return sb.toString();
    }
}
