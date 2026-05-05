package kotlin;

import com.adyen.threeds2.R;
import i2.a2;
import i2.k;
import i2.l;
import kotlin.C2526c2;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.k0;
import l30.j0;
import l30.v;
import n2.b2;
import z30.p;

/* JADX INFO: renamed from: p2.c2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ScrollExtensions.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a,\u0010\u0005\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003H\u0086@¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001c\u0010\u0007\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0086@¢\u0006\u0004\b\u0007\u0010\b\u001a\u001e\u0010\f\u001a\u00020\u000b*\u00020\u00002\b\b\u0002\u0010\n\u001a\u00020\tH\u0086@¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lp2/u2;", "", "value", "Li2/k;", "animationSpec", "a", "(Lp2/u2;FLi2/k;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "c", "(Lp2/u2;FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ln2/b2;", "scrollPriority", "Ll30/j0;", "d", "(Lp2/u2;Ln2/b2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "foundation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2526c2 {

    /* JADX INFO: renamed from: p2.c2$a */
    /* JADX INFO: compiled from: ScrollExtensions.kt */
    @f(c = "androidx.compose.foundation.gestures.ScrollExtensionsKt", f = "ScrollExtensions.kt", l = {40}, m = "animateScrollBy", v = 1)
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f59521a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f59522b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f59523c;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f59522b = obj;
            this.f59523c |= Integer.MIN_VALUE;
            return C2526c2.a(null, 0.0f, null, this);
        }
    }

    /* JADX INFO: renamed from: p2.c2$b */
    /* JADX INFO: compiled from: ScrollExtensions.kt */
    @f(c = "androidx.compose.foundation.gestures.ScrollExtensionsKt$animateScrollBy$2", f = "ScrollExtensions.kt", l = {41}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lp2/f2;", "Ll30/j0;", "<anonymous>", "(Lp2/f2;)V"}, k = 3, mv = {2, 0, 0})
    static final class b extends m implements p<InterfaceC2541f2, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f59524a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f59525b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ float f59526c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ k<Float> f59527d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ k0 f59528e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(float f11, k<Float> kVar, k0 k0Var, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f59526c = f11;
            this.f59527d = kVar;
            this.f59528e = k0Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final j0 m(k0 k0Var, InterfaceC2541f2 interfaceC2541f2, float f11, float f12) {
            float f13 = k0Var.f45119a;
            k0Var.f45119a = f13 + interfaceC2541f2.d(f11 - f13);
            return j0.f45804a;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f59526c, this.f59527d, this.f59528e, continuation);
            bVar.f59525b = obj;
            return bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f59524a;
            if (i11 == 0) {
                v.b(obj);
                final InterfaceC2541f2 interfaceC2541f2 = (InterfaceC2541f2) this.f59525b;
                float f11 = this.f59526c;
                k<Float> kVar = this.f59527d;
                final k0 k0Var = this.f59528e;
                p pVar = new p() { // from class: p2.d2
                    @Override // z30.p
                    public final Object invoke(Object obj2, Object obj3) {
                        return C2526c2.b.m(k0Var, interfaceC2541f2, ((Float) obj2).floatValue(), ((Float) obj3).floatValue());
                    }
                };
                this.f59524a = 1;
                if (a2.m(0.0f, f11, 0.0f, kVar, pVar, this, 4, null) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
            }
            return j0.f45804a;
        }

        @Override // z30.p
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2541f2 interfaceC2541f2, Continuation<? super j0> continuation) {
            return ((b) create(interfaceC2541f2, continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: p2.c2$c */
    /* JADX INFO: compiled from: ScrollExtensions.kt */
    @f(c = "androidx.compose.foundation.gestures.ScrollExtensionsKt", f = "ScrollExtensions.kt", l = {R.styleable.AppCompatTheme_listPreferredItemPaddingLeft}, m = "scrollBy", v = 1)
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class c extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f59529a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f59530b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f59531c;

        c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f59530b = obj;
            this.f59531c |= Integer.MIN_VALUE;
            return C2526c2.c(null, 0.0f, this);
        }
    }

    /* JADX INFO: renamed from: p2.c2$d */
    /* JADX INFO: compiled from: ScrollExtensions.kt */
    @f(c = "androidx.compose.foundation.gestures.ScrollExtensionsKt$scrollBy$2", f = "ScrollExtensions.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lp2/f2;", "Ll30/j0;", "<anonymous>", "(Lp2/f2;)V"}, k = 3, mv = {2, 0, 0})
    static final class d extends m implements p<InterfaceC2541f2, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f59532a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f59533b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ k0 f59534c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ float f59535d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(k0 k0Var, float f11, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f59534c = k0Var;
            this.f59535d = f11;
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2541f2 interfaceC2541f2, Continuation<? super j0> continuation) {
            return ((d) create(interfaceC2541f2, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            d dVar = new d(this.f59534c, this.f59535d, continuation);
            dVar.f59533b = obj;
            return dVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f59532a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            InterfaceC2541f2 interfaceC2541f2 = (InterfaceC2541f2) this.f59533b;
            this.f59534c.f45119a = interfaceC2541f2.d(this.f59535d);
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: p2.c2$e */
    /* JADX INFO: compiled from: ScrollExtensions.kt */
    @f(c = "androidx.compose.foundation.gestures.ScrollExtensionsKt$stopScroll$2", f = "ScrollExtensions.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lp2/f2;", "Ll30/j0;", "<anonymous>", "(Lp2/f2;)V"}, k = 3, mv = {2, 0, 0})
    static final class e extends m implements p<InterfaceC2541f2, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f59536a;

        e(Continuation<? super e> continuation) {
            super(2, continuation);
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2541f2 interfaceC2541f2, Continuation<? super j0> continuation) {
            return ((e) create(interfaceC2541f2, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new e(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f59536a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            return j0.f45804a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object a(kotlin.InterfaceC2607u2 r7, float r8, i2.k<java.lang.Float> r9, kotlin.coroutines.Continuation<? super java.lang.Float> r10) {
        /*
            boolean r0 = r10 instanceof kotlin.C2526c2.a
            if (r0 == 0) goto L14
            r0 = r10
            p2.c2$a r0 = (kotlin.C2526c2.a) r0
            int r1 = r0.f59523c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.f59523c = r1
        L12:
            r4 = r0
            goto L1a
        L14:
            p2.c2$a r0 = new p2.c2$a
            r0.<init>(r10)
            goto L12
        L1a:
            java.lang.Object r10 = r4.f59522b
            java.lang.Object r0 = q30.b.f()
            int r1 = r4.f59523c
            r2 = 1
            if (r1 == 0) goto L37
            if (r1 != r2) goto L2f
            java.lang.Object r7 = r4.f59521a
            kotlin.jvm.internal.k0 r7 = (kotlin.jvm.internal.k0) r7
            l30.v.b(r10)
            goto L55
        L2f:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L37:
            l30.v.b(r10)
            kotlin.jvm.internal.k0 r10 = new kotlin.jvm.internal.k0
            r10.<init>()
            p2.c2$b r3 = new p2.c2$b
            r1 = 0
            r3.<init>(r8, r9, r10, r1)
            r4.f59521a = r10
            r4.f59523c = r2
            r2 = 0
            r5 = 1
            r6 = 0
            r1 = r7
            java.lang.Object r7 = kotlin.InterfaceC2607u2.a(r1, r2, r3, r4, r5, r6)
            if (r7 != r0) goto L54
            return r0
        L54:
            r7 = r10
        L55:
            float r7 = r7.f45119a
            java.lang.Float r7 = kotlin.coroutines.jvm.internal.b.c(r7)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C2526c2.a(p2.u2, float, i2.k, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static /* synthetic */ Object b(InterfaceC2607u2 interfaceC2607u2, float f11, k kVar, Continuation continuation, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            kVar = l.j(0.0f, 0.0f, null, 7, null);
        }
        return a(interfaceC2607u2, f11, kVar, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object c(kotlin.InterfaceC2607u2 r7, float r8, kotlin.coroutines.Continuation<? super java.lang.Float> r9) {
        /*
            boolean r0 = r9 instanceof kotlin.C2526c2.c
            if (r0 == 0) goto L14
            r0 = r9
            p2.c2$c r0 = (kotlin.C2526c2.c) r0
            int r1 = r0.f59531c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.f59531c = r1
        L12:
            r4 = r0
            goto L1a
        L14:
            p2.c2$c r0 = new p2.c2$c
            r0.<init>(r9)
            goto L12
        L1a:
            java.lang.Object r9 = r4.f59530b
            java.lang.Object r0 = q30.b.f()
            int r1 = r4.f59531c
            r2 = 1
            if (r1 == 0) goto L37
            if (r1 != r2) goto L2f
            java.lang.Object r7 = r4.f59529a
            kotlin.jvm.internal.k0 r7 = (kotlin.jvm.internal.k0) r7
            l30.v.b(r9)
            goto L55
        L2f:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L37:
            l30.v.b(r9)
            kotlin.jvm.internal.k0 r9 = new kotlin.jvm.internal.k0
            r9.<init>()
            p2.c2$d r3 = new p2.c2$d
            r1 = 0
            r3.<init>(r9, r8, r1)
            r4.f59529a = r9
            r4.f59531c = r2
            r2 = 0
            r5 = 1
            r6 = 0
            r1 = r7
            java.lang.Object r7 = kotlin.InterfaceC2607u2.a(r1, r2, r3, r4, r5, r6)
            if (r7 != r0) goto L54
            return r0
        L54:
            r7 = r9
        L55:
            float r7 = r7.f45119a
            java.lang.Float r7 = kotlin.coroutines.jvm.internal.b.c(r7)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C2526c2.c(p2.u2, float, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final Object d(InterfaceC2607u2 interfaceC2607u2, b2 b2Var, Continuation<? super j0> continuation) {
        Object objD = interfaceC2607u2.d(b2Var, new e(null), continuation);
        return objD == q30.b.f() ? objD : j0.f45804a;
    }

    public static /* synthetic */ Object e(InterfaceC2607u2 interfaceC2607u2, b2 b2Var, Continuation continuation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            b2Var = b2.Default;
        }
        return d(interfaceC2607u2, b2Var, continuation);
    }
}
