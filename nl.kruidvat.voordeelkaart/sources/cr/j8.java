package cr;

import java.util.Arrays;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes4.dex */
class j8 extends k9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Object[] f22121a = new Object[4];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f22122b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f22123c;

    j8(int i11) {
    }

    private final void b(int i11) {
        Object[] objArr = this.f22121a;
        int length = objArr.length;
        if (length >= i11) {
            if (this.f22123c) {
                this.f22121a = (Object[]) objArr.clone();
                this.f22123c = false;
                return;
            }
            return;
        }
        int i12 = length + (length >> 1) + 1;
        if (i12 < i11) {
            int iHighestOneBit = Integer.highestOneBit(i11 - 1);
            i12 = iHighestOneBit + iHighestOneBit;
        }
        if (i12 < 0) {
            i12 = Integer.MAX_VALUE;
        }
        this.f22121a = Arrays.copyOf(objArr, i12);
        this.f22123c = false;
    }

    public final j8 a(Object obj) {
        obj.getClass();
        b(this.f22122b + 1);
        Object[] objArr = this.f22121a;
        int i11 = this.f22122b;
        this.f22122b = i11 + 1;
        objArr[i11] = obj;
        return this;
    }
}
