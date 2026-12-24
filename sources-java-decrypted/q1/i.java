package q1;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final i f7394f = new i();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f7395a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f7396b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f7397c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f7398d = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f7399e = 1;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return this.f7395a == iVar.f7395a && q4.a.N(this.f7396b, iVar.f7396b) && this.f7397c == iVar.f7397c && s4.h.x(this.f7398d, iVar.f7398d) && h.a(this.f7399e, iVar.f7399e);
    }

    public final int hashCode() {
        return ((((((((this.f7395a ? 1231 : 1237) * 31) + this.f7396b) * 31) + (this.f7397c ? 1231 : 1237)) * 31) + this.f7398d) * 31) + this.f7399e;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("ImeOptions(singleLine=");
        sb.append(this.f7395a);
        sb.append(", capitalization=");
        int i9 = this.f7396b;
        String str2 = "Invalid";
        if (q4.a.N(i9, 0)) {
            str = "None";
        } else if (q4.a.N(i9, 1)) {
            str = "Characters";
        } else if (q4.a.N(i9, 2)) {
            str = "Words";
        } else {
            str = q4.a.N(i9, 3) ? "Sentences" : "Invalid";
        }
        sb.append((Object) str);
        sb.append(", autoCorrect=");
        sb.append(this.f7397c);
        sb.append(", keyboardType=");
        int i10 = this.f7398d;
        if (s4.h.x(i10, 1)) {
            str2 = "Text";
        } else if (s4.h.x(i10, 2)) {
            str2 = "Ascii";
        } else if (s4.h.x(i10, 3)) {
            str2 = "Number";
        } else if (s4.h.x(i10, 4)) {
            str2 = "Phone";
        } else if (s4.h.x(i10, 5)) {
            str2 = "Uri";
        } else if (s4.h.x(i10, 6)) {
            str2 = "Email";
        } else if (s4.h.x(i10, 7)) {
            str2 = "Password";
        } else if (s4.h.x(i10, 8)) {
            str2 = "NumberPassword";
        } else if (s4.h.x(i10, 9)) {
            str2 = "Decimal";
        }
        sb.append((Object) str2);
        sb.append(", imeAction=");
        sb.append((Object) h.b(this.f7399e));
        sb.append(')');
        return sb.toString();
    }
}
