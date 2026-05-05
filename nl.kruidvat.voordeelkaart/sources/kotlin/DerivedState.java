package kotlin;

import androidx.compose.runtime.snapshots.g;
import androidx.compose.runtime.snapshots.j;
import b4.c;
import com.adyen.threeds2.R;
import f2.p0;
import f2.y0;
import f2.z0;
import h4.IntRef;
import h4.w;
import kotlin.InterfaceC3965z0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import l4.i0;
import l4.j0;
import l4.k0;
import z30.l;

/* JADX INFO: renamed from: z3.y0, reason: case insensitive filesystem and from toString */
/* JADX INFO: compiled from: DerivedState.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003:\u0001/B%\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJA\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\u00020\u00152\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001c\u0010\u0014R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\"\u0010\u0007\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u001c\u0010%\u001a\b\u0012\u0004\u0012\u00028\u00000\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010(\u001a\u00020\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b&\u0010'R\u0014\u0010\u0018\u001a\u00028\u00008VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b)\u0010*R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00028\u00000+8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b,\u0010-¨\u00060"}, d2 = {"Lz3/y0;", "T", "Ll4/j0;", "Lz3/z0;", "Lkotlin/Function0;", "calculation", "Lz3/f5;", "policy", "<init>", "(Lz30/a;Lz3/f5;)V", "Lz3/y0$a;", "readable", "Landroidx/compose/runtime/snapshots/g;", "snapshot", "", "forceDependencyReads", "f0", "(Lz3/y0$a;Landroidx/compose/runtime/snapshots/g;ZLz30/a;)Lz3/y0$a;", "", "h0", "()Ljava/lang/String;", "Ll4/k0;", "e0", "(Landroidx/compose/runtime/snapshots/g;)Ll4/k0;", "value", "Ll30/j0;", "Q", "(Ll4/k0;)V", "toString", "b", "Lz30/a;", "c", "Lz3/f5;", "f", "()Lz3/f5;", "d", "Lz3/y0$a;", "first", "C", "()Ll4/k0;", "firstStateRecord", "getValue", "()Ljava/lang/Object;", "Lz3/z0$a;", "a0", "()Lz3/z0$a;", "currentRecord", "a", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class DerivedState<T> extends j0 implements InterfaceC3965z0<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final z30.a<T> calculation;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3830f5<T> policy;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private a<T> first = new a<>(j.K().getSnapshotId());

    /* JADX INFO: renamed from: z3.y0$a */
    /* JADX INFO: compiled from: DerivedState.kt */
    @Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u000f\b\u0007\u0018\u0000 <*\u0004\b\u0001\u0010\u00012\u00020\u00022\b\u0012\u0004\u0012\u00028\u00010\u0003:\u0001:B\u0013\u0012\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u000f\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u0005H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0016\u001a\u00020\u00152\n\u0010\u0012\u001a\u0006\u0012\u0002\b\u00030\u00112\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u0019\u001a\u00020\u00182\n\u0010\u0012\u001a\u0006\u0012\u0002\b\u00030\u00112\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0019\u0010\u001aR&\u0010\u001f\u001a\u00060\u0004j\u0002`\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\bR\"\u0010%\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R(\u0010-\u001a\b\u0012\u0004\u0012\u00020'0&8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R$\u00105\u001a\u0004\u0018\u00010.8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\"\u00109\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b6\u0010 \u001a\u0004\b7\u0010\"\"\u0004\b8\u0010$R\u0014\u0010;\u001a\u00028\u00018VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b:\u00102¨\u0006="}, d2 = {"Lz3/y0$a;", "T", "Ll4/k0;", "Lz3/z0$a;", "", "Landroidx/compose/runtime/snapshots/SnapshotId;", "snapshotId", "<init>", "(J)V", "value", "Ll30/j0;", "c", "(Ll4/k0;)V", "d", "()Ll4/k0;", "e", "(J)Ll4/k0;", "Lz3/z0;", "derivedState", "Landroidx/compose/runtime/snapshots/g;", "snapshot", "", "l", "(Lz3/z0;Landroidx/compose/runtime/snapshots/g;)Z", "", "m", "(Lz3/z0;Landroidx/compose/runtime/snapshots/g;)I", "J", "getValidSnapshotId", "()J", "q", "validSnapshotId", "I", "getValidSnapshotWriteCount", "()I", "r", "(I)V", "validSnapshotWriteCount", "Lf2/y0;", "Ll4/i0;", "Lf2/y0;", "b", "()Lf2/y0;", "n", "(Lf2/y0;)V", "dependencies", "", "f", "Ljava/lang/Object;", "k", "()Ljava/lang/Object;", "o", "(Ljava/lang/Object;)V", "result", "g", "getResultHash", "p", "resultHash", "a", "currentValue", "h", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a<T> extends k0 implements InterfaceC3965z0.a<T> {

        /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final int f91832i = 8;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final Object f91833j = new Object();

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private long validSnapshotId;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private int validSnapshotWriteCount;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private y0<i0> dependencies;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        private Object result;

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
        private int resultHash;

        /* JADX INFO: renamed from: z3.y0$a$a, reason: collision with other inner class name and from kotlin metadata */
        /* JADX INFO: compiled from: DerivedState.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0004\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lz3/y0$a$a;", "", "<init>", "()V", "Unset", "Ljava/lang/Object;", "a", "()Ljava/lang/Object;", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final Object a() {
                return a.f91833j;
            }

            private Companion() {
            }
        }

        public a(long j11) {
            super(j11);
            this.dependencies = z0.a();
            this.result = f91833j;
        }

        @Override // kotlin.InterfaceC3965z0.a
        public T a() {
            return (T) this.result;
        }

        @Override // kotlin.InterfaceC3965z0.a
        public y0<i0> b() {
            return this.dependencies;
        }

        @Override // l4.k0
        public void c(k0 value) {
            s.g(value, "null cannot be cast to non-null type androidx.compose.runtime.DerivedSnapshotState.ResultRecord<T of androidx.compose.runtime.DerivedSnapshotState.ResultRecord>");
            a aVar = (a) value;
            n(aVar.b());
            this.result = aVar.result;
            this.resultHash = aVar.resultHash;
        }

        @Override // l4.k0
        public k0 d() {
            return e(j.K().getSnapshotId());
        }

        @Override // l4.k0
        public k0 e(long snapshotId) {
            return new a(snapshotId);
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final Object getResult() {
            return this.result;
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x001e  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final boolean l(kotlin.InterfaceC3965z0<?> r6, androidx.compose.runtime.snapshots.g r7) {
            /*
                r5 = this;
                java.lang.Object r0 = androidx.compose.runtime.snapshots.j.M()
                monitor-enter(r0)
                long r1 = r5.validSnapshotId     // Catch: java.lang.Throwable -> L1c
                long r3 = r7.getSnapshotId()     // Catch: java.lang.Throwable -> L1c
                int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
                r2 = 1
                r3 = 0
                if (r1 != 0) goto L1e
                int r1 = r5.validSnapshotWriteCount     // Catch: java.lang.Throwable -> L1c
                int r4 = r7.getWriteCount()     // Catch: java.lang.Throwable -> L1c
                if (r1 == r4) goto L1a
                goto L1e
            L1a:
                r1 = r3
                goto L1f
            L1c:
                r6 = move-exception
                goto L4f
            L1e:
                r1 = r2
            L1f:
                monitor-exit(r0)
                java.lang.Object r0 = r5.result
                java.lang.Object r4 = kotlin.DerivedState.a.f91833j
                if (r0 == r4) goto L31
                if (r1 == 0) goto L32
                int r0 = r5.resultHash
                int r6 = r5.m(r6, r7)
                if (r0 != r6) goto L31
                goto L32
            L31:
                r2 = r3
            L32:
                if (r2 == 0) goto L4e
                if (r1 == 0) goto L4e
                java.lang.Object r6 = androidx.compose.runtime.snapshots.j.M()
                monitor-enter(r6)
                long r0 = r7.getSnapshotId()     // Catch: java.lang.Throwable -> L4b
                r5.validSnapshotId = r0     // Catch: java.lang.Throwable -> L4b
                int r7 = r7.getWriteCount()     // Catch: java.lang.Throwable -> L4b
                r5.validSnapshotWriteCount = r7     // Catch: java.lang.Throwable -> L4b
                l30.j0 r7 = l30.j0.f45804a     // Catch: java.lang.Throwable -> L4b
                monitor-exit(r6)
                return r2
            L4b:
                r7 = move-exception
                monitor-exit(r6)
                throw r7
            L4e:
                return r2
            L4f:
                monitor-exit(r0)
                throw r6
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.DerivedState.a.l(z3.z0, androidx.compose.runtime.snapshots.g):boolean");
        }

        public final int m(InterfaceC3965z0<?> derivedState, g snapshot) {
            y0<i0> y0VarB;
            int iA;
            int i11;
            int i12;
            int i13;
            synchronized (j.M()) {
                y0VarB = b();
            }
            int i14 = 7;
            if (!y0VarB.h()) {
                return 7;
            }
            c<InterfaceC3790a1> cVarC = C3837g5.c();
            InterfaceC3790a1[] interfaceC3790a1Arr = cVarC.content;
            int size = cVarC.getSize();
            for (int i15 = 0; i15 < size; i15++) {
                interfaceC3790a1Arr[i15].a(derivedState);
            }
            try {
                Object[] objArr = y0VarB.keys;
                int[] iArr = y0VarB.values;
                long[] jArr = y0VarB.metadata;
                int length = jArr.length - 2;
                if (length >= 0) {
                    iA = 7;
                    int i16 = 0;
                    while (true) {
                        long j11 = jArr[i16];
                        if ((((~j11) << i14) & j11 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i17 = 8;
                            int i18 = 8 - ((~(i16 - length)) >>> 31);
                            int i19 = 0;
                            while (i19 < i18) {
                                if ((j11 & 255) < 128) {
                                    int i21 = (i16 << 3) + i19;
                                    i12 = i14;
                                    i0 i0Var = (i0) objArr[i21];
                                    i13 = i17;
                                    if (iArr[i21] == 1) {
                                        k0 k0VarE0 = i0Var instanceof DerivedState ? ((DerivedState) i0Var).e0(snapshot) : j.J(i0Var.getFirstStateRecord(), snapshot);
                                        iA = (((iA * 31) + w.a(k0VarE0)) * 31) + Long.hashCode(k0VarE0.getSnapshotId());
                                    }
                                } else {
                                    i12 = i14;
                                    i13 = i17;
                                }
                                j11 >>= i13;
                                i19++;
                                i17 = i13;
                                i14 = i12;
                            }
                            i11 = i14;
                            if (i18 != i17) {
                                break;
                            }
                        } else {
                            i11 = i14;
                        }
                        if (i16 == length) {
                            i14 = iA;
                            break;
                        }
                        i16++;
                        i14 = i11;
                    }
                }
                iA = i14;
                l30.j0 j0Var = l30.j0.f45804a;
                InterfaceC3790a1[] interfaceC3790a1Arr2 = cVarC.content;
                int size2 = cVarC.getSize();
                for (int i22 = 0; i22 < size2; i22++) {
                    interfaceC3790a1Arr2[i22].b(derivedState);
                }
                return iA;
            } catch (Throwable th2) {
                InterfaceC3790a1[] interfaceC3790a1Arr3 = cVarC.content;
                int size3 = cVarC.getSize();
                for (int i23 = 0; i23 < size3; i23++) {
                    interfaceC3790a1Arr3[i23].b(derivedState);
                }
                throw th2;
            }
        }

        public void n(y0<i0> y0Var) {
            this.dependencies = y0Var;
        }

        public final void o(Object obj) {
            this.result = obj;
        }

        public final void p(int i11) {
            this.resultHash = i11;
        }

        public final void q(long j11) {
            this.validSnapshotId = j11;
        }

        public final void r(int i11) {
            this.validSnapshotWriteCount = i11;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DerivedState(z30.a<? extends T> aVar, InterfaceC3830f5<T> interfaceC3830f5) {
        this.calculation = aVar;
        this.policy = interfaceC3830f5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final kotlin.DerivedState.a<T> f0(kotlin.DerivedState.a<T> r22, androidx.compose.runtime.snapshots.g r23, boolean r24, z30.a<? extends T> r25) {
        /*
            Method dump skipped, instruction units count: 469
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.DerivedState.f0(z3.y0$a, androidx.compose.runtime.snapshots.g, boolean, z30.a):z3.y0$a");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 g0(DerivedState derivedState, IntRef intRef, p0 p0Var, int i11, Object obj) {
        if (obj == derivedState) {
            throw new IllegalStateException("A derived state calculation cannot read itself");
        }
        if (obj instanceof i0) {
            p0Var.u(obj, Math.min(intRef.getElement() - i11, p0Var.e(obj, Integer.MAX_VALUE)));
        }
        return l30.j0.f45804a;
    }

    private final String h0() {
        a aVar = (a) j.I(this.first);
        return aVar.l(this, g.INSTANCE.c()) ? String.valueOf(aVar.getResult()) : "<Not calculated>";
    }

    @Override // l4.i0
    /* JADX INFO: renamed from: C */
    public k0 getFirstStateRecord() {
        return this.first;
    }

    @Override // l4.i0
    public void Q(k0 value) {
        s.g(value, "null cannot be cast to non-null type androidx.compose.runtime.DerivedSnapshotState.ResultRecord<T of androidx.compose.runtime.DerivedSnapshotState>");
        this.first = (a) value;
    }

    @Override // kotlin.InterfaceC3965z0
    public InterfaceC3965z0.a<T> a0() {
        g gVarC = g.INSTANCE.c();
        return f0((a) j.J(this.first, gVarC), gVarC, false, this.calculation);
    }

    public final k0 e0(g snapshot) {
        return f0((a) j.J(this.first, snapshot), snapshot, false, this.calculation);
    }

    @Override // kotlin.InterfaceC3965z0
    public InterfaceC3830f5<T> f() {
        return this.policy;
    }

    @Override // kotlin.InterfaceC3928t5
    public T getValue() {
        g.Companion companion = g.INSTANCE;
        l<Object, l30.j0> lVarG = companion.c().g();
        if (lVarG != null) {
            lVarG.invoke(this);
        }
        g gVarC = companion.c();
        return (T) f0((a) j.J(this.first, gVarC), gVarC, true, this.calculation).getResult();
    }

    public String toString() {
        return "DerivedState(value=" + h0() + ")@" + hashCode();
    }
}
