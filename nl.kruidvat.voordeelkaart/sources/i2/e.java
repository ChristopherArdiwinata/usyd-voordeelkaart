package i2;

import com.adyen.threeds2.R;
import kotlin.C3804c0;
import kotlin.C3833g1;
import kotlin.C3837g5;
import kotlin.C3886n5;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: AnimateAsState.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aY\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00000\n2\u0006\u0010\u0001\u001a\u00020\u00002\u000e\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00000\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H\u0007¢\u0006\u0004\b\u000b\u0010\f\u001aO\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\n2\u0006\u0010\u0001\u001a\u00020\r2\u000e\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\r0\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u007f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\n\"\u0004\b\u0000\u0010\u0010\"\b\b\u0001\u0010\u0012*\u00020\u00112\u0006\u0010\u0001\u001a\u00028\u00002\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00132\u000e\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00018\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H\u0007¢\u0006\u0004\b\u0015\u0010\u0016\"\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00000\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019\"\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\r0\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0019\"\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u0019\"\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0019\"\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0019\"\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020$0\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0019\"\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020&0\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010\u0019\"\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020)0\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010\u0019¨\u0006.²\u0006 \u0010,\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\"\u0004\b\u0000\u0010\u00108\nX\u008a\u0084\u0002²\u0006\u0018\u0010-\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u00108\nX\u008a\u0084\u0002"}, d2 = {"", "targetValue", "Li2/k;", "animationSpec", "visibilityThreshold", "", "label", "Lkotlin/Function1;", "Ll30/j0;", "finishedListener", "Lz3/t5;", "e", "(FLi2/k;FLjava/lang/String;Lz30/l;Lz3/q;II)Lz3/t5;", "Ll6/i;", "d", "(FLi2/k;Ljava/lang/String;Lz30/l;Lz3/q;II)Lz3/t5;", "T", "Li2/s;", "V", "Li2/u2;", "typeConverter", "f", "(Ljava/lang/Object;Li2/u2;Li2/k;Ljava/lang/Object;Ljava/lang/String;Lz30/l;Lz3/q;II)Lz3/t5;", "Li2/m1;", "a", "Li2/m1;", "defaultAnimation", "b", "dpDefaultSpring", "Lu4/k;", "c", "sizeDefaultSpring", "Lu4/e;", "offsetDefaultSpring", "Lu4/g;", "rectDefaultSpring", "", "intDefaultSpring", "Ll6/o;", "g", "intOffsetDefaultSpring", "Ll6/s;", "h", "intSizeDefaultSpring", "listener", "animSpec", "animation-core"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final m1<Float> f36086a = l.j(0.0f, 0.0f, null, 7, null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final m1<l6.i> f36087b = l.j(0.0f, 0.0f, l6.i.d(c4.a(l6.i.INSTANCE)), 3, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final m1<u4.k> f36088c = l.j(0.0f, 0.0f, u4.k.c(c4.f(u4.k.INSTANCE)), 3, null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final m1<u4.e> f36089d = l.j(0.0f, 0.0f, u4.e.d(c4.e(u4.e.INSTANCE)), 3, null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final m1<u4.g> f36090e = l.j(0.0f, 0.0f, c4.g(u4.g.INSTANCE), 3, null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final m1<Integer> f36091f = l.j(0.0f, 0.0f, Integer.valueOf(c4.b(kotlin.jvm.internal.r.f45127a)), 3, null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final m1<l6.o> f36092g = l.j(0.0f, 0.0f, l6.o.c(c4.c(l6.o.INSTANCE)), 3, null);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final m1<l6.s> f36093h = l.j(0.0f, 0.0f, l6.s.b(c4.d(l6.s.INSTANCE)), 3, null);

    /* JADX INFO: compiled from: AnimateAsState.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.animation.core.AnimateAsStateKt$animateValueAsState$3$1", f = "AnimateAsState.kt", l = {418}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f36094a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f36095b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private /* synthetic */ Object f36096c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ h70.g<T> f36097d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ b<T, V> f36098e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ InterfaceC3928t5<k<T>> f36099f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ InterfaceC3928t5<z30.l<T, l30.j0>> f36100g;

        /* JADX INFO: renamed from: i2.e$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AnimateAsState.kt */
        @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.animation.core.AnimateAsStateKt$animateValueAsState$3$1$1", f = "AnimateAsState.kt", l = {427}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
        static final class C0504a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f36101a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ T f36102b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ b<T, V> f36103c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ InterfaceC3928t5<k<T>> f36104d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ InterfaceC3928t5<z30.l<T, l30.j0>> f36105e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            C0504a(T t11, b<T, V> bVar, InterfaceC3928t5<? extends k<T>> interfaceC3928t5, InterfaceC3928t5<? extends z30.l<? super T, l30.j0>> interfaceC3928t52, Continuation<? super C0504a> continuation) {
                super(2, continuation);
                this.f36102b = t11;
                this.f36103c = bVar;
                this.f36104d = interfaceC3928t5;
                this.f36105e = interfaceC3928t52;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
                return new C0504a(this.f36102b, this.f36103c, this.f36104d, this.f36105e, continuation);
            }

            @Override // z30.p
            public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
                return ((C0504a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                C0504a c0504a;
                Object objF = q30.b.f();
                int i11 = this.f36101a;
                if (i11 == 0) {
                    l30.v.b(obj);
                    if (kotlin.jvm.internal.s.e(this.f36102b, this.f36103c.n())) {
                        return l30.j0.f45804a;
                    }
                    b<T, V> bVar = this.f36103c;
                    T t11 = this.f36102b;
                    k kVarH = e.h(this.f36104d);
                    this.f36101a = 1;
                    c0504a = this;
                    if (b.h(bVar, t11, kVarH, null, null, c0504a, 12, null) == objF) {
                        return objF;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    l30.v.b(obj);
                    c0504a = this;
                }
                z30.l lVarG = e.g(c0504a.f36105e);
                if (lVarG != null) {
                    lVarG.invoke(c0504a.f36103c.q());
                }
                return l30.j0.f45804a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(h70.g<T> gVar, b<T, V> bVar, InterfaceC3928t5<? extends k<T>> interfaceC3928t5, InterfaceC3928t5<? extends z30.l<? super T, l30.j0>> interfaceC3928t52, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f36097d = gVar;
            this.f36098e = bVar;
            this.f36099f = interfaceC3928t5;
            this.f36100g = interfaceC3928t52;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f36097d, this.f36098e, this.f36099f, this.f36100g, continuation);
            aVar.f36096c = obj;
            return aVar;
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x0039 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:14:0x0042  */
        /* JADX WARN: Removed duplicated region for block: B:19:0x006a  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0037 -> B:12:0x003a). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                r11 = this;
                java.lang.Object r0 = q30.b.f()
                int r1 = r11.f36095b
                r2 = 1
                if (r1 == 0) goto L1f
                if (r1 != r2) goto L17
                java.lang.Object r1 = r11.f36094a
                h70.i r1 = (h70.i) r1
                java.lang.Object r3 = r11.f36096c
                f70.o0 r3 = (f70.o0) r3
                l30.v.b(r12)
                goto L3a
            L17:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r0)
                throw r12
            L1f:
                l30.v.b(r12)
                java.lang.Object r12 = r11.f36096c
                f70.o0 r12 = (f70.o0) r12
                h70.g<T> r1 = r11.f36097d
                h70.i r1 = r1.iterator()
                r3 = r12
            L2d:
                r11.f36096c = r3
                r11.f36094a = r1
                r11.f36095b = r2
                java.lang.Object r12 = r1.a(r11)
                if (r12 != r0) goto L3a
                return r0
            L3a:
                java.lang.Boolean r12 = (java.lang.Boolean) r12
                boolean r12 = r12.booleanValue()
                if (r12 == 0) goto L6a
                java.lang.Object r12 = r1.next()
                h70.g<T> r4 = r11.f36097d
                java.lang.Object r4 = r4.c()
                java.lang.Object r4 = h70.k.f(r4)
                if (r4 != 0) goto L54
                r6 = r12
                goto L55
            L54:
                r6 = r4
            L55:
                i2.e$a$a r5 = new i2.e$a$a
                i2.b<T, V> r7 = r11.f36098e
                z3.t5<i2.k<T>> r8 = r11.f36099f
                z3.t5<z30.l<T, l30.j0>> r9 = r11.f36100g
                r10 = 0
                r5.<init>(r6, r7, r8, r9, r10)
                r7 = 3
                r8 = 0
                r4 = 0
                r6 = r5
                r5 = 0
                f70.i.d(r3, r4, r5, r6, r7, r8)
                goto L2d
            L6a:
                l30.j0 r12 = l30.j0.f45804a
                return r12
            */
            throw new UnsupportedOperationException("Method not decompiled: i2.e.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public static final InterfaceC3928t5<l6.i> d(float f11, k<l6.i> kVar, String str, z30.l<? super l6.i, l30.j0> lVar, InterfaceC3901q interfaceC3901q, int i11, int i12) {
        if ((i12 & 2) != 0) {
            kVar = f36087b;
        }
        k<l6.i> kVar2 = kVar;
        if ((i12 & 4) != 0) {
            str = "DpAnimation";
        }
        String str2 = str;
        if ((i12 & 8) != 0) {
            lVar = null;
        }
        z30.l<? super l6.i, l30.j0> lVar2 = lVar;
        if (C3804c0.m()) {
            C3804c0.q(-1407150062, i11, -1, "androidx.compose.animation.core.animateDpAsState (AnimateAsState.kt:111)");
        }
        int i13 = i11 << 6;
        InterfaceC3928t5<l6.i> interfaceC3928t5F = f(l6.i.d(f11), o3.N(l6.i.INSTANCE), kVar2, null, str2, lVar2, interfaceC3901q, (i11 & 14) | ((i11 << 3) & 896) | (57344 & i13) | (i13 & 458752), 8);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return interfaceC3928t5F;
    }

    public static final InterfaceC3928t5<Float> e(float f11, k<Float> kVar, float f12, String str, z30.l<? super Float, l30.j0> lVar, InterfaceC3901q interfaceC3901q, int i11, int i12) {
        if ((i12 & 2) != 0) {
            kVar = f36086a;
        }
        if ((i12 & 4) != 0) {
            f12 = 0.01f;
        }
        if ((i12 & 8) != 0) {
            str = "FloatAnimation";
        }
        String str2 = str;
        z30.l<? super Float, l30.j0> lVar2 = (i12 & 16) != 0 ? null : lVar;
        if (C3804c0.m()) {
            C3804c0.q(668842840, i11, -1, "androidx.compose.animation.core.animateFloatAsState (AnimateAsState.kt:67)");
        }
        if (kVar == f36086a) {
            interfaceC3901q.Y(1144089983);
            boolean z11 = (((i11 & 896) ^ 384) > 256 && interfaceC3901q.c(f12)) || (i11 & 384) == 256;
            Object objE = interfaceC3901q.E();
            if (z11 || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = l.j(0.0f, 0.0f, Float.valueOf(f12), 3, null);
                interfaceC3901q.w(objE);
            }
            kVar = (m1) objE;
            interfaceC3901q.R();
        } else {
            interfaceC3901q.Y(1144199909);
            interfaceC3901q.R();
        }
        k<Float> kVar2 = kVar;
        Float fValueOf = Float.valueOf(f11);
        u2<Float, o> u2VarL = o3.L(kotlin.jvm.internal.l.f45120a);
        Float fValueOf2 = Float.valueOf(f12);
        int i13 = i11 << 3;
        InterfaceC3928t5<Float> interfaceC3928t5F = f(fValueOf, u2VarL, kVar2, fValueOf2, str2, lVar2, interfaceC3901q, (i11 & 14) | (i13 & 7168) | (57344 & i13) | (i13 & 458752), 0);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return interfaceC3928t5F;
    }

    public static final <T, V extends s> InterfaceC3928t5<T> f(final T t11, u2<T, V> u2Var, k<T> kVar, T t12, String str, z30.l<? super T, l30.j0> lVar, InterfaceC3901q interfaceC3901q, int i11, int i12) {
        k<T> kVarI;
        h70.g gVar;
        if ((i12 & 4) != 0) {
            Object objE = interfaceC3901q.E();
            if (objE == InterfaceC3901q.INSTANCE.a()) {
                objE = l.j(0.0f, 0.0f, null, 7, null);
                interfaceC3901q.w(objE);
            }
            kVarI = (m1) objE;
        } else {
            kVarI = kVar;
        }
        T t13 = (i12 & 8) != 0 ? null : t12;
        String str2 = (i12 & 16) != 0 ? "ValueAnimation" : str;
        z30.l<? super T, l30.j0> lVar2 = (i12 & 32) != 0 ? null : lVar;
        if (C3804c0.m()) {
            C3804c0.q(-1994373980, i11, -1, "androidx.compose.animation.core.animateValueAsState (AnimateAsState.kt:395)");
        }
        Object objE2 = interfaceC3901q.E();
        InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
        if (objE2 == companion.a()) {
            objE2 = C3886n5.e(null, null, 2, null);
            interfaceC3901q.w(objE2);
        }
        InterfaceC3848i2 interfaceC3848i2 = (InterfaceC3848i2) objE2;
        Object objE3 = interfaceC3901q.E();
        if (objE3 == companion.a()) {
            objE3 = new b(t11, u2Var, t13, str2);
            interfaceC3901q.w(objE3);
        }
        b bVar = (b) objE3;
        InterfaceC3928t5 interfaceC3928t5P = C3837g5.p(lVar2, interfaceC3901q, (i11 >> 15) & 14);
        if (t13 != null && (kVarI instanceof m1)) {
            m1 m1Var = (m1) kVarI;
            if (!kotlin.jvm.internal.s.e(m1Var.h(), t13)) {
                kVarI = l.i(m1Var.getDampingRatio(), m1Var.getStiffness(), t13);
            }
        }
        InterfaceC3928t5 interfaceC3928t5P2 = C3837g5.p(kVarI, interfaceC3901q, 0);
        Object objE4 = interfaceC3901q.E();
        if (objE4 == companion.a()) {
            objE4 = h70.j.b(-1, null, null, 6, null);
            interfaceC3901q.w(objE4);
        }
        final h70.g gVar2 = (h70.g) objE4;
        boolean zG = ((((i11 & 14) ^ 6) > 4 && interfaceC3901q.G(t11)) || (i11 & 6) == 4) | interfaceC3901q.G(gVar2);
        Object objE5 = interfaceC3901q.E();
        if (zG || objE5 == companion.a()) {
            objE5 = new z30.a() { // from class: i2.d
                @Override // z30.a
                public final Object invoke() {
                    return e.i(gVar2, t11);
                }
            };
            interfaceC3901q.w(objE5);
        }
        C3833g1.h((z30.a) objE5, interfaceC3901q, 0);
        boolean zG2 = interfaceC3901q.G(gVar2) | interfaceC3901q.G(bVar) | interfaceC3901q.X(interfaceC3928t5P2) | interfaceC3901q.X(interfaceC3928t5P);
        Object objE6 = interfaceC3901q.E();
        if (zG2 || objE6 == companion.a()) {
            gVar = gVar2;
            Object aVar = new a(gVar, bVar, interfaceC3928t5P2, interfaceC3928t5P, null);
            interfaceC3901q.w(aVar);
            objE6 = aVar;
        } else {
            gVar = gVar2;
        }
        C3833g1.f(gVar, (z30.p) objE6, interfaceC3901q, 0);
        InterfaceC3928t5<T> interfaceC3928t5I = (InterfaceC3928t5) interfaceC3848i2.getValue();
        if (interfaceC3928t5I == null) {
            interfaceC3928t5I = bVar.i();
        }
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return interfaceC3928t5I;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <T> z30.l<T, l30.j0> g(InterfaceC3928t5<? extends z30.l<? super T, l30.j0>> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <T> k<T> h(InterfaceC3928t5<? extends k<T>> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 i(h70.g gVar, Object obj) {
        gVar.a(obj);
        return l30.j0.f45804a;
    }
}
