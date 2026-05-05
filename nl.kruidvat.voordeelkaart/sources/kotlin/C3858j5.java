package kotlin;

import androidx.compose.runtime.snapshots.e;
import com.adyen.threeds2.R;
import f2.u0;
import f70.o0;
import i70.g;
import i70.p0;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import l30.j0;
import p30.h;
import p30.i;
import z30.p;

/* JADX INFO: renamed from: z3.j5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SnapshotFlow.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a/\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001aA\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004\"\b\b\u0000\u0010\u0000*\u00028\u0001\"\u0004\b\u0001\u0010\u0007*\b\u0012\u0004\u0012\u00028\u00000\b2\u0006\u0010\t\u001a\u00028\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a'\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\u0004\b\u0000\u0010\u00002\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f¢\u0006\u0004\b\u000e\u0010\u000f\u001a'\u0010\u0015\u001a\u00020\u0014*\b\u0012\u0004\u0012\u00020\u00110\u00102\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00110\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"T", "Li70/p0;", "Lp30/h;", "context", "Lz3/t5;", "c", "(Li70/p0;Lp30/h;Lz3/q;II)Lz3/t5;", "R", "Li70/g;", "initial", "b", "(Li70/g;Ljava/lang/Object;Lp30/h;Lz3/q;II)Lz3/t5;", "Lkotlin/Function0;", "block", "e", "(Lz30/a;)Li70/g;", "Lf2/u0;", "", "", "set", "", "d", "(Lf2/u0;Ljava/util/Set;)Z", "runtime"}, k = 5, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle, xs = "androidx/compose/runtime/SnapshotStateKt")
final /* synthetic */ class C3858j5 {

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: z3.j5$a */
    /* JADX INFO: compiled from: SnapshotFlow.kt */
    @f(c = "androidx.compose.runtime.SnapshotStateKt__SnapshotFlowKt$collectAsState$1$1", f = "SnapshotFlow.kt", l = {68, R.styleable.AppCompatTheme_editTextColor}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"R", "Lz3/j3;", "Ll30/j0;", "<anonymous>", "(Lz3/j3;)V"}, k = 3, mv = {2, 0, 0})
    static final class a<R> extends m implements p<InterfaceC3856j3<R>, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f91563a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f91564b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ h f91565c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ g<T> f91566d;

        /* JADX INFO: renamed from: z3.j5$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SnapshotFlow.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class C1338a<T> implements i70.h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ InterfaceC3856j3<R> f91567a;

            C1338a(InterfaceC3856j3<R> interfaceC3856j3) {
                this.f91567a = interfaceC3856j3;
            }

            @Override // i70.h
            public final Object emit(T t11, Continuation<? super j0> continuation) {
                this.f91567a.setValue(t11);
                return j0.f45804a;
            }
        }

        /* JADX INFO: renamed from: z3.j5$a$b */
        /* JADX INFO: compiled from: SnapshotFlow.kt */
        @f(c = "androidx.compose.runtime.SnapshotStateKt__SnapshotFlowKt$collectAsState$1$1$2", f = "SnapshotFlow.kt", l = {R.styleable.AppCompatTheme_editTextColor}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
        static final class b extends m implements p<o0, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f91568a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ g<T> f91569b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ InterfaceC3856j3<R> f91570c;

            /* JADX INFO: renamed from: z3.j5$a$b$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: SnapshotFlow.kt */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
            static final class C1339a<T> implements i70.h {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ InterfaceC3856j3<R> f91571a;

                C1339a(InterfaceC3856j3<R> interfaceC3856j3) {
                    this.f91571a = interfaceC3856j3;
                }

                @Override // i70.h
                public final Object emit(T t11, Continuation<? super j0> continuation) {
                    this.f91571a.setValue(t11);
                    return j0.f45804a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            b(g<? extends T> gVar, InterfaceC3856j3<R> interfaceC3856j3, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f91569b = gVar;
                this.f91570c = interfaceC3856j3;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                return new b(this.f91569b, this.f91570c, continuation);
            }

            @Override // z30.p
            public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
                return ((b) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
            }

            /* JADX WARN: Type inference incomplete: some casts might be missing */
            /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
                jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type kotlin.coroutines.Continuation to z3.j5$a$b for r4v1 'this'  kotlin.coroutines.Continuation
                	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
                	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
                	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
                	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
                	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
                */
            @Override // kotlin.coroutines.jvm.internal.a
            public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                /*
                    r4 = this;
                    java.lang.Object r0 = q30.b.f()
                    int r1 = r4.f91568a
                    r2 = 1
                    if (r1 == 0) goto L17
                    if (r1 != r2) goto Lf
                    l30.v.b(r5)
                    goto L2c
                Lf:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r0)
                    throw r5
                L17:
                    l30.v.b(r5)
                    i70.g<T> r5 = r4.f91569b
                    z3.j5$a$b$a r1 = new z3.j5$a$b$a
                    z3.j3<R> r3 = r4.f91570c
                    r1.<init>(r3)
                    r4.f91568a = r2
                    java.lang.Object r5 = r5.collect(r1, r4)
                    if (r5 != r0) goto L2c
                    return r0
                L2c:
                    l30.j0 r5 = l30.j0.f45804a
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: kotlin.C3858j5.a.b.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(h hVar, g<? extends T> gVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f91565c = hVar;
            this.f91566d = gVar;
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC3856j3<R> interfaceC3856j3, Continuation<? super j0> continuation) {
            return ((a) create(interfaceC3856j3, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f91565c, this.f91566d, continuation);
            aVar.f91564b = obj;
            return aVar;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type kotlin.coroutines.Continuation to z3.j5$a<R> for r6v1 'this'  kotlin.coroutines.Continuation
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        @Override // kotlin.coroutines.jvm.internal.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = q30.b.f()
                int r1 = r6.f91563a
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1b
                if (r1 == r3) goto L17
                if (r1 != r2) goto Lf
                goto L17
            Lf:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L17:
                l30.v.b(r7)
                goto L4f
            L1b:
                l30.v.b(r7)
                java.lang.Object r7 = r6.f91564b
                z3.j3 r7 = (kotlin.InterfaceC3856j3) r7
                p30.h r1 = r6.f91565c
                p30.i r4 = p30.i.f60821a
                boolean r1 = kotlin.jvm.internal.s.e(r1, r4)
                if (r1 == 0) goto L3c
                i70.g<T> r1 = r6.f91566d
                z3.j5$a$a r2 = new z3.j5$a$a
                r2.<init>(r7)
                r6.f91563a = r3
                java.lang.Object r7 = r1.collect(r2, r6)
                if (r7 != r0) goto L4f
                goto L4e
            L3c:
                p30.h r1 = r6.f91565c
                z3.j5$a$b r3 = new z3.j5$a$b
                i70.g<T> r4 = r6.f91566d
                r5 = 0
                r3.<init>(r4, r7, r5)
                r6.f91563a = r2
                java.lang.Object r7 = f70.i.g(r1, r3, r6)
                if (r7 != r0) goto L4f
            L4e:
                return r0
            L4f:
                l30.j0 r7 = l30.j0.f45804a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.C3858j5.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: z3.j5$b */
    /* JADX INFO: compiled from: SnapshotFlow.kt */
    @f(c = "androidx.compose.runtime.SnapshotStateKt__SnapshotFlowKt$snapshotFlow$1", f = "SnapshotFlow.kt", l = {143, 147, 170}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Li70/h;", "Ll30/j0;", "<anonymous>", "(Li70/h;)V"}, k = 3, mv = {2, 0, 0})
    static final class b<T> extends m implements p<i70.h<? super T>, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f91572a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f91573b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f91574c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f91575d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f91576e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f91577f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f91578g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private /* synthetic */ Object f91579h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ z30.a<T> f91580i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(z30.a<? extends T> aVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f91580i = aVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final j0 m(u0 u0Var, Object obj) {
            if (obj instanceof l4.j0) {
                ((l4.j0) obj).b0(e.a(4));
            }
            u0Var.h(obj);
            return j0.f45804a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Removed duplicated region for block: B:20:0x005a  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static final l30.j0 n(h70.g r16, java.util.Set r17, androidx.compose.runtime.snapshots.g r18) {
            /*
                r0 = r17
                boolean r1 = r0 instanceof b4.e
                r2 = 4
                if (r1 == 0) goto L5f
                r1 = r0
                b4.e r1 = (b4.e) r1
                f2.h1 r1 = r1.b()
                java.lang.Object[] r3 = r1.elements
                long[] r1 = r1.metadata
                int r4 = r1.length
                int r4 = r4 + (-2)
                if (r4 < 0) goto L91
                r5 = 0
                r6 = r5
            L19:
                r7 = r1[r6]
                long r9 = ~r7
                r11 = 7
                long r9 = r9 << r11
                long r9 = r9 & r7
                r11 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
                long r9 = r9 & r11
                int r9 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
                if (r9 == 0) goto L5a
                int r9 = r6 - r4
                int r9 = ~r9
                int r9 = r9 >>> 31
                r10 = 8
                int r9 = 8 - r9
                r11 = r5
            L33:
                if (r11 >= r9) goto L58
                r12 = 255(0xff, double:1.26E-321)
                long r12 = r12 & r7
                r14 = 128(0x80, double:6.3E-322)
                int r12 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
                if (r12 >= 0) goto L54
                int r12 = r6 << 3
                int r12 = r12 + r11
                r12 = r3[r12]
                boolean r13 = r12 instanceof l4.j0
                if (r13 == 0) goto L8e
                l4.j0 r12 = (l4.j0) r12
                int r13 = androidx.compose.runtime.snapshots.e.a(r2)
                boolean r12 = r12.z(r13)
                if (r12 == 0) goto L54
                goto L8e
            L54:
                long r7 = r7 >> r10
                int r11 = r11 + 1
                goto L33
            L58:
                if (r9 != r10) goto L91
            L5a:
                if (r6 == r4) goto L91
                int r6 = r6 + 1
                goto L19
            L5f:
                r1 = r0
                java.lang.Iterable r1 = (java.lang.Iterable) r1
                boolean r3 = r1 instanceof java.util.Collection
                if (r3 == 0) goto L70
                r3 = r1
                java.util.Collection r3 = (java.util.Collection) r3
                boolean r3 = r3.isEmpty()
                if (r3 == 0) goto L70
                goto L91
            L70:
                java.util.Iterator r1 = r1.iterator()
            L74:
                boolean r3 = r1.hasNext()
                if (r3 == 0) goto L91
                java.lang.Object r3 = r1.next()
                boolean r4 = r3 instanceof l4.j0
                if (r4 == 0) goto L8e
                l4.j0 r3 = (l4.j0) r3
                int r4 = androidx.compose.runtime.snapshots.e.a(r2)
                boolean r3 = r3.z(r4)
                if (r3 == 0) goto L74
            L8e:
                r16.a(r17)
            L91:
                l30.j0 r0 = l30.j0.f45804a
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.C3858j5.b.n(h70.g, java.util.Set, androidx.compose.runtime.snapshots.g):l30.j0");
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f91580i, continuation);
            bVar.f91579h = obj;
            return bVar;
        }

        @Override // z30.p
        public final Object invoke(i70.h<? super T> hVar, Continuation<? super j0> continuation) {
            return ((b) create(hVar, continuation)).invokeSuspend(j0.f45804a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Path cross not found for [B:33:0x00cb, B:37:0x00d4], limit reached: 74 */
        /* JADX WARN: Path cross not found for [B:41:0x00e3, B:57:0x0122], limit reached: 74 */
        /* JADX WARN: Path cross not found for [B:57:0x0122, B:41:0x00e3], limit reached: 74 */
        /* JADX WARN: Removed duplicated region for block: B:30:0x00c0  */
        /* JADX WARN: Removed duplicated region for block: B:41:0x00e3 A[Catch: all -> 0x0055, TRY_LEAVE, TryCatch #0 {all -> 0x0055, blocks: (B:15:0x0050, B:31:0x00c7, B:33:0x00cb, B:38:0x00d5, B:41:0x00e3, B:45:0x00f9, B:47:0x0102, B:55:0x011e, B:56:0x0121, B:42:0x00ee, B:44:0x00f6, B:53:0x011a, B:54:0x011d), top: B:68:0x0050, inners: #1 }] */
        /* JADX WARN: Type inference failed for: r10v1, types: [i70.h, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r10v2, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r10v5 */
        /* JADX WARN: Type inference failed for: r10v6 */
        /* JADX WARN: Type inference failed for: r10v8, types: [i70.h] */
        /* JADX WARN: Type inference failed for: r11v1 */
        /* JADX WARN: Type inference failed for: r11v2, types: [i70.h, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r11v5 */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r14) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 312
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.C3858j5.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public static final <T extends R, R> InterfaceC3928t5<R> b(g<? extends T> gVar, R r11, h hVar, InterfaceC3901q interfaceC3901q, int i11, int i12) {
        if ((i12 & 2) != 0) {
            hVar = i.f60821a;
        }
        h hVar2 = hVar;
        if (C3804c0.m()) {
            C3804c0.q(-606625098, i11, -1, "androidx.compose.runtime.collectAsState (SnapshotFlow.kt:65)");
        }
        boolean zG = interfaceC3901q.G(hVar2) | interfaceC3901q.G(gVar);
        Object objE = interfaceC3901q.E();
        if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
            objE = new a(hVar2, gVar, null);
            interfaceC3901q.w(objE);
        }
        InterfaceC3928t5<R> interfaceC3928t5L = C3837g5.l(r11, gVar, hVar2, (p) objE, interfaceC3901q, ((i11 >> 3) & 14) | ((i11 << 3) & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) | (i11 & 896));
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return interfaceC3928t5L;
    }

    public static final <T> InterfaceC3928t5<T> c(p0<? extends T> p0Var, h hVar, InterfaceC3901q interfaceC3901q, int i11, int i12) {
        if ((i12 & 1) != 0) {
            hVar = i.f60821a;
        }
        h hVar2 = hVar;
        if (C3804c0.m()) {
            C3804c0.q(-1439883919, i11, -1, "androidx.compose.runtime.collectAsState (SnapshotFlow.kt:49)");
        }
        InterfaceC3928t5<T> interfaceC3928t5A = C3837g5.a(p0Var, p0Var.getValue(), hVar2, interfaceC3901q, (i11 & 14) | ((i11 << 3) & 896), 0);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return interfaceC3928t5A;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean d(f2.u0<java.lang.Object> r13, java.util.Set<? extends java.lang.Object> r14) {
        /*
            java.lang.Object[] r0 = r13.elements
            long[] r13 = r13.metadata
            int r1 = r13.length
            int r1 = r1 + (-2)
            r2 = 0
            if (r1 < 0) goto L48
            r3 = r2
        Lb:
            r4 = r13[r3]
            long r6 = ~r4
            r8 = 7
            long r6 = r6 << r8
            long r6 = r6 & r4
            r8 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r6 = r6 & r8
            int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r6 == 0) goto L43
            int r6 = r3 - r1
            int r6 = ~r6
            int r6 = r6 >>> 31
            r7 = 8
            int r6 = 8 - r6
            r8 = r2
        L25:
            if (r8 >= r6) goto L41
            r9 = 255(0xff, double:1.26E-321)
            long r9 = r9 & r4
            r11 = 128(0x80, double:6.3E-322)
            int r9 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r9 >= 0) goto L3d
            int r9 = r3 << 3
            int r9 = r9 + r8
            r9 = r0[r9]
            boolean r9 = r14.contains(r9)
            if (r9 == 0) goto L3d
            r13 = 1
            return r13
        L3d:
            long r4 = r4 >> r7
            int r8 = r8 + 1
            goto L25
        L41:
            if (r6 != r7) goto L48
        L43:
            if (r3 == r1) goto L48
            int r3 = r3 + 1
            goto Lb
        L48:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C3858j5.d(f2.u0, java.util.Set):boolean");
    }

    public static final <T> g<T> e(z30.a<? extends T> aVar) {
        return i70.i.F(new b(aVar, null));
    }
}
