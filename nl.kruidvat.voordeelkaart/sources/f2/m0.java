package f2;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: LongObjectMap.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0016\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u0011\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\n\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\n\u0010\u0006J\u000f\u0010\u000b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J \u0010\u0015\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001a\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0019\u001a\u00020\u0003H\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\u0007¢\u0006\u0004\b\u001c\u0010\fJ\u000f\u0010\u001d\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\u001d\u0010\fJ\u000f\u0010\u001e\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\u001e\u0010\fJ\u0017\u0010 \u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u0003H\u0000¢\u0006\u0004\b \u0010\u0006R\u0016\u0010\"\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010!¨\u0006#"}, d2 = {"Lf2/m0;", "V", "Lf2/w;", "", "initialCapacity", "<init>", "(I)V", "Ll30/j0;", "m", "capacity", "l", "k", "()V", "", "key", "i", "(J)I", "hash1", "j", "(I)I", "value", "q", "(JLjava/lang/Object;)V", "n", "(J)Ljava/lang/Object;", "index", "o", "(I)Ljava/lang/Object;", "g", "f", "h", "newCapacity", "p", "I", "growthLimit", "collection"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class m0<V> extends w<V> {

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private int growthLimit;

    public /* synthetic */ m0(int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? 6 : i11);
    }

    private final int i(long key) {
        int iHashCode = Long.hashCode(key) * (-862048943);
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
            long j11 = ((jArr[i17 + 1] << (64 - i18)) & ((-i18) >> 63)) | (jArr[i17] >>> i18);
            long j12 = i13;
            int i19 = i16;
            long j13 = j11 ^ (j12 * 72340172838076673L);
            for (long j14 = (~j13) & (j13 - 72340172838076673L) & (-9187201950435737472L); j14 != 0; j14 &= j14 - 1) {
                int iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j14) >> 3) + i15) & i14;
                if (this.keys[iNumberOfTrailingZeros] == key) {
                    return iNumberOfTrailingZeros;
                }
            }
            if ((((~j11) << 6) & j11 & (-9187201950435737472L)) != 0) {
                int iJ = j(i12);
                if (this.growthLimit == 0 && ((this.metadata[iJ >> 3] >> ((iJ & 7) << 3)) & 255) != 254) {
                    f();
                    iJ = j(i12);
                }
                this._size++;
                int i21 = this.growthLimit;
                long[] jArr2 = this.metadata;
                int i22 = iJ >> 3;
                long j15 = jArr2[i22];
                int i23 = (iJ & 7) << 3;
                this.growthLimit = i21 - (((j15 >> i23) & 255) == 128 ? 1 : 0);
                int i24 = this._capacity;
                long j16 = ((~(255 << i23)) & j15) | (j12 << i23);
                jArr2[i22] = j16;
                jArr2[(((iJ - 7) & i24) + (i24 & 7)) >> 3] = j16;
                return iJ;
            }
            i16 = i19 + 8;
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
        this.keys = new long[iMax];
        this.values = new Object[iMax];
    }

    public final void f() {
        if (this._capacity <= 8 || Long.compare(l30.e0.b(l30.e0.b(this._size) * 32) ^ Long.MIN_VALUE, l30.e0.b(l30.e0.b(this._capacity) * 25) ^ Long.MIN_VALUE) > 0) {
            p(g1.d(this._capacity));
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
        long[] jArr2 = this.keys;
        Object[] objArr = this.values;
        int i12 = (i11 + 7) >> 3;
        char c11 = 0;
        for (int i13 = 0; i13 < i12; i13++) {
            long j12 = jArr[i13] & (-9187201950435737472L);
            jArr[i13] = (-72340172838076674L) & ((~j12) + (j12 >>> 7));
        }
        int iQ0 = kotlin.collections.n.q0(jArr);
        int i14 = iQ0 - 1;
        long j13 = 72057594037927935L;
        jArr[i14] = (jArr[i14] & 72057594037927935L) | (-72057594037927936L);
        jArr[iQ0] = jArr[0];
        int i15 = 0;
        while (i15 != i11) {
            int i16 = i15 >> 3;
            int i17 = (i15 & 7) << 3;
            long j14 = (jArr[i16] >> i17) & 255;
            if (j14 != 128 && j14 == 254) {
                int iHashCode = Long.hashCode(jArr2[i15]) * (-862048943);
                int i18 = iHashCode ^ (iHashCode << 16);
                int i19 = i18 >>> 7;
                int iJ = j(i19);
                int i21 = i19 & i11;
                char c12 = c11;
                if (((iJ - i21) & i11) / 8 == ((i15 - i21) & i11) / 8) {
                    jArr[i16] = (((long) (i18 & 127)) << i17) | ((~(255 << i17)) & jArr[i16]);
                    jArr[kotlin.collections.n.q0(jArr)] = (jArr[c12] & j13) | Long.MIN_VALUE;
                    i15++;
                    c11 = c12;
                } else {
                    int i22 = iJ >> 3;
                    long j15 = jArr[i22];
                    int i23 = (iJ & 7) << 3;
                    if (((j15 >> i23) & 255) == 128) {
                        j11 = j13;
                        jArr[i22] = (((long) (i18 & 127)) << i23) | (j15 & (~(255 << i23)));
                        jArr[i16] = (jArr[i16] & (~(255 << i17))) | (128 << i17);
                        jArr2[iJ] = jArr2[i15];
                        jArr2[i15] = 0;
                        objArr[iJ] = objArr[i15];
                        objArr[i15] = null;
                    } else {
                        j11 = j13;
                        jArr[i22] = (((long) (i18 & 127)) << i23) | (j15 & (~(255 << i23)));
                        long j16 = jArr2[iJ];
                        jArr2[iJ] = jArr2[i15];
                        jArr2[i15] = j16;
                        Object obj = objArr[iJ];
                        objArr[iJ] = objArr[i15];
                        objArr[i15] = obj;
                        i15--;
                    }
                    jArr[kotlin.collections.n.q0(jArr)] = (jArr[c12] & j11) | Long.MIN_VALUE;
                    i15++;
                    c11 = c12;
                    j13 = j11;
                }
            } else {
                i15++;
            }
        }
        k();
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0063, code lost:
    
        if (((r4 & ((~r4) << 6)) & (-9187201950435737472L)) == 0) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0065, code lost:
    
        r10 = -1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final V n(long r15) {
        /*
            r14 = this;
            int r0 = java.lang.Long.hashCode(r15)
            r1 = -862048943(0xffffffffcc9e2d51, float:-8.293031E7)
            int r0 = r0 * r1
            int r1 = r0 << 16
            r0 = r0 ^ r1
            r1 = r0 & 127(0x7f, float:1.78E-43)
            int r2 = r14._capacity
            int r0 = r0 >>> 7
            r0 = r0 & r2
            r3 = 0
        L13:
            long[] r4 = r14.metadata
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
            if (r12 == 0) goto L5c
            int r10 = java.lang.Long.numberOfTrailingZeros(r6)
            int r10 = r10 >> 3
            int r10 = r10 + r0
            r10 = r10 & r2
            long[] r11 = r14.keys
            r12 = r11[r10]
            int r11 = (r12 > r15 ? 1 : (r12 == r15 ? 0 : -1))
            if (r11 != 0) goto L56
            goto L66
        L56:
            r10 = 1
            long r10 = r6 - r10
            long r6 = r6 & r10
            goto L3f
        L5c:
            long r6 = ~r4
            r12 = 6
            long r6 = r6 << r12
            long r4 = r4 & r6
            long r4 = r4 & r8
            int r4 = (r4 > r10 ? 1 : (r4 == r10 ? 0 : -1))
            if (r4 == 0) goto L6f
            r10 = -1
        L66:
            if (r10 < 0) goto L6d
            java.lang.Object r0 = r14.o(r10)
            return r0
        L6d:
            r0 = 0
            return r0
        L6f:
            int r3 = r3 + 8
            int r0 = r0 + r3
            r0 = r0 & r2
            goto L13
        */
        throw new UnsupportedOperationException("Method not decompiled: f2.m0.n(long):java.lang.Object");
    }

    public final V o(int index) {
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

    public final void p(int newCapacity) {
        long[] jArr;
        m0<V> m0Var = this;
        long[] jArr2 = m0Var.metadata;
        long[] jArr3 = m0Var.keys;
        Object[] objArr = m0Var.values;
        int i11 = m0Var._capacity;
        m(newCapacity);
        long[] jArr4 = m0Var.metadata;
        long[] jArr5 = m0Var.keys;
        Object[] objArr2 = m0Var.values;
        int i12 = m0Var._capacity;
        int i13 = 0;
        while (i13 < i11) {
            if (((jArr2[i13 >> 3] >> ((i13 & 7) << 3)) & 255) < 128) {
                long j11 = jArr3[i13];
                int iHashCode = Long.hashCode(j11) * (-862048943);
                int i14 = iHashCode ^ (iHashCode << 16);
                int iJ = m0Var.j(i14 >>> 7);
                long j12 = i14 & 127;
                int i15 = iJ >> 3;
                int i16 = (iJ & 7) << 3;
                jArr = jArr2;
                long j13 = (jArr4[i15] & (~(255 << i16))) | (j12 << i16);
                jArr4[i15] = j13;
                jArr4[(((iJ - 7) & i12) + (i12 & 7)) >> 3] = j13;
                jArr5[iJ] = j11;
                objArr2[iJ] = objArr[i13];
            } else {
                jArr = jArr2;
            }
            i13++;
            m0Var = this;
            jArr2 = jArr;
        }
    }

    public final void q(long key, V value) {
        int i11 = i(key);
        this.keys[i11] = key;
        this.values[i11] = value;
    }

    public m0(int i11) {
        super(null);
        if (!(i11 >= 0)) {
            g2.d.a("Capacity must be a positive value.");
        }
        m(g1.f(i11));
    }
}
