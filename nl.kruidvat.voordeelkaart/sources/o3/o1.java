package o3;

import com.adyen.threeds2.R;
import i2.o3;
import kotlin.C3804c0;
import kotlin.C3833g1;
import kotlin.C3837g5;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import o3.o1;

/* JADX INFO: compiled from: SelectionMagnifier.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\u001a;\u0010\u0006\u001a\u00020\u0000*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0018\u0010\u0005\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u0001\u0012\u0004\u0012\u00020\u00000\u0004H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a#\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\u0003¢\u0006\u0004\b\n\u0010\u000b\"\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e\"&\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\f0\u00108\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u001a\u0010\u001a\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\" \u0010 \u001a\b\u0012\u0004\u0012\u00020\u00020\u001b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006#²\u0006\f\u0010!\u001a\u00020\u00028\nX\u008a\u0084\u0002²\u0006\f\u0010\"\u001a\u00020\u00028\nX\u008a\u0084\u0002"}, d2 = {"Lo4/m;", "Lkotlin/Function0;", "Lu4/e;", "magnifierCenter", "Lkotlin/Function1;", "platformMagnifier", "h", "(Lo4/m;Lz30/a;Lz30/l;)Lo4/m;", "targetCalculation", "Lz3/t5;", "m", "(Lz30/a;Lz3/q;I)Lz3/t5;", "Li2/p;", "a", "Li2/p;", "UnspecifiedAnimationVector2D", "Li2/u2;", "b", "Li2/u2;", "getUnspecifiedSafeOffsetVectorConverter", "()Li2/u2;", "UnspecifiedSafeOffsetVectorConverter", "c", "J", "getOffsetDisplacementThreshold", "()J", "OffsetDisplacementThreshold", "Li2/m1;", "d", "Li2/m1;", "l", "()Li2/m1;", "MagnifierSpringSpec", "animatedCenter", "targetValue", "foundation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class o1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final i2.p f55883a = new i2.p(Float.NaN, Float.NaN);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final i2.u2<u4.e, i2.p> f55884b = o3.K(new z30.l() { // from class: o3.j1
        @Override // z30.l
        public final Object invoke(Object obj) {
            return o1.e((u4.e) obj);
        }
    }, new z30.l() { // from class: o3.k1
        @Override // z30.l
        public final Object invoke(Object obj) {
            return o1.f((i2.p) obj);
        }
    });

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final long f55885c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final i2.m1<u4.e> f55886d;

    /* JADX INFO: compiled from: SelectionMagnifier.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.text.selection.SelectionMagnifierKt$rememberAnimatedMagnifierPosition$1$1", f = "SelectionMagnifier.kt", l = {R.styleable.AppCompatTheme_listPreferredItemPaddingLeft}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f55887a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f55888b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InterfaceC3928t5<u4.e> f55889c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ i2.b<u4.e, i2.p> f55890d;

        /* JADX INFO: renamed from: o3.o1$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SelectionMagnifier.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class C0868a<T> implements i70.h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ i2.b<u4.e, i2.p> f55891a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ f70.o0 f55892b;

            /* JADX INFO: renamed from: o3.o1$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: SelectionMagnifier.kt */
            @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.text.selection.SelectionMagnifierKt$rememberAnimatedMagnifierPosition$1$1$2$1", f = "SelectionMagnifier.kt", l = {R.styleable.AppCompatTheme_seekBarStyle}, m = "invokeSuspend", v = 1)
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
            static final class C0869a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                int f55893a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ i2.b<u4.e, i2.p> f55894b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ long f55895c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0869a(i2.b<u4.e, i2.p> bVar, long j11, Continuation<? super C0869a> continuation) {
                    super(2, continuation);
                    this.f55894b = bVar;
                    this.f55895c = j11;
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
                    return new C0869a(this.f55894b, this.f55895c, continuation);
                }

                @Override // z30.p
                public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
                    return ((C0869a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Object invokeSuspend(Object obj) {
                    Object objF = q30.b.f();
                    int i11 = this.f55893a;
                    if (i11 == 0) {
                        l30.v.b(obj);
                        i2.b<u4.e, i2.p> bVar = this.f55894b;
                        u4.e eVarD = u4.e.d(this.f55895c);
                        i2.m1<u4.e> m1VarL = o1.l();
                        this.f55893a = 1;
                        if (i2.b.h(bVar, eVarD, m1VarL, null, null, this, 12, null) == objF) {
                            return objF;
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        l30.v.b(obj);
                    }
                    return l30.j0.f45804a;
                }
            }

            C0868a(i2.b<u4.e, i2.p> bVar, f70.o0 o0Var) {
                this.f55891a = bVar;
                this.f55892b = o0Var;
            }

            public final Object c(long j11, Continuation<? super l30.j0> continuation) {
                if ((this.f55891a.q().getPackedValue() & 9223372034707292159L) == 9205357640488583168L || (j11 & 9223372034707292159L) == 9205357640488583168L || Float.intBitsToFloat((int) (this.f55891a.q().getPackedValue() & 4294967295L)) == Float.intBitsToFloat((int) (j11 & 4294967295L))) {
                    Object objX = this.f55891a.x(u4.e.d(j11), continuation);
                    return objX == q30.b.f() ? objX : l30.j0.f45804a;
                }
                f70.k.d(this.f55892b, null, null, new C0869a(this.f55891a, j11, null), 3, null);
                return l30.j0.f45804a;
            }

            @Override // i70.h
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return c(((u4.e) obj).getPackedValue(), continuation);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(InterfaceC3928t5<u4.e> interfaceC3928t5, i2.b<u4.e, i2.p> bVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f55889c = interfaceC3928t5;
            this.f55890d = bVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final u4.e l(InterfaceC3928t5 interfaceC3928t5) {
            return u4.e.d(o1.n(interfaceC3928t5));
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f55889c, this.f55890d, continuation);
            aVar.f55888b = obj;
            return aVar;
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f55887a;
            if (i11 == 0) {
                l30.v.b(obj);
                f70.o0 o0Var = (f70.o0) this.f55888b;
                final InterfaceC3928t5<u4.e> interfaceC3928t5 = this.f55889c;
                i70.g gVarQ = C3837g5.q(new z30.a() { // from class: o3.n1
                    @Override // z30.a
                    public final Object invoke() {
                        return o1.a.l(interfaceC3928t5);
                    }
                });
                C0868a c0868a = new C0868a(this.f55890d, o0Var);
                this.f55887a = 1;
                if (gVarQ.collect(c0868a, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            return l30.j0.f45804a;
        }
    }

    static {
        long jE = u4.e.e((((long) Float.floatToRawIntBits(0.01f)) << 32) | (((long) Float.floatToRawIntBits(0.01f)) & 4294967295L));
        f55885c = jE;
        f55886d = new i2.m1<>(0.0f, 0.0f, u4.e.d(jE), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i2.p e(u4.e eVar) {
        return (eVar.getPackedValue() & 9223372034707292159L) != 9205357640488583168L ? new i2.p(Float.intBitsToFloat((int) (eVar.getPackedValue() >> 32)), Float.intBitsToFloat((int) (eVar.getPackedValue() & 4294967295L))) : f55883a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u4.e f(i2.p pVar) {
        float v12 = pVar.getV1();
        float v22 = pVar.getV2();
        return u4.e.d(u4.e.e((((long) Float.floatToRawIntBits(v12)) << 32) | (((long) Float.floatToRawIntBits(v22)) & 4294967295L)));
    }

    public static final o4.m h(o4.m mVar, final z30.a<u4.e> aVar, final z30.l<? super z30.a<u4.e>, ? extends o4.m> lVar) {
        return o4.k.c(mVar, null, new z30.q() { // from class: o3.l1
            @Override // z30.q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return o1.i(aVar, lVar, (o4.m) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
            }
        }, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final o4.m i(z30.a aVar, z30.l lVar, o4.m mVar, InterfaceC3901q interfaceC3901q, int i11) {
        interfaceC3901q.Y(759876635);
        if (C3804c0.m()) {
            C3804c0.q(759876635, i11, -1, "androidx.compose.foundation.text.selection.animatedSelectionMagnifier.<anonymous> (SelectionMagnifier.kt:64)");
        }
        final InterfaceC3928t5<u4.e> interfaceC3928t5M = m(aVar, interfaceC3901q, 0);
        boolean zX = interfaceC3901q.X(interfaceC3928t5M);
        Object objE = interfaceC3901q.E();
        if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
            objE = new z30.a() { // from class: o3.m1
                @Override // z30.a
                public final Object invoke() {
                    return o1.k(interfaceC3928t5M);
                }
            };
            interfaceC3901q.w(objE);
        }
        o4.m mVar2 = (o4.m) lVar.invoke((z30.a) objE);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        interfaceC3901q.R();
        return mVar2;
    }

    private static final long j(InterfaceC3928t5<u4.e> interfaceC3928t5) {
        return interfaceC3928t5.getValue().getPackedValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u4.e k(InterfaceC3928t5 interfaceC3928t5) {
        return u4.e.d(j(interfaceC3928t5));
    }

    public static final i2.m1<u4.e> l() {
        return f55886d;
    }

    private static final InterfaceC3928t5<u4.e> m(z30.a<u4.e> aVar, InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(-1589795249, i11, -1, "androidx.compose.foundation.text.selection.rememberAnimatedMagnifierPosition (SelectionMagnifier.kt:73)");
        }
        Object objE = interfaceC3901q.E();
        InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
        if (objE == companion.a()) {
            objE = C3837g5.e(aVar);
            interfaceC3901q.w(objE);
        }
        InterfaceC3928t5 interfaceC3928t5 = (InterfaceC3928t5) objE;
        Object objE2 = interfaceC3901q.E();
        if (objE2 == companion.a()) {
            Object bVar = new i2.b(u4.e.d(n(interfaceC3928t5)), f55884b, u4.e.d(f55885c), null, 8, null);
            interfaceC3901q.w(bVar);
            objE2 = bVar;
        }
        i2.b bVar2 = (i2.b) objE2;
        l30.j0 j0Var = l30.j0.f45804a;
        boolean zG = interfaceC3901q.G(bVar2);
        Object objE3 = interfaceC3901q.E();
        if (zG || objE3 == companion.a()) {
            objE3 = new a(interfaceC3928t5, bVar2, null);
            interfaceC3901q.w(objE3);
        }
        C3833g1.f(j0Var, (z30.p) objE3, interfaceC3901q, 6);
        InterfaceC3928t5<u4.e> interfaceC3928t5I = bVar2.i();
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return interfaceC3928t5I;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long n(InterfaceC3928t5<u4.e> interfaceC3928t5) {
        return interfaceC3928t5.getValue().getPackedValue();
    }
}
