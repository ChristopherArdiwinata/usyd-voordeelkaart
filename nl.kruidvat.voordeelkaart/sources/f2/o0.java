package f2;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ObjectFloatMap.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0007\n\u0002\b\f\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u0011\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\n\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\n\u0010\u0006J\u000f\u0010\u000b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\u00032\u0006\u0010\r\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J \u0010\u0015\u001a\u00020\u00072\u0006\u0010\r\u001a\u00028\u00002\u0006\u0010\u0014\u001a\u00020\u0013H\u0086\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0003H\u0001¢\u0006\u0004\b\u0018\u0010\u0006J\u000f\u0010\u0019\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\u0019\u0010\fJ\u000f\u0010\u001a\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\u001a\u0010\fJ\u0017\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u001c\u0010\u0006R\u0016\u0010\u001e\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001d¨\u0006\u001f"}, d2 = {"Lf2/o0;", "K", "Lf2/w0;", "", "initialCapacity", "<init>", "(I)V", "Ll30/j0;", "k", "capacity", "j", "i", "()V", "key", "h", "(Ljava/lang/Object;)I", "hash1", "g", "(I)I", "", "value", "n", "(Ljava/lang/Object;F)V", "index", "l", "e", "f", "newCapacity", "m", "I", "growthLimit", "collection"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class o0<K> extends w0<K> {

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private int growthLimit;

    public o0() {
        this(0, 1, null);
    }

    private final int g(int hash1) {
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

    private final int h(K key) {
        int iHashCode = (key != null ? key.hashCode() : 0) * (-862048943);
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
            int i19 = i13;
            long j13 = j11 ^ (j12 * 72340172838076673L);
            for (long j14 = (~j13) & (j13 - 72340172838076673L) & (-9187201950435737472L); j14 != 0; j14 &= j14 - 1) {
                int iNumberOfTrailingZeros = (i15 + (Long.numberOfTrailingZeros(j14) >> 3)) & i14;
                if (kotlin.jvm.internal.s.e(this.keys[iNumberOfTrailingZeros], key)) {
                    return iNumberOfTrailingZeros;
                }
            }
            if ((((~j11) << 6) & j11 & (-9187201950435737472L)) != 0) {
                int iG = g(i12);
                if (this.growthLimit == 0 && ((this.metadata[iG >> 3] >> ((iG & 7) << 3)) & 255) != 254) {
                    e();
                    iG = g(i12);
                }
                this._size++;
                int i21 = this.growthLimit;
                long[] jArr2 = this.metadata;
                int i22 = iG >> 3;
                long j15 = jArr2[i22];
                int i23 = (iG & 7) << 3;
                this.growthLimit = i21 - (((j15 >> i23) & 255) == 128 ? 1 : 0);
                int i24 = this._capacity;
                long j16 = ((~(255 << i23)) & j15) | (j12 << i23);
                jArr2[i22] = j16;
                jArr2[(((iG - 7) & i24) + (i24 & 7)) >> 3] = j16;
                return ~iG;
            }
            i16 += 8;
            i15 = (i15 + i16) & i14;
            i13 = i19;
        }
    }

    private final void i() {
        this.growthLimit = g1.b(get_capacity()) - this._size;
    }

    private final void j(int capacity) {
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
        i();
    }

    private final void k(int initialCapacity) {
        int iMax = initialCapacity > 0 ? Math.max(7, g1.e(initialCapacity)) : 0;
        this._capacity = iMax;
        j(iMax);
        this.keys = new Object[iMax];
        this.values = new float[iMax];
    }

    public final void e() {
        if (this._capacity <= 8 || Long.compare(l30.e0.b(l30.e0.b(this._size) * 32) ^ Long.MIN_VALUE, l30.e0.b(l30.e0.b(this._capacity) * 25) ^ Long.MIN_VALUE) > 0) {
            m(g1.d(this._capacity));
        } else {
            f();
        }
    }

    public final void f() {
        long j11;
        long[] jArr = this.metadata;
        int i11 = this._capacity;
        Object[] objArr = this.keys;
        float[] fArr = this.values;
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
                Object obj = objArr[i16];
                int iHashCode = (obj != null ? obj.hashCode() : i13) * (-862048943);
                int i19 = iHashCode ^ (iHashCode << 16);
                int i21 = i19 >>> 7;
                int iG = g(i21);
                int i22 = i21 & i11;
                int i23 = i13;
                if (((iG - i22) & i11) / 8 == ((i16 - i22) & i11) / 8) {
                    jArr[i17] = (((long) (i19 & 127)) << i18) | ((~(255 << i18)) & jArr[i17]);
                    jArr[kotlin.collections.n.q0(jArr)] = (jArr[i23] & j13) | Long.MIN_VALUE;
                    i16++;
                    i13 = i23;
                } else {
                    int i24 = iG >> 3;
                    long j15 = jArr[i24];
                    int i25 = (iG & 7) << 3;
                    if (((j15 >> i25) & 255) == 128) {
                        j11 = j13;
                        jArr[i24] = (((long) (i19 & 127)) << i25) | (j15 & (~(255 << i25)));
                        jArr[i17] = (jArr[i17] & (~(255 << i18))) | (128 << i18);
                        objArr[iG] = objArr[i16];
                        objArr[i16] = null;
                        fArr[iG] = fArr[i16];
                        fArr[i16] = 0.0f;
                    } else {
                        j11 = j13;
                        jArr[i24] = (((long) (i19 & 127)) << i25) | (j15 & (~(255 << i25)));
                        Object obj2 = objArr[iG];
                        objArr[iG] = objArr[i16];
                        objArr[i16] = obj2;
                        float f11 = fArr[iG];
                        fArr[iG] = fArr[i16];
                        fArr[i16] = f11;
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
        i();
    }

    public final void l(int index) {
        this._size--;
        long[] jArr = this.metadata;
        int i11 = this._capacity;
        int i12 = index >> 3;
        int i13 = (index & 7) << 3;
        long j11 = (jArr[i12] & (~(255 << i13))) | (254 << i13);
        jArr[i12] = j11;
        jArr[(((index - 7) & i11) + (i11 & 7)) >> 3] = j11;
        this.keys[index] = null;
    }

    public final void m(int newCapacity) {
        int i11;
        long[] jArr = this.metadata;
        Object[] objArr = this.keys;
        float[] fArr = this.values;
        int i12 = this._capacity;
        k(newCapacity);
        long[] jArr2 = this.metadata;
        Object[] objArr2 = this.keys;
        float[] fArr2 = this.values;
        int i13 = this._capacity;
        int i14 = 0;
        while (i14 < i12) {
            if (((jArr[i14 >> 3] >> ((i14 & 7) << 3)) & 255) < 128) {
                Object obj = objArr[i14];
                int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
                int i15 = iHashCode ^ (iHashCode << 16);
                int iG = g(i15 >>> 7);
                i11 = i14;
                long j11 = i15 & 127;
                int i16 = iG >> 3;
                int i17 = (iG & 7) << 3;
                long j12 = (j11 << i17) | (jArr2[i16] & (~(255 << i17)));
                jArr2[i16] = j12;
                jArr2[(((iG - 7) & i13) + (i13 & 7)) >> 3] = j12;
                objArr2[iG] = obj;
                fArr2[iG] = fArr[i11];
            } else {
                i11 = i14;
            }
            i14 = i11 + 1;
        }
    }

    public final void n(K key, float value) {
        int iH = h(key);
        if (iH < 0) {
            iH = ~iH;
        }
        this.keys[iH] = key;
        this.values[iH] = value;
    }

    public /* synthetic */ o0(int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? 6 : i11);
    }

    public o0(int i11) {
        super(null);
        if (!(i11 >= 0)) {
            g2.d.a("Capacity must be a positive value.");
        }
        k(g1.f(i11));
    }
}
