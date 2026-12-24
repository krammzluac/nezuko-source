package v1;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final l f9108b = new l(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final l f9109c = new l(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final l f9110d = new l(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9111a;

    public l(int i9) {
        this.f9111a = i9;
    }

    public final boolean a(l lVar) {
        int i9 = this.f9111a;
        return (lVar.f9111a | i9) == i9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof l) {
            return this.f9111a == ((l) obj).f9111a;
        }
        return false;
    }

    public final int hashCode() {
        return this.f9111a;
    }

    public final String toString() {
        CharSequence charSequenceValueOf;
        int i9 = this.f9111a;
        if (i9 == 0) {
            return "TextDecoration.None";
        }
        ArrayList arrayList = new ArrayList();
        if ((i9 & 1) != 0) {
            arrayList.add("Underline");
        }
        if ((i9 & 2) != 0) {
            arrayList.add("LineThrough");
        }
        if (arrayList.size() == 1) {
            return "TextDecoration." + ((String) arrayList.get(0));
        }
        StringBuilder sb = new StringBuilder("TextDecoration[");
        StringBuilder sb2 = new StringBuilder();
        sb2.append((CharSequence) "");
        int size = arrayList.size();
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            Object obj = arrayList.get(i11);
            i10++;
            if (i10 > 1) {
                sb2.append((CharSequence) ", ");
            }
            if (obj == null || (obj instanceof CharSequence)) {
                charSequenceValueOf = (CharSequence) obj;
            } else {
                if (obj instanceof Character) {
                    sb2.append(((Character) obj).charValue());
                } else {
                    charSequenceValueOf = String.valueOf(obj);
                }
            }
            sb2.append(charSequenceValueOf);
        }
        sb2.append((CharSequence) "");
        String string = sb2.toString();
        v4.d.l(string, "fastJoinTo(StringBuilder…form)\n        .toString()");
        sb.append(string);
        sb.append(']');
        return sb.toString();
    }
}
