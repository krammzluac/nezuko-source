package l1;

import java.text.CharacterIterator;

/* JADX INFO: loaded from: classes.dex */
public final class c implements CharacterIterator {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final CharSequence f6255s;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int f6257u;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f6256t = 0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f6258v = 0;

    public c(CharSequence charSequence, int i9) {
        this.f6255s = charSequence;
        this.f6257u = i9;
    }

    @Override // java.text.CharacterIterator
    public final Object clone() {
        try {
            Object objClone = super.clone();
            v4.d.l(objClone, "{\n            @Suppress(…  super.clone()\n        }");
            return objClone;
        } catch (CloneNotSupportedException unused) {
            throw new InternalError();
        }
    }

    @Override // java.text.CharacterIterator
    public final char current() {
        int i9 = this.f6258v;
        if (i9 == this.f6257u) {
            return (char) 65535;
        }
        return this.f6255s.charAt(i9);
    }

    @Override // java.text.CharacterIterator
    public final char first() {
        this.f6258v = this.f6256t;
        return current();
    }

    @Override // java.text.CharacterIterator
    public final int getBeginIndex() {
        return this.f6256t;
    }

    @Override // java.text.CharacterIterator
    public final int getEndIndex() {
        return this.f6257u;
    }

    @Override // java.text.CharacterIterator
    public final int getIndex() {
        return this.f6258v;
    }

    @Override // java.text.CharacterIterator
    public final char last() {
        int i9 = this.f6256t;
        int i10 = this.f6257u;
        if (i9 == i10) {
            this.f6258v = i10;
            return (char) 65535;
        }
        int i11 = i10 - 1;
        this.f6258v = i11;
        return this.f6255s.charAt(i11);
    }

    @Override // java.text.CharacterIterator
    public final char next() {
        int i9 = this.f6258v + 1;
        this.f6258v = i9;
        int i10 = this.f6257u;
        if (i9 < i10) {
            return this.f6255s.charAt(i9);
        }
        this.f6258v = i10;
        return (char) 65535;
    }

    @Override // java.text.CharacterIterator
    public final char previous() {
        int i9 = this.f6258v;
        if (i9 <= this.f6256t) {
            return (char) 65535;
        }
        int i10 = i9 - 1;
        this.f6258v = i10;
        return this.f6255s.charAt(i10);
    }

    @Override // java.text.CharacterIterator
    public final char setIndex(int i9) {
        if (i9 > this.f6257u || this.f6256t > i9) {
            throw new IllegalArgumentException("invalid position");
        }
        this.f6258v = i9;
        return current();
    }
}
