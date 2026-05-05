package lw;

import android.util.SparseIntArray;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: FrameMetricsCalculator.java */
/* JADX INFO: loaded from: classes4.dex */
public class f {

    /* JADX INFO: compiled from: FrameMetricsCalculator.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f48867a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f48868b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f48869c;

        public a(int i11, int i12, int i13) {
            this.f48867a = i11;
            this.f48868b = i12;
            this.f48869c = i13;
        }

        public a a(a aVar) {
            return new a(this.f48867a - aVar.d(), this.f48868b - aVar.c(), this.f48869c - aVar.b());
        }

        public int b() {
            return this.f48869c;
        }

        public int c() {
            return this.f48868b;
        }

        public int d() {
            return this.f48867a;
        }
    }

    @NonNull
    public static a a(SparseIntArray[] sparseIntArrayArr) {
        int i11;
        int i12;
        SparseIntArray sparseIntArray;
        int i13 = 0;
        if (sparseIntArrayArr == null || (sparseIntArray = sparseIntArrayArr[0]) == null) {
            i11 = 0;
            i12 = 0;
        } else {
            int i14 = 0;
            i11 = 0;
            i12 = 0;
            while (i13 < sparseIntArray.size()) {
                int iKeyAt = sparseIntArray.keyAt(i13);
                int iValueAt = sparseIntArray.valueAt(i13);
                i14 += iValueAt;
                if (iKeyAt > 700) {
                    i12 += iValueAt;
                }
                if (iKeyAt > 16) {
                    i11 += iValueAt;
                }
                i13++;
            }
            i13 = i14;
        }
        return new a(i13, i11, i12);
    }
}
