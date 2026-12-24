package p2;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final byte[] f7045e = new byte[1792];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CharSequence f7046a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f7047b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f7048c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public char f7049d;

    static {
        for (int i9 = 0; i9 < 1792; i9++) {
            f7045e[i9] = Character.getDirectionality(i9);
        }
    }

    public a(CharSequence charSequence) {
        this.f7046a = charSequence;
        this.f7047b = charSequence.length();
    }

    public final byte a() {
        int i9 = this.f7048c - 1;
        CharSequence charSequence = this.f7046a;
        char cCharAt = charSequence.charAt(i9);
        this.f7049d = cCharAt;
        if (Character.isLowSurrogate(cCharAt)) {
            int iCodePointBefore = Character.codePointBefore(charSequence, this.f7048c);
            this.f7048c -= Character.charCount(iCodePointBefore);
            return Character.getDirectionality(iCodePointBefore);
        }
        this.f7048c--;
        char c9 = this.f7049d;
        return c9 < 1792 ? f7045e[c9] : Character.getDirectionality(c9);
    }
}
