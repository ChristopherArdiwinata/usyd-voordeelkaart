package androidx.compose.runtime.snapshots;

import com.adyen.threeds2.R;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import l30.j0;
import z30.p;

/* JADX INFO: compiled from: SnapshotIdSet.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0016\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010(\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\n\b\u0001\u0018\u0000 '2\f\u0012\b\u0012\u00060\u0002j\u0002`\u00030\u0001:\u0001!B5\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\n\u0010\u0006\u001a\u00060\u0002j\u0002`\u0003\u0012\u000e\u0010\t\u001a\n\u0018\u00010\u0007j\u0004\u0018\u0001`\b¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000e\u001a\u00020\r2\n\u0010\f\u001a\u00060\u0002j\u0002`\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0010\u001a\u00020\u00002\n\u0010\f\u001a\u00060\u0002j\u0002`\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0012\u001a\u00020\u00002\n\u0010\f\u001a\u00060\u0002j\u0002`\u0003¢\u0006\u0004\b\u0012\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0000¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u0000¢\u0006\u0004\b\u0017\u0010\u0015J\u001a\u0010\u0019\u001a\f\u0012\b\u0012\u00060\u0002j\u0002`\u00030\u0018H\u0096\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001d\u0010\u001c\u001a\u00060\u0002j\u0002`\u00032\n\u0010\u001b\u001a\u00060\u0002j\u0002`\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\"R\u0018\u0010\u0006\u001a\u00060\u0002j\u0002`\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010\"R\u001c\u0010\t\u001a\n\u0018\u00010\u0007j\u0004\u0018\u0001`\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006("}, d2 = {"Landroidx/compose/runtime/snapshots/i;", "", "", "Landroidx/compose/runtime/snapshots/SnapshotId;", "upperSet", "lowerSet", "lowerBound", "", "Landroidx/compose/runtime/snapshots/SnapshotIdArray;", "belowBound", "<init>", "(JJJ[J)V", "id", "", "l", "(J)Z", "o", "(J)Landroidx/compose/runtime/snapshots/i;", "j", "ids", "h", "(Landroidx/compose/runtime/snapshots/i;)Landroidx/compose/runtime/snapshots/i;", "bits", "n", "", "iterator", "()Ljava/util/Iterator;", "default", "m", "(J)J", "", "toString", "()Ljava/lang/String;", "a", "J", "b", "c", "d", "[J", "e", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class i implements Iterable<Long>, a40.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final i f4338f = new i(0, 0, 0, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final long upperSet;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final long lowerSet;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final long lowerBound;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final long[] belowBound;

    /* JADX INFO: renamed from: androidx.compose.runtime.snapshots.i$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SnapshotIdSet.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/compose/runtime/snapshots/i$a;", "", "<init>", "()V", "Landroidx/compose/runtime/snapshots/i;", "EMPTY", "Landroidx/compose/runtime/snapshots/i;", "a", "()Landroidx/compose/runtime/snapshots/i;", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final i a() {
            return i.f4338f;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: SnapshotIdSet.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.runtime.snapshots.SnapshotIdSet$iterator$1", f = "SnapshotIdSet.kt", l = {252, 256, 263}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\f\u0012\b\u0012\u00060\u0001j\u0002`\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lw60/j;", "", "Landroidx/compose/runtime/snapshots/SnapshotId;", "Ll30/j0;", "<anonymous>", "(Lw60/j;)V"}, k = 3, mv = {2, 0, 0})
    static final class b extends kotlin.coroutines.jvm.internal.k implements p<w60.j<? super Long>, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f4343b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f4344c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f4345d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f4346e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private /* synthetic */ Object f4347f;

        b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(w60.j<? super Long> jVar, Continuation<? super j0> continuation) {
            return ((b) create(jVar, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            b bVar = i.this.new b(continuation);
            bVar.f4347f = obj;
            return bVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:17:0x0079, code lost:
        
            if (r15.b(r4, r20) == r1) goto L40;
         */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x00b5, code lost:
        
            if (r13.b(r4, r20) == r1) goto L40;
         */
        /* JADX WARN: Removed duplicated region for block: B:16:0x0063  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x007f  */
        /* JADX WARN: Removed duplicated region for block: B:23:0x008c  */
        /* JADX WARN: Removed duplicated region for block: B:25:0x0090  */
        /* JADX WARN: Removed duplicated region for block: B:31:0x00ba  */
        /* JADX WARN: Removed duplicated region for block: B:34:0x00c5  */
        /* JADX WARN: Removed duplicated region for block: B:36:0x00c8  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0079 -> B:19:0x007d). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x009b -> B:30:0x00b8). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00b5 -> B:30:0x00b8). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x00d3 -> B:43:0x00f4). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x00f2 -> B:42:0x00f3). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r21) {
            /*
                Method dump skipped, instruction units count: 249
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.snapshots.i.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    private i(long j11, long j12, long j13, long[] jArr) {
        this.upperSet = j11;
        this.lowerSet = j12;
        this.lowerBound = j13;
        this.belowBound = jArr;
    }

    public final i h(i ids) {
        i iVarJ;
        i iVar = f4338f;
        if (ids == iVar) {
            return this;
        }
        if (this == iVar) {
            return iVar;
        }
        long j11 = ids.lowerBound;
        long j12 = this.lowerBound;
        if (j11 == j12) {
            long[] jArr = ids.belowBound;
            long[] jArr2 = this.belowBound;
            if (jArr == jArr2) {
                return new i((~ids.upperSet) & this.upperSet, (~ids.lowerSet) & this.lowerSet, j12, jArr2);
            }
        }
        long[] jArr3 = ids.belowBound;
        if (jArr3 != null) {
            iVarJ = this;
            for (long j13 : jArr3) {
                iVarJ = iVarJ.j(j13);
            }
        } else {
            iVarJ = this;
        }
        if (ids.lowerSet != 0) {
            for (int i11 = 0; i11 < 64; i11++) {
                if ((ids.lowerSet & (1 << i11)) != 0) {
                    iVarJ = iVarJ.j(ids.lowerBound + ((long) i11));
                }
            }
        }
        if (ids.upperSet != 0) {
            for (int i12 = 0; i12 < 64; i12++) {
                if ((ids.upperSet & (1 << i12)) != 0) {
                    iVarJ = iVarJ.j(ids.lowerBound + ((long) i12) + ((long) 64));
                }
            }
        }
        return iVarJ;
    }

    @Override // java.lang.Iterable
    public Iterator<Long> iterator() {
        return w60.k.b(new b(null)).iterator();
    }

    public final i j(long id2) {
        long[] jArr;
        int iA;
        long j11 = id2 - this.lowerBound;
        long j12 = 0;
        if (s.l(j11, j12) >= 0 && s.l(j11, 64) < 0) {
            long j13 = 1 << ((int) j11);
            long j14 = this.lowerSet;
            if ((j14 & j13) != 0) {
                return new i(this.upperSet, j14 & (~j13), this.lowerBound, this.belowBound);
            }
        } else if (s.l(j11, 64) >= 0 && s.l(j11, 128) < 0) {
            long j15 = 1 << (((int) j11) - 64);
            long j16 = this.upperSet;
            if ((j16 & j15) != 0) {
                return new i(j16 & (~j15), this.lowerSet, this.lowerBound, this.belowBound);
            }
        } else if (s.l(j11, j12) < 0 && (jArr = this.belowBound) != null && (iA = l4.h.a(jArr, id2)) >= 0) {
            return new i(this.upperSet, this.lowerSet, this.lowerBound, l4.h.e(jArr, iA));
        }
        return this;
    }

    public final boolean l(long id2) {
        long[] jArr;
        long j11 = id2 - this.lowerBound;
        long j12 = 0;
        return (s.l(j11, j12) < 0 || s.l(j11, (long) 64) >= 0) ? (s.l(j11, (long) 64) < 0 || s.l(j11, (long) 128) >= 0) ? s.l(j11, j12) <= 0 && (jArr = this.belowBound) != null && l4.h.a(jArr, id2) >= 0 : ((1 << (((int) j11) - 64)) & this.upperSet) != 0 : ((1 << ((int) j11)) & this.lowerSet) != 0;
    }

    public final long m(long j11) {
        long[] jArr = this.belowBound;
        if (jArr != null) {
            return jArr[0];
        }
        long j12 = this.lowerSet;
        if (j12 != 0) {
            return this.lowerBound + ((long) Long.numberOfTrailingZeros(j12));
        }
        long j13 = this.upperSet;
        return j13 != 0 ? this.lowerBound + ((long) 64) + ((long) Long.numberOfTrailingZeros(j13)) : j11;
    }

    public final i n(i bits) {
        i iVarO;
        i iVar = f4338f;
        if (bits == iVar) {
            return this;
        }
        if (this == iVar) {
            return bits;
        }
        long j11 = bits.lowerBound;
        long j12 = this.lowerBound;
        if (j11 == j12) {
            long[] jArr = bits.belowBound;
            long[] jArr2 = this.belowBound;
            if (jArr == jArr2) {
                return new i(bits.upperSet | this.upperSet, bits.lowerSet | this.lowerSet, j12, jArr2);
            }
        }
        int i11 = 0;
        if (this.belowBound == null) {
            long[] jArr3 = this.belowBound;
            if (jArr3 != null) {
                for (long j13 : jArr3) {
                    bits = bits.o(j13);
                }
            }
            if (this.lowerSet != 0) {
                for (int i12 = 0; i12 < 64; i12++) {
                    if ((this.lowerSet & (1 << i12)) != 0) {
                        bits = bits.o(this.lowerBound + ((long) i12));
                    }
                }
            }
            if (this.upperSet != 0) {
                while (i11 < 64) {
                    if ((this.upperSet & (1 << i11)) != 0) {
                        bits = bits.o(this.lowerBound + ((long) i11) + ((long) 64));
                    }
                    i11++;
                }
            }
            return bits;
        }
        long[] jArr4 = bits.belowBound;
        if (jArr4 != null) {
            iVarO = this;
            for (long j14 : jArr4) {
                iVarO = iVarO.o(j14);
            }
        } else {
            iVarO = this;
        }
        if (bits.lowerSet != 0) {
            for (int i13 = 0; i13 < 64; i13++) {
                if ((bits.lowerSet & (1 << i13)) != 0) {
                    iVarO = iVarO.o(bits.lowerBound + ((long) i13));
                }
            }
        }
        if (bits.upperSet != 0) {
            while (i11 < 64) {
                if ((bits.upperSet & (1 << i11)) != 0) {
                    iVarO = iVarO.o(bits.lowerBound + ((long) i11) + ((long) 64));
                }
                i11++;
            }
        }
        return iVarO;
    }

    public final i o(long id2) {
        long j11;
        long j12;
        long[] jArrB;
        long j13 = id2 - this.lowerBound;
        long j14 = 0;
        if (s.l(j13, j14) < 0 || s.l(j13, 64) >= 0) {
            long j15 = 64;
            if (s.l(j13, j15) < 0 || s.l(j13, 128) >= 0) {
                long j16 = 128;
                if (s.l(j13, j16) < 0) {
                    long[] jArr = this.belowBound;
                    if (jArr == null) {
                        return new i(this.upperSet, this.lowerSet, this.lowerBound, new long[]{id2});
                    }
                    int iA = l4.h.a(jArr, id2);
                    if (iA < 0) {
                        return new i(this.upperSet, this.lowerSet, this.lowerBound, l4.h.d(jArr, -(iA + 1), id2));
                    }
                } else if (!l(id2)) {
                    long j17 = this.upperSet;
                    long j18 = this.lowerSet;
                    long j19 = this.lowerBound;
                    long j21 = 1;
                    long j22 = ((id2 + j21) / j15) * j15;
                    if (s.l(j22, j14) < 0) {
                        j22 = (Long.MAX_VALUE - j16) + j21;
                    }
                    l4.g gVar = null;
                    long j23 = j17;
                    while (true) {
                        if (s.l(j19, j22) >= 0) {
                            j11 = j18;
                            j12 = j19;
                            break;
                        }
                        if (j18 != 0) {
                            if (gVar == null) {
                                gVar = new l4.g(this.belowBound);
                            }
                            int i11 = 0;
                            while (i11 < 64) {
                                long j24 = j18;
                                if ((j18 & (1 << i11)) != 0) {
                                    gVar.a(((long) i11) + j19);
                                }
                                i11++;
                                j18 = j24;
                            }
                        }
                        if (j23 == 0) {
                            j12 = j22;
                            j11 = 0;
                            break;
                        }
                        j19 += j15;
                        j18 = j23;
                        j23 = 0;
                    }
                    if (gVar == null || (jArrB = gVar.b()) == null) {
                        jArrB = this.belowBound;
                    }
                    return new i(j23, j11, j12, jArrB).o(id2);
                }
            } else {
                long j25 = 1 << (((int) j13) - 64);
                long j26 = this.upperSet;
                if ((j26 & j25) == 0) {
                    return new i(j26 | j25, this.lowerSet, this.lowerBound, this.belowBound);
                }
            }
        } else {
            long j27 = 1 << ((int) j13);
            long j28 = this.lowerSet;
            if ((j28 & j27) == 0) {
                return new i(this.upperSet, j28 | j27, this.lowerBound, this.belowBound);
            }
        }
        return this;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append(" [");
        ArrayList arrayList = new ArrayList(u.y(this, 10));
        Iterator<Long> it = iterator();
        while (it.hasNext()) {
            arrayList.add(String.valueOf(it.next().longValue()));
        }
        sb2.append(l4.b.d(arrayList, null, null, null, 0, null, null, 63, null));
        sb2.append(']');
        return sb2.toString();
    }
}
