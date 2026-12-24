package p2;

/* JADX INFO: loaded from: classes.dex */
public final class e implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f7061a = new e();

    /* JADX WARN: Code duplicated, block: B:11:0x001e  */
    /* JADX WARN: Code duplicated, block: B:12:0x0020  */
    @Override // p2.f
    public final int a(CharSequence charSequence, int i9) {
        int i10 = 2;
        for (int i11 = 0; i11 < i9 && i10 == 2; i11++) {
            byte directionality = Character.getDirectionality(charSequence.charAt(i11));
            h hVar = i.f7064a;
            if (directionality == 0) {
                i10 = 1;
            } else if (directionality != 1 && directionality != 2) {
                switch (directionality) {
                    case 14:
                    case 15:
                        i10 = 1;
                        break;
                    case 16:
                    case 17:
                        i10 = 0;
                        break;
                    default:
                        i10 = 2;
                        break;
                }
            } else {
                i10 = 0;
            }
        }
        return i10;
    }
}
