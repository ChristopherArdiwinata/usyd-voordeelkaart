package kotlin;

import b4.b;
import com.adyen.threeds2.R;
import f2.j0;
import f2.t0;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import l30.m;
import l30.n;

/* JADX INFO: renamed from: z3.d3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ComposerImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000b\u001a\u0004\u0018\u00010\u00032\u0006\u0010\t\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0005¢\u0006\u0004\b\u0014\u0010\u0015J%\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0005¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001a\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u0005¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u0005¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010 \u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0003¢\u0006\u0004\b \u0010!J\u0015\u0010\"\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0003¢\u0006\u0004\b\"\u0010!J\u0015\u0010#\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0003¢\u0006\u0004\b#\u0010!R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b&\u0010(\u001a\u0004\b)\u0010*R\"\u0010.\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010(\u001a\u0004\b$\u0010*\"\u0004\b,\u0010-R\u001a\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010%R\u001a\u00103\u001a\b\u0012\u0004\u0012\u000201008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u00102R'\u00108\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0003048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b+\u00107R\u0017\u0010:\u001a\b\u0012\u0004\u0012\u00020\u0003098F¢\u0006\u0006\u001a\u0004\b5\u0010'¨\u0006;"}, d2 = {"Lz3/d3;", "", "", "Lz3/s1;", "keyInfos", "", "startIndex", "<init>", "(Ljava/util/List;I)V", "key", "dataKey", "d", "(ILjava/lang/Object;)Lz3/s1;", "keyInfo", "", "h", "(Lz3/s1;)Z", "from", "to", "Ll30/j0;", "k", "(II)V", "count", "j", "(III)V", "insertIndex", "i", "(Lz3/s1;I)V", "group", "newCount", "n", "(II)Z", "m", "(Lz3/s1;)I", "g", "o", "a", "Ljava/util/List;", "b", "()Ljava/util/List;", "I", "e", "()I", "c", "l", "(I)V", "groupIndex", "usedKeys", "Lf2/j0;", "Lz3/j1;", "Lf2/j0;", "groupInfos", "Lb4/b;", "f", "Ll30/m;", "()Lf2/t0;", "keyMap", "", "used", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class C3814d3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final List<C3917s1> keyInfos;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final int startIndex;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private int groupIndex;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final List<C3917s1> usedKeys;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final j0<C3854j1> groupInfos;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final m keyMap;

    /* JADX INFO: renamed from: z3.d3$a */
    /* JADX INFO: compiled from: ComposerImpl.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a implements z30.a<b<Object, C3917s1>> {
        a() {
        }

        public final t0<Object, Object> a() {
            t0<Object, Object> t0VarB = C3789a0.B(C3814d3.this.b().size());
            C3814d3 c3814d3 = C3814d3.this;
            int size = c3814d3.b().size();
            for (int i11 = 0; i11 < size; i11++) {
                C3917s1 c3917s1 = c3814d3.b().get(i11);
                b.a(t0VarB, C3789a0.z(c3917s1), c3917s1);
            }
            return t0VarB;
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ b<Object, C3917s1> invoke() {
            return b.b(a());
        }
    }

    public C3814d3(List<C3917s1> list, int i11) {
        this.keyInfos = list;
        this.startIndex = i11;
        if (!(i11 >= 0)) {
            C3828f3.a("Invalid start index");
        }
        this.usedKeys = new ArrayList();
        j0<C3854j1> j0Var = new j0<>(0, 1, null);
        int size = list.size();
        int nodes = 0;
        for (int i12 = 0; i12 < size; i12++) {
            C3917s1 c3917s1 = this.keyInfos.get(i12);
            j0Var.r(c3917s1.getLocation(), new C3854j1(i12, nodes, c3917s1.getNodes()));
            nodes += c3917s1.getNodes();
        }
        this.groupInfos = j0Var;
        this.keyMap = n.b(new a());
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getGroupIndex() {
        return this.groupIndex;
    }

    public final List<C3917s1> b() {
        return this.keyInfos;
    }

    public final t0<Object, Object> c() {
        return ((b) this.keyMap.getValue()).getMap();
    }

    public final C3917s1 d(int key, Object dataKey) {
        return (C3917s1) b.l(c(), dataKey != null ? new JoinedKey(Integer.valueOf(key), dataKey) : Integer.valueOf(key));
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final int getStartIndex() {
        return this.startIndex;
    }

    public final List<C3917s1> f() {
        return this.usedKeys;
    }

    public final int g(C3917s1 keyInfo) {
        C3854j1 c3854j1B = this.groupInfos.b(keyInfo.getLocation());
        if (c3854j1B != null) {
            return c3854j1B.getNodeIndex();
        }
        return -1;
    }

    public final boolean h(C3917s1 keyInfo) {
        return this.usedKeys.add(keyInfo);
    }

    public final void i(C3917s1 keyInfo, int insertIndex) {
        this.groupInfos.r(keyInfo.getLocation(), new C3854j1(-1, insertIndex, 0));
    }

    public final void j(int from, int to2, int count) {
        char c11;
        long j11;
        char c12;
        long j12;
        char c13 = 7;
        long j13 = -9187201950435737472L;
        if (from > to2) {
            j0<C3854j1> j0Var = this.groupInfos;
            Object[] objArr = j0Var.values;
            long[] jArr = j0Var.metadata;
            int length = jArr.length - 2;
            if (length < 0) {
                return;
            }
            int i11 = 0;
            while (true) {
                long j14 = jArr[i11];
                if ((((~j14) << c13) & j14 & j13) != j13) {
                    int i12 = 8 - ((~(i11 - length)) >>> 31);
                    int i13 = 0;
                    while (i13 < i12) {
                        if ((j14 & 255) < 128) {
                            c12 = c13;
                            C3854j1 c3854j1 = (C3854j1) objArr[(i11 << 3) + i13];
                            j12 = j13;
                            int nodeIndex = c3854j1.getNodeIndex();
                            if (from <= nodeIndex && nodeIndex < from + count) {
                                c3854j1.e((nodeIndex - from) + to2);
                            } else if (to2 <= nodeIndex && nodeIndex < from) {
                                c3854j1.e(nodeIndex + count);
                            }
                        } else {
                            c12 = c13;
                            j12 = j13;
                        }
                        j14 >>= 8;
                        i13++;
                        c13 = c12;
                        j13 = j12;
                    }
                    c11 = c13;
                    j11 = j13;
                    if (i12 != 8) {
                        return;
                    }
                } else {
                    c11 = c13;
                    j11 = j13;
                }
                if (i11 == length) {
                    return;
                }
                i11++;
                c13 = c11;
                j13 = j11;
            }
        } else {
            if (to2 <= from) {
                return;
            }
            j0<C3854j1> j0Var2 = this.groupInfos;
            Object[] objArr2 = j0Var2.values;
            long[] jArr2 = j0Var2.metadata;
            int length2 = jArr2.length - 2;
            if (length2 < 0) {
                return;
            }
            int i14 = 0;
            while (true) {
                long j15 = jArr2[i14];
                if ((((~j15) << 7) & j15 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i15 = 8 - ((~(i14 - length2)) >>> 31);
                    for (int i16 = 0; i16 < i15; i16++) {
                        if ((j15 & 255) < 128) {
                            C3854j1 c3854j12 = (C3854j1) objArr2[(i14 << 3) + i16];
                            int nodeIndex2 = c3854j12.getNodeIndex();
                            if (from <= nodeIndex2 && nodeIndex2 < from + count) {
                                c3854j12.e((nodeIndex2 - from) + to2);
                            } else if (from + 1 <= nodeIndex2 && nodeIndex2 < to2) {
                                c3854j12.e(nodeIndex2 - count);
                            }
                        }
                        j15 >>= 8;
                    }
                    if (i15 != 8) {
                        return;
                    }
                }
                if (i14 == length2) {
                    return;
                } else {
                    i14++;
                }
            }
        }
    }

    public final void k(int from, int to2) {
        char c11;
        long j11;
        char c12;
        long j12;
        char c13 = 7;
        long j13 = -9187201950435737472L;
        if (from > to2) {
            j0<C3854j1> j0Var = this.groupInfos;
            Object[] objArr = j0Var.values;
            long[] jArr = j0Var.metadata;
            int length = jArr.length - 2;
            if (length < 0) {
                return;
            }
            int i11 = 0;
            while (true) {
                long j14 = jArr[i11];
                if ((((~j14) << c13) & j14 & j13) != j13) {
                    int i12 = 8 - ((~(i11 - length)) >>> 31);
                    int i13 = 0;
                    while (i13 < i12) {
                        if ((j14 & 255) < 128) {
                            c12 = c13;
                            C3854j1 c3854j1 = (C3854j1) objArr[(i11 << 3) + i13];
                            j12 = j13;
                            int slotIndex = c3854j1.getSlotIndex();
                            if (slotIndex == from) {
                                c3854j1.f(to2);
                            } else if (to2 <= slotIndex && slotIndex < from) {
                                c3854j1.f(slotIndex + 1);
                            }
                        } else {
                            c12 = c13;
                            j12 = j13;
                        }
                        j14 >>= 8;
                        i13++;
                        c13 = c12;
                        j13 = j12;
                    }
                    c11 = c13;
                    j11 = j13;
                    if (i12 != 8) {
                        return;
                    }
                } else {
                    c11 = c13;
                    j11 = j13;
                }
                if (i11 == length) {
                    return;
                }
                i11++;
                c13 = c11;
                j13 = j11;
            }
        } else {
            if (to2 <= from) {
                return;
            }
            j0<C3854j1> j0Var2 = this.groupInfos;
            Object[] objArr2 = j0Var2.values;
            long[] jArr2 = j0Var2.metadata;
            int length2 = jArr2.length - 2;
            if (length2 < 0) {
                return;
            }
            int i14 = 0;
            while (true) {
                long j15 = jArr2[i14];
                if ((((~j15) << 7) & j15 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i15 = 8 - ((~(i14 - length2)) >>> 31);
                    for (int i16 = 0; i16 < i15; i16++) {
                        if ((j15 & 255) < 128) {
                            C3854j1 c3854j12 = (C3854j1) objArr2[(i14 << 3) + i16];
                            int slotIndex2 = c3854j12.getSlotIndex();
                            if (slotIndex2 == from) {
                                c3854j12.f(to2);
                            } else if (from + 1 <= slotIndex2 && slotIndex2 < to2) {
                                c3854j12.f(slotIndex2 - 1);
                            }
                        }
                        j15 >>= 8;
                    }
                    if (i15 != 8) {
                        return;
                    }
                }
                if (i14 == length2) {
                    return;
                } else {
                    i14++;
                }
            }
        }
    }

    public final void l(int i11) {
        this.groupIndex = i11;
    }

    public final int m(C3917s1 keyInfo) {
        C3854j1 c3854j1B = this.groupInfos.b(keyInfo.getLocation());
        if (c3854j1B != null) {
            return c3854j1B.getSlotIndex();
        }
        return -1;
    }

    public final boolean n(int group, int newCount) {
        int nodeIndex;
        C3854j1 c3854j1B = this.groupInfos.b(group);
        if (c3854j1B == null) {
            return false;
        }
        int nodeIndex2 = c3854j1B.getNodeIndex();
        int nodeCount = newCount - c3854j1B.getNodeCount();
        c3854j1B.d(newCount);
        if (nodeCount == 0) {
            return true;
        }
        j0<C3854j1> j0Var = this.groupInfos;
        Object[] objArr = j0Var.values;
        long[] jArr = j0Var.metadata;
        int length = jArr.length - 2;
        if (length < 0) {
            return true;
        }
        int i11 = 0;
        while (true) {
            long j11 = jArr[i11];
            if ((((~j11) << 7) & j11 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i12 = 8 - ((~(i11 - length)) >>> 31);
                for (int i13 = 0; i13 < i12; i13++) {
                    if ((255 & j11) < 128) {
                        C3854j1 c3854j1 = (C3854j1) objArr[(i11 << 3) + i13];
                        if (c3854j1.getNodeIndex() >= nodeIndex2 && !s.e(c3854j1, c3854j1B) && (nodeIndex = c3854j1.getNodeIndex() + nodeCount) >= 0) {
                            c3854j1.e(nodeIndex);
                        }
                    }
                    j11 >>= 8;
                }
                if (i12 != 8) {
                    return true;
                }
            }
            if (i11 == length) {
                return true;
            }
            i11++;
        }
    }

    public final int o(C3917s1 keyInfo) {
        C3854j1 c3854j1B = this.groupInfos.b(keyInfo.getLocation());
        return c3854j1B != null ? c3854j1B.getNodeCount() : keyInfo.getNodes();
    }
}
