package z7;

import android.text.InputFilter;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.util.SparseArray;
import android.widget.TextView;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: EmojiTextViewHelper.java */
/* JADX INFO: loaded from: classes3.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f92009a;

    /* JADX INFO: compiled from: EmojiTextViewHelper.java */
    private static class a extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final TextView f92010a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final d f92011b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f92012c = true;

        a(TextView textView) {
            this.f92010a = textView;
            this.f92011b = new d(textView);
        }

        @NonNull
        private InputFilter[] f(@NonNull InputFilter[] inputFilterArr) {
            int length = inputFilterArr.length;
            for (InputFilter inputFilter : inputFilterArr) {
                if (inputFilter == this.f92011b) {
                    return inputFilterArr;
                }
            }
            InputFilter[] inputFilterArr2 = new InputFilter[inputFilterArr.length + 1];
            System.arraycopy(inputFilterArr, 0, inputFilterArr2, 0, length);
            inputFilterArr2[length] = this.f92011b;
            return inputFilterArr2;
        }

        private SparseArray<InputFilter> g(@NonNull InputFilter[] inputFilterArr) {
            SparseArray<InputFilter> sparseArray = new SparseArray<>(1);
            for (int i11 = 0; i11 < inputFilterArr.length; i11++) {
                InputFilter inputFilter = inputFilterArr[i11];
                if (inputFilter instanceof d) {
                    sparseArray.put(i11, inputFilter);
                }
            }
            return sparseArray;
        }

        @NonNull
        private InputFilter[] h(@NonNull InputFilter[] inputFilterArr) {
            SparseArray<InputFilter> sparseArrayG = g(inputFilterArr);
            if (sparseArrayG.size() == 0) {
                return inputFilterArr;
            }
            int length = inputFilterArr.length;
            InputFilter[] inputFilterArr2 = new InputFilter[inputFilterArr.length - sparseArrayG.size()];
            int i11 = 0;
            for (int i12 = 0; i12 < length; i12++) {
                if (sparseArrayG.indexOfKey(i12) < 0) {
                    inputFilterArr2[i11] = inputFilterArr[i12];
                    i11++;
                }
            }
            return inputFilterArr2;
        }

        private TransformationMethod j(TransformationMethod transformationMethod) {
            return transformationMethod instanceof h ? ((h) transformationMethod).a() : transformationMethod;
        }

        private void k() {
            this.f92010a.setFilters(a(this.f92010a.getFilters()));
        }

        @NonNull
        private TransformationMethod m(TransformationMethod transformationMethod) {
            return ((transformationMethod instanceof h) || (transformationMethod instanceof PasswordTransformationMethod)) ? transformationMethod : new h(transformationMethod);
        }

        @Override // z7.f.b
        @NonNull
        InputFilter[] a(@NonNull InputFilter[] inputFilterArr) {
            return !this.f92012c ? h(inputFilterArr) : f(inputFilterArr);
        }

        @Override // z7.f.b
        public boolean b() {
            return this.f92012c;
        }

        @Override // z7.f.b
        void c(boolean z11) {
            if (z11) {
                l();
            }
        }

        @Override // z7.f.b
        void d(boolean z11) {
            this.f92012c = z11;
            l();
            k();
        }

        @Override // z7.f.b
        TransformationMethod e(TransformationMethod transformationMethod) {
            return this.f92012c ? m(transformationMethod) : j(transformationMethod);
        }

        void i(boolean z11) {
            this.f92012c = z11;
        }

        void l() {
            this.f92010a.setTransformationMethod(e(this.f92010a.getTransformationMethod()));
        }
    }

    /* JADX INFO: compiled from: EmojiTextViewHelper.java */
    static class b {
        b() {
        }

        @NonNull
        InputFilter[] a(@NonNull InputFilter[] inputFilterArr) {
            throw null;
        }

        public boolean b() {
            throw null;
        }

        void c(boolean z11) {
            throw null;
        }

        void d(boolean z11) {
            throw null;
        }

        TransformationMethod e(TransformationMethod transformationMethod) {
            throw null;
        }
    }

    /* JADX INFO: compiled from: EmojiTextViewHelper.java */
    private static class c extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final a f92013a;

        c(TextView textView) {
            this.f92013a = new a(textView);
        }

        private boolean f() {
            return !androidx.emoji2.text.e.k();
        }

        @Override // z7.f.b
        @NonNull
        InputFilter[] a(@NonNull InputFilter[] inputFilterArr) {
            return f() ? inputFilterArr : this.f92013a.a(inputFilterArr);
        }

        @Override // z7.f.b
        public boolean b() {
            return this.f92013a.b();
        }

        @Override // z7.f.b
        void c(boolean z11) {
            if (f()) {
                return;
            }
            this.f92013a.c(z11);
        }

        @Override // z7.f.b
        void d(boolean z11) {
            if (f()) {
                this.f92013a.i(z11);
            } else {
                this.f92013a.d(z11);
            }
        }

        @Override // z7.f.b
        TransformationMethod e(TransformationMethod transformationMethod) {
            return f() ? transformationMethod : this.f92013a.e(transformationMethod);
        }
    }

    public f(@NonNull TextView textView, boolean z11) {
        n7.g.h(textView, "textView cannot be null");
        if (z11) {
            this.f92009a = new a(textView);
        } else {
            this.f92009a = new c(textView);
        }
    }

    @NonNull
    public InputFilter[] a(@NonNull InputFilter[] inputFilterArr) {
        return this.f92009a.a(inputFilterArr);
    }

    public boolean b() {
        return this.f92009a.b();
    }

    public void c(boolean z11) {
        this.f92009a.c(z11);
    }

    public void d(boolean z11) {
        this.f92009a.d(z11);
    }

    public TransformationMethod e(TransformationMethod transformationMethod) {
        return this.f92009a.e(transformationMethod);
    }
}
