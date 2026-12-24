package p2;

import android.text.SpannableStringBuilder;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f7050d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f7051e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final b f7052f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final b f7053g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f7054a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f7055b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g f7056c;

    static {
        h hVar = i.f7066c;
        f7050d = Character.toString((char) 8206);
        f7051e = Character.toString((char) 8207);
        f7052f = new b(false, 2, hVar);
        f7053g = new b(true, 2, hVar);
    }

    public b(boolean z, int i9, h hVar) {
        this.f7054a = z;
        this.f7055b = i9;
        this.f7056c = hVar;
    }

    public static int a(CharSequence charSequence) {
        byte directionality;
        a aVar = new a(charSequence);
        aVar.f7048c = 0;
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        while (true) {
            int i12 = aVar.f7048c;
            if (i12 < aVar.f7047b && i9 == 0) {
                CharSequence charSequence2 = aVar.f7046a;
                char cCharAt = charSequence2.charAt(i12);
                aVar.f7049d = cCharAt;
                if (Character.isHighSurrogate(cCharAt)) {
                    int iCodePointAt = Character.codePointAt(charSequence2, aVar.f7048c);
                    aVar.f7048c = Character.charCount(iCodePointAt) + aVar.f7048c;
                    directionality = Character.getDirectionality(iCodePointAt);
                } else {
                    aVar.f7048c++;
                    char c9 = aVar.f7049d;
                    directionality = c9 < 1792 ? a.f7045e[c9] : Character.getDirectionality(c9);
                }
                if (directionality != 0) {
                    if (directionality == 1 || directionality == 2) {
                        if (i11 == 0) {
                            return 1;
                        }
                    } else if (directionality != 9) {
                        switch (directionality) {
                            case 14:
                            case 15:
                                i11++;
                                i10 = -1;
                                continue;
                            case 16:
                            case 17:
                                i11++;
                                i10 = 1;
                                continue;
                            case 18:
                                i11--;
                                i10 = 0;
                                continue;
                        }
                    }
                } else if (i11 == 0) {
                    return -1;
                }
                i9 = i11;
            }
        }
        if (i9 == 0) {
            return 0;
        }
        if (i10 != 0) {
            return i10;
        }
        while (aVar.f7048c > 0) {
            switch (aVar.a()) {
                case 14:
                case 15:
                    if (i9 == i11) {
                        return -1;
                    }
                    i11--;
                    break;
                case 16:
                case 17:
                    if (i9 == i11) {
                        return 1;
                    }
                    i11--;
                    break;
                case 18:
                    i11++;
                    break;
                default:
                    break;
            }
        }
        return 0;
    }

    public static int b(CharSequence charSequence) {
        a aVar = new a(charSequence);
        aVar.f7048c = aVar.f7047b;
        int i9 = 0;
        int i10 = 0;
        while (aVar.f7048c > 0) {
            byte bA = aVar.a();
            if (bA == 0) {
                if (i9 == 0) {
                    return -1;
                }
                if (i10 == 0) {
                    i10 = i9;
                }
            } else if (bA == 1 || bA == 2) {
                if (i9 == 0) {
                    return 1;
                }
                if (i10 == 0) {
                    i10 = i9;
                }
            } else if (bA != 9) {
                switch (bA) {
                    case 14:
                    case 15:
                        if (i10 == i9) {
                            return -1;
                        }
                        i9--;
                        break;
                    case 16:
                    case 17:
                        if (i10 == i9) {
                            return 1;
                        }
                        i9--;
                        break;
                    case 18:
                        i9++;
                        break;
                    default:
                        if (i10 == 0) {
                            i10 = i9;
                        }
                        break;
                }
            } else {
                continue;
            }
        }
        return 0;
    }

    public final SpannableStringBuilder c(CharSequence charSequence, g gVar) {
        String str;
        if (charSequence == null) {
            return null;
        }
        boolean zI = gVar.i(charSequence, charSequence.length());
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int i9 = this.f7055b & 2;
        String str2 = "";
        String str3 = f7051e;
        String str4 = f7050d;
        boolean z = this.f7054a;
        if (i9 != 0) {
            boolean zI2 = (zI ? i.f7065b : i.f7064a).i(charSequence, charSequence.length());
            if (z || !(zI2 || a(charSequence) == 1)) {
                str = (!z || (zI2 && a(charSequence) != -1)) ? "" : str3;
            } else {
                str = str4;
            }
            spannableStringBuilder.append((CharSequence) str);
        }
        if (zI != z) {
            spannableStringBuilder.append(zI ? (char) 8235 : (char) 8234);
            spannableStringBuilder.append(charSequence);
            spannableStringBuilder.append((char) 8236);
        } else {
            spannableStringBuilder.append(charSequence);
        }
        boolean zI3 = (zI ? i.f7065b : i.f7064a).i(charSequence, charSequence.length());
        if (!z && (zI3 || b(charSequence) == 1)) {
            str2 = str4;
        } else if (z && (!zI3 || b(charSequence) == -1)) {
            str2 = str3;
        }
        spannableStringBuilder.append((CharSequence) str2);
        return spannableStringBuilder;
    }
}
