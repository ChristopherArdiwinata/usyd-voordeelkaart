package f2;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: IntObjectMap.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001b\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u0011\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\n\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\n\u0010\u0006J\u000f\u0010\u000b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0011\u0010\u000fJ \u0010\u0013\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0015\u001a\u0004\u0018\u00018\u00002\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00028\u0000¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u0004\u0018\u00018\u00002\u0006\u0010\r\u001a\u00020\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001a\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0019\u001a\u00020\u0003H\u0001¢\u0006\u0004\b\u001a\u0010\u0018J\r\u0010\u001b\u001a\u00020\u0007¢\u0006\u0004\b\u001b\u0010\fJ\u000f\u0010\u001c\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\u001c\u0010\fJ\u000f\u0010\u001d\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\u001d\u0010\fJ\u0017\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u001f\u0010\u0006R\u0016\u0010!\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010 ¨\u0006\""}, d2 = {"Lf2/j0;", "V", "Lf2/q;", "", "initialCapacity", "<init>", "(I)V", "Ll30/j0;", "m", "capacity", "l", "k", "()V", "key", "i", "(I)I", "hash1", "j", "value", "r", "(ILjava/lang/Object;)V", "n", "(ILjava/lang/Object;)Ljava/lang/Object;", "o", "(I)Ljava/lang/Object;", "index", "p", "g", "f", "h", "newCapacity", "q", "I", "growthLimit", "collection"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class j0<V> extends q<V> {

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private int growthLimit;

    public /* synthetic */ j0(int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? 6 : i11);
    }

    private final int i(int key) {
        int iHashCode = Integer.hashCode(key) * (-862048943);
        int i11 = iHashCode ^ (iHashCode << 16);
        int i12 = i11 >>> 7;
        int i13 = i11 & 127;
        int i14 = this._capacity;
        int i15 = i12 & i14;
        int i16 = 0;
        while (true) {
            long[] jArr = this.metadata;
            int i17 = i15 >> 3;
            int i18 = (i15 & 7) << 3;
            int i19 = 1;
            long j11 = ((jArr[i17 + 1] << (64 - i18)) & ((-i18) >> 63)) | (jArr[i17] >>> i18);
            long j12 = i13;
            int i21 = i16;
            long j13 = j11 ^ (j12 * 72340172838076673L);
            long j14 = (~j13) & (j13 - 72340172838076673L) & (-9187201950435737472L);
            while (j14 != 0) {
                int iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j14) >> 3) + i15) & i14;
                int i22 = i19;
                if (this.keys[iNumberOfTrailingZeros] == key) {
                    return iNumberOfTrailingZeros;
                }
                j14 &= j14 - 1;
                i19 = i22;
            }
            int i23 = i19;
            if ((((~j11) << 6) & j11 & (-9187201950435737472L)) != 0) {
                int iJ = j(i12);
                if (this.growthLimit == 0 && ((this.metadata[iJ >> 3] >> ((iJ & 7) << 3)) & 255) != 254) {
                    f();
                    iJ = j(i12);
                }
                this._size++;
                int i24 = this.growthLimit;
                long[] jArr2 = this.metadata;
                int i25 = iJ >> 3;
                long j15 = jArr2[i25];
                int i26 = (iJ & 7) << 3;
                this.growthLimit = i24 - (((j15 >> i26) & 255) == 128 ? i23 : 0);
                int i27 = this._capacity;
                long j16 = ((~(255 << i26)) & j15) | (j12 << i26);
                jArr2[i25] = j16;
                jArr2[(((iJ - 7) & i27) + (i27 & 7)) >> 3] = j16;
                return iJ;
            }
            i16 = i21 + 8;
            i15 = (i15 + i16) & i14;
        }
    }

    private final int j(int hash1) {
        int i11 = this._capacity;
        int i12 = hash1 & i11;
        int i13 = 0;
        while (true) {
            long[] jArr = this.metadata;
            int i14 = i12 >> 3;
            int i15 = (i12 & 7) << 3;
            long j11 = ((jArr[i14 + 1] << (64 - i15)) & ((-i15) >> 63)) | (jArr[i14] >>> i15);
            long j12 = j11 & ((~j11) << 7) & (-9187201950435737472L);
            if (j12 != 0) {
                return (i12 + (Long.numberOfTrailingZeros(j12) >> 3)) & i11;
            }
            i13 += 8;
            i12 = (i12 + i13) & i11;
        }
    }

    private final void k() {
        this.growthLimit = g1.b(get_capacity()) - this._size;
    }

    private final void l(int capacity) {
        long[] jArr;
        if (capacity == 0) {
            jArr = g1.f26951a;
        } else {
            long[] jArr2 = new long[((capacity + 15) & (-8)) >> 3];
            kotlin.collections.n.B(jArr2, -9187201950435737472L, 0, 0, 6, null);
            jArr = jArr2;
        }
        this.metadata = jArr;
        int i11 = capacity >> 3;
        long j11 = 255 << ((capacity & 7) << 3);
        jArr[i11] = (jArr[i11] & (~j11)) | j11;
        k();
    }

    private final void m(int initialCapacity) {
        int iMax = initialCapacity > 0 ? Math.max(7, g1.e(initialCapacity)) : 0;
        this._capacity = iMax;
        l(iMax);
        this.keys = new int[iMax];
        this.values = new Object[iMax];
    }

    public final void f() {
        if (this._capacity <= 8 || Long.compare(l30.e0.b(l30.e0.b(this._size) * 32) ^ Long.MIN_VALUE, l30.e0.b(l30.e0.b(this._capacity) * 25) ^ Long.MIN_VALUE) > 0) {
            q(g1.d(this._capacity));
        } else {
            h();
        }
    }

    public final void g() {
        this._size = 0;
        long[] jArr = this.metadata;
        if (jArr != g1.f26951a) {
            kotlin.collections.n.B(jArr, -9187201950435737472L, 0, 0, 6, null);
            long[] jArr2 = this.metadata;
            int i11 = this._capacity;
            int i12 = i11 >> 3;
            long j11 = 255 << ((i11 & 7) << 3);
            jArr2[i12] = (jArr2[i12] & (~j11)) | j11;
        }
        kotlin.collections.n.y(this.values, null, 0, this._capacity);
        k();
    }

    public final void h() {
        long j11;
        long[] jArr = this.metadata;
        int i11 = this._capacity;
        int[] iArr = this.keys;
        Object[] objArr = this.values;
        int i12 = (i11 + 7) >> 3;
        int i13 = 0;
        for (int i14 = 0; i14 < i12; i14++) {
            long j12 = jArr[i14] & (-9187201950435737472L);
            jArr[i14] = (-72340172838076674L) & ((~j12) + (j12 >>> 7));
        }
        int iQ0 = kotlin.collections.n.q0(jArr);
        int i15 = iQ0 - 1;
        long j13 = 72057594037927935L;
        jArr[i15] = (jArr[i15] & 72057594037927935L) | (-72057594037927936L);
        jArr[iQ0] = jArr[0];
        int i16 = 0;
        while (i16 != i11) {
            int i17 = i16 >> 3;
            int i18 = (i16 & 7) << 3;
            long j14 = (jArr[i17] >> i18) & 255;
            if (j14 != 128 && j14 == 254) {
                int iHashCode = Integer.hashCode(iArr[i16]) * (-862048943);
                int i19 = iHashCode ^ (iHashCode << 16);
                int i21 = i19 >>> 7;
                int iJ = j(i21);
                int i22 = i21 & i11;
                int i23 = i13;
                if (((iJ - i22) & i11) / 8 == ((i16 - i22) & i11) / 8) {
                    jArr[i17] = (((long) (i19 & 127)) << i18) | ((~(255 << i18)) & jArr[i17]);
                    jArr[kotlin.collections.n.q0(jArr)] = (jArr[i23] & j13) | Long.MIN_VALUE;
                    i16++;
                    i13 = i23;
                } else {
                    int i24 = iJ >> 3;
                    long j15 = jArr[i24];
                    int i25 = (iJ & 7) << 3;
                    if (((j15 >> i25) & 255) == 128) {
                        j11 = j13;
                        jArr[i24] = (((long) (i19 & 127)) << i25) | (j15 & (~(255 << i25)));
                        jArr[i17] = (jArr[i17] & (~(255 << i18))) | (128 << i18);
                        iArr[iJ] = iArr[i16];
                        iArr[i16] = i23;
                        objArr[iJ] = objArr[i16];
                        objArr[i16] = null;
                    } else {
                        j11 = j13;
                        jArr[i24] = (((long) (i19 & 127)) << i25) | (j15 & (~(255 << i25)));
                        int i26 = iArr[iJ];
                        iArr[iJ] = iArr[i16];
                        iArr[i16] = i26;
                        Object obj = objArr[iJ];
                        objArr[iJ] = objArr[i16];
                        objArr[i16] = obj;
                        i16--;
                    }
                    jArr[kotlin.collections.n.q0(jArr)] = (jArr[i23] & j11) | Long.MIN_VALUE;
                    i16++;
                    i13 = i23;
                    j13 = j11;
                }
            } else {
                i16++;
            }
        }
        k();
    }

    public final V n(int key, V value) {
        int i11 = i(key);
        Object[] objArr = this.values;
        V v11 = (V) objArr[i11];
        this.keys[i11] = key;
        objArr[i11] = value;
        return v11;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0061, code lost:
    
        if (((r4 & ((~r4) << 6)) & (-9187201950435737472L)) == 0) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0063, code lost:
    
        r10 = -1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final V o(int r14) {
        /*
            r13 = this;
            int r0 = java.lang.Integer.hashCode(r14)
            r1 = -862048943(0xffffffffcc9e2d51, float:-8.293031E7)
            int r0 = r0 * r1
            int r1 = r0 << 16
            r0 = r0 ^ r1
            r1 = r0 & 127(0x7f, float:1.78E-43)
            int r2 = r13._capacity
            int r0 = r0 >>> 7
            r0 = r0 & r2
            r3 = 0
        L13:
            long[] r4 = r13.metadata
            int r5 = r0 >> 3
            r6 = r0 & 7
            int r6 = r6 << 3
            r7 = r4[r5]
            long r7 = r7 >>> r6
            int r5 = r5 + 1
            r9 = r4[r5]
            int r4 = 64 - r6
            long r4 = r9 << r4
            long r9 = (long) r6
            long r9 = -r9
            r6 = 63
            long r9 = r9 >> r6
            long r4 = r4 & r9
            long r4 = r4 | r7
            long r6 = (long) r1
            r8 = 72340172838076673(0x101010101010101, double:7.748604185489348E-304)
            long r6 = r6 * r8
            long r6 = r6 ^ r4
            long r8 = r6 - r8
            long r6 = ~r6
            long r6 = r6 & r8
            r8 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r6 = r6 & r8
        L3f:
            r10 = 0
            int r12 = (r6 > r10 ? 1 : (r6 == r10 ? 0 : -1))
            if (r12 == 0) goto L5a
            int r10 = java.lang.Long.numberOfTrailingZeros(r6)
            int r10 = r10 >> 3
            int r10 = r10 + r0
            r10 = r10 & r2
            int[] r11 = r13.keys
            r11 = r11[r10]
            if (r11 != r14) goto L54
            goto L64
        L54:
            r10 = 1
            long r10 = r6 - r10
            long r6 = r6 & r10
            goto L3f
        L5a:
            long r6 = ~r4
            r12 = 6
            long r6 = r6 << r12
            long r4 = r4 & r6
            long r4 = r4 & r8
            int r4 = (r4 > r10 ? 1 : (r4 == r10 ? 0 : -1))
            if (r4 == 0) goto L6d
            r10 = -1
        L64:
            if (r10 < 0) goto L6b
            java.lang.Object r14 = r13.p(r10)
            return r14
        L6b:
            r14 = 0
            return r14
        L6d:
            int r3 = r3 + 8
            int r0 = r0 + r3
            r0 = r0 & r2
            goto L13
        */
        throw new UnsupportedOperationException("Method not decompiled: f2.j0.o(int):java.lang.Object");
    }

    public final V p(int index) {
        this._size--;
        long[] jArr = this.metadata;
        int i11 = this._capacity;
        int i12 = index >> 3;
        int i13 = (index & 7) << 3;
        long j11 = (jArr[i12] & (~(255 << i13))) | (254 << i13);
        jArr[i12] = j11;
        jArr[(((index - 7) & i11) + (i11 & 7)) >> 3] = j11;
        Object[] objArr = this.values;
        V v11 = (V) objArr[index];
        objArr[index] = null;
        return v11;
    }

    public final void q(int newCapacity) {
        long[] jArr;
        j0<V> j0Var = this;
        long[] jArr2 = j0Var.metadata;
        int[] iArr = j0Var.keys;
        Object[] objArr = j0Var.values;
        int i11 = j0Var._capacity;
        m(newCapacity);
        long[] jArr3 = j0Var.metadata;
        int[] iArr2 = j0Var.keys;
        Object[] objArr2 = j0Var.values;
        int i12 = j0Var._capacity;
        int i13 = 0;
        while (i13 < i11) {
            if (((jArr2[i13 >> 3] >> ((i13 & 7) << 3)) & 255) < 128) {
                int i14 = iArr[i13];
                int iHashCode = Integer.hashCode(i14) * (-862048943);
                int i15 = iHashCode ^ (iHashCode << 16);
                int iJ = j0Var.j(i15 >>> 7);
                long j11 = i15 & 127;
                int i16 = iJ >> 3;
                int i17 = (iJ & 7) << 3;
                jArr = jArr2;
                long j12 = (jArr3[i16] & (~(255 << i17))) | (j11 << i17);
                jArr3[i16] = j12;
                jArr3[(((iJ - 7) & i12) + (i12 & 7)) >> 3] = j12;
                iArr2[iJ] = i14;
                objArr2[iJ] = objArr[i13];
            } else {
                jArr = jArr2;
            }
            i13++;
            j0Var = this;
            jArr2 = jArr;
        }
    }

    public final void r(int key, V value) {
        int i11 = i(key);
        this.keys[i11] = key;
        this.values[i11] = value;
    }

    public j0(int i11) {
        super(null);
        if (!(i11 >= 0)) {
            g2.d.a("Capacity must be a positive value.");
        }
        m(g1.f(i11));
    }
}
