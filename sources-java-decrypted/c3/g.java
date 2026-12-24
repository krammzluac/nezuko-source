package c3;

import android.text.InputFilter;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.util.SparseArray;
import android.widget.TextView;
import v1.s;

/* JADX INFO: loaded from: classes.dex */
public final class g extends s {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final TextView f2703t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final e f2704u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f2705v = true;

    public g(TextView textView) {
        this.f2703t = textView;
        this.f2704u = new e(textView);
    }

    @Override // v1.s
    public final InputFilter[] n(InputFilter[] inputFilterArr) {
        if (!this.f2705v) {
            SparseArray sparseArray = new SparseArray(1);
            for (int i9 = 0; i9 < inputFilterArr.length; i9++) {
                InputFilter inputFilter = inputFilterArr[i9];
                if (inputFilter instanceof e) {
                    sparseArray.put(i9, inputFilter);
                }
            }
            if (sparseArray.size() == 0) {
                return inputFilterArr;
            }
            int length = inputFilterArr.length;
            InputFilter[] inputFilterArr2 = new InputFilter[inputFilterArr.length - sparseArray.size()];
            int i10 = 0;
            for (int i11 = 0; i11 < length; i11++) {
                if (sparseArray.indexOfKey(i11) < 0) {
                    inputFilterArr2[i10] = inputFilterArr[i11];
                    i10++;
                }
            }
            return inputFilterArr2;
        }
        int length2 = inputFilterArr.length;
        int i12 = 0;
        while (true) {
            e eVar = this.f2704u;
            if (i12 >= length2) {
                InputFilter[] inputFilterArr3 = new InputFilter[inputFilterArr.length + 1];
                System.arraycopy(inputFilterArr, 0, inputFilterArr3, 0, length2);
                inputFilterArr3[length2] = eVar;
                return inputFilterArr3;
            }
            if (inputFilterArr[i12] == eVar) {
                return inputFilterArr;
            }
            i12++;
        }
    }

    @Override // v1.s
    public final boolean s() {
        return this.f2705v;
    }

    @Override // v1.s
    public final void t(boolean z) {
        if (z) {
            TextView textView = this.f2703t;
            textView.setTransformationMethod(v(textView.getTransformationMethod()));
        }
    }

    @Override // v1.s
    public final void u(boolean z) {
        this.f2705v = z;
        TextView textView = this.f2703t;
        textView.setTransformationMethod(v(textView.getTransformationMethod()));
        textView.setFilters(n(textView.getFilters()));
    }

    @Override // v1.s
    public final TransformationMethod v(TransformationMethod transformationMethod) {
        if (this.f2705v) {
            return ((transformationMethod instanceof j) || (transformationMethod instanceof PasswordTransformationMethod)) ? transformationMethod : new j(transformationMethod);
        }
        return transformationMethod instanceof j ? ((j) transformationMethod).f2711a : transformationMethod;
    }
}
