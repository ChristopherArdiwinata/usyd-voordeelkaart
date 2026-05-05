package kotlin;

import b6.FontWeight;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.product.Product;
import ee0.l0;
import f70.k;
import f70.o0;
import java.util.List;
import kotlin.AbstractC3745h1;
import kotlin.C3126q1;
import kotlin.C3353j2;
import kotlin.C3423nc;
import kotlin.C3735e0;
import kotlin.C3757l1;
import kotlin.C3804c0;
import kotlin.C3833g1;
import kotlin.C3873m;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3764o;
import kotlin.InterfaceC3777u0;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.v;
import n5.g;
import o4.e;
import o4.m;
import p30.i;
import t2.a4;
import t2.e3;
import t2.f0;
import t2.j;
import t2.x3;
import t2.x4;
import u5.g0;
import u5.i0;
import u5.w;
import v4.r1;
import z30.l;
import z30.p;
import z30.r;

/* JADX INFO: renamed from: qd0.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BottomSheetGalleryImage.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\u001a3\u0010\u0007\u001a\u00020\u00052\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a)\u0010\f\u001a\u00020\u00052\n\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u00002\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"", "galleryIndex", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "product", "Lkotlin/Function0;", "Ll30/j0;", "onClose", "l", "(Ljava/lang/Integer;Lcom/ovolab/asw/consumer2/network/model/product/Product;Lz30/a;Lz3/q;II)V", "", "", "images", "p", "(Ljava/lang/Integer;Ljava/util/List;Lz3/q;II)V", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2911x {

    /* JADX INFO: renamed from: qd0.x$a */
    /* JADX INFO: compiled from: BottomSheetGalleryImage.kt */
    @f(c = "nl.kruidvat.customer.app.ui.productdetail.composable.bottomsheet.BottomSheetGalleryImageKt$BottomSheetGalleryImageContent$1$3$1", f = "BottomSheetGalleryImage.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f62997a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ o0 f62998b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ AbstractC3745h1 f62999c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ AbstractC3745h1 f63000d;

        /* JADX INFO: renamed from: qd0.x$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: BottomSheetGalleryImage.kt */
        @f(c = "nl.kruidvat.customer.app.ui.productdetail.composable.bottomsheet.BottomSheetGalleryImageKt$BottomSheetGalleryImageContent$1$3$1$1", f = "BottomSheetGalleryImage.kt", l = {R.styleable.AppCompatTheme_windowFixedHeightMajor, R.styleable.AppCompatTheme_windowFixedHeightMinor}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
        static final class C0977a extends m implements p<o0, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f63001a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ AbstractC3745h1 f63002b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ AbstractC3745h1 f63003c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0977a(AbstractC3745h1 abstractC3745h1, AbstractC3745h1 abstractC3745h12, Continuation<? super C0977a> continuation) {
                super(2, continuation);
                this.f63002b = abstractC3745h1;
                this.f63003c = abstractC3745h12;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                return new C0977a(this.f63002b, this.f63003c, continuation);
            }

            @Override // z30.p
            public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
                return ((C0977a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
            }

            /* JADX WARN: Code restructure failed: missing block: B:14:0x003f, code lost:
            
                if (kotlin.AbstractC3745h1.p(r3, r4, 0.0f, null, r10, 6, null) == r0) goto L15;
             */
            @Override // kotlin.coroutines.jvm.internal.a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r11) {
                /*
                    r10 = this;
                    java.lang.Object r0 = q30.b.f()
                    int r1 = r10.f63001a
                    r2 = 2
                    r3 = 1
                    if (r1 == 0) goto L1e
                    if (r1 == r3) goto L1a
                    if (r1 != r2) goto L12
                    l30.v.b(r11)
                    goto L42
                L12:
                    java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r11.<init>(r0)
                    throw r11
                L1a:
                    l30.v.b(r11)
                    goto L2c
                L1e:
                    l30.v.b(r11)
                    r10.f63001a = r3
                    r3 = 50
                    java.lang.Object r11 = f70.y0.b(r3, r10)
                    if (r11 != r0) goto L2c
                    goto L41
                L2c:
                    y2.h1 r3 = r10.f63002b
                    y2.h1 r11 = r10.f63003c
                    int r4 = r11.A()
                    r10.f63001a = r2
                    r5 = 0
                    r6 = 0
                    r8 = 6
                    r9 = 0
                    r7 = r10
                    java.lang.Object r11 = kotlin.AbstractC3745h1.p(r3, r4, r5, r6, r7, r8, r9)
                    if (r11 != r0) goto L42
                L41:
                    return r0
                L42:
                    l30.j0 r11 = l30.j0.f45804a
                    return r11
                */
                throw new UnsupportedOperationException("Method not decompiled: kotlin.C2911x.a.C0977a.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(o0 o0Var, AbstractC3745h1 abstractC3745h1, AbstractC3745h1 abstractC3745h12, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f62998b = o0Var;
            this.f62999c = abstractC3745h1;
            this.f63000d = abstractC3745h12;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new a(this.f62998b, this.f62999c, this.f63000d, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f62997a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            k.d(this.f62998b, null, null, new C0977a(this.f62999c, this.f63000d, null), 3, null);
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: qd0.x$b */
    /* JADX INFO: compiled from: BottomSheetGalleryImage.kt */
    @f(c = "nl.kruidvat.customer.app.ui.productdetail.composable.bottomsheet.BottomSheetGalleryImageKt$BottomSheetGalleryImageContent$1$4$2$1$1", f = "BottomSheetGalleryImage.kt", l = {147}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class b extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f63004a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ AbstractC3745h1 f63005b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f63006c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(AbstractC3745h1 abstractC3745h1, int i11, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f63005b = abstractC3745h1;
            this.f63006c = i11;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new b(this.f63005b, this.f63006c, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f63004a;
            if (i11 == 0) {
                v.b(obj);
                AbstractC3745h1 abstractC3745h1 = this.f63005b;
                int i12 = this.f63006c;
                this.f63004a = 1;
                if (AbstractC3745h1.p(abstractC3745h1, i12, 0.0f, null, this, 6, null) == objF) {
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
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x013f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void l(final java.lang.Integer r11, com.ovolab.asw.consumer2.network.model.product.Product r12, final z30.a<l30.j0> r13, kotlin.InterfaceC3901q r14, final int r15, final int r16) {
        /*
            Method dump skipped, instruction units count: 412
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C2911x.l(java.lang.Integer, com.ovolab.asw.consumer2.network.model.product.Product, z30.a, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 m(Integer num, Product product, z30.a aVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        l(num, product, aVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 n(Integer num, List list, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1480600709, i11, -1, "nl.kruidvat.customer.app.ui.productdetail.composable.bottomsheet.BottomSheetGalleryImage.<anonymous> (BottomSheetGalleryImage.kt:72)");
            }
            p(num, list, interfaceC3901q, 0, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 o(Integer num, Product product, z30.a aVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        l(num, product, aVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    public static final void p(Integer num, final List<String> list, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        final Integer num2;
        int i13;
        final List<String> images = list;
        s.i(images, "images");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(179457716);
        int i14 = i12 & 1;
        if (i14 != 0) {
            i13 = i11 | 6;
            num2 = num;
        } else if ((i11 & 6) == 0) {
            num2 = num;
            i13 = i11 | (interfaceC3901qJ.X(num2) ? 4 : 2);
        } else {
            num2 = num;
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= interfaceC3901qJ.G(images) ? 32 : 16;
        }
        if (interfaceC3901qJ.q((i13 & 19) != 18, i13 & 1)) {
            Integer num3 = i14 != 0 ? 0 : num2;
            if (C3804c0.m()) {
                C3804c0.q(179457716, i13, -1, "nl.kruidvat.customer.app.ui.productdetail.composable.bottomsheet.BottomSheetGalleryImageContent (BottomSheetGalleryImage.kt:83)");
            }
            int iIntValue = num3 != null ? num3.intValue() : 0;
            boolean zG = interfaceC3901qJ.G(images);
            Object objE = interfaceC3901qJ.E();
            if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: qd0.q
                    @Override // z30.a
                    public final Object invoke() {
                        return Integer.valueOf(C2911x.q(images));
                    }
                };
                interfaceC3901qJ.w(objE);
            }
            final AbstractC3745h1 abstractC3745h1N = C3757l1.n(iIntValue, 0.0f, (z30.a) objE, interfaceC3901qJ, 0, 2);
            int iIntValue2 = num3 != null ? num3.intValue() : 0;
            boolean zG2 = interfaceC3901qJ.G(images);
            Object objE2 = interfaceC3901qJ.E();
            if (zG2 || objE2 == InterfaceC3901q.INSTANCE.a()) {
                objE2 = new z30.a() { // from class: qd0.r
                    @Override // z30.a
                    public final Object invoke() {
                        return Integer.valueOf(C2911x.r(images));
                    }
                };
                interfaceC3901qJ.w(objE2);
            }
            AbstractC3745h1 abstractC3745h1N2 = C3757l1.n(iIntValue2, 0.0f, (z30.a) objE2, interfaceC3901qJ, 0, 2);
            Object objE3 = interfaceC3901qJ.E();
            InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
            if (objE3 == companion.a()) {
                objE3 = C3833g1.j(i.f60821a, interfaceC3901qJ);
                interfaceC3901qJ.w(objE3);
            }
            final o0 o0Var = (o0) objE3;
            m.Companion companion2 = o4.m.INSTANCE;
            o4.m mVarH = x3.h(companion2, 0.0f, 1, null);
            InterfaceC2455v0 interfaceC2455v0A = f0.a(j.f70622a.k(), e.INSTANCE.k(), interfaceC3901qJ, 0);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            o4.m mVarE = o4.k.e(interfaceC3901qJ, mVarH);
            g.Companion companion3 = g.INSTANCE;
            z30.a<g> aVarB = companion3.b();
            if (interfaceC3901qJ.l() == null) {
                C3873m.d();
            }
            interfaceC3901qJ.J();
            if (interfaceC3901qJ.getInserting()) {
                interfaceC3901qJ.M(aVarB);
            } else {
                interfaceC3901qJ.u();
            }
            InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901qJ);
            C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion3.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion3.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion3.c());
            C3970z5.g(interfaceC3901qC, companion3.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion3.e());
            t2.j0 j0Var = t2.j0.f70646a;
            C3353j2.h(s4.a.a(companion2, 0.5f), 0.0f, 0L, interfaceC3901qJ, 6, 6);
            String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.gallery_message, interfaceC3901qJ, 6);
            FontWeight fontWeightB = FontWeight.INSTANCE.b();
            Object objE4 = interfaceC3901qJ.E();
            if (objE4 == companion.a()) {
                objE4 = new l() { // from class: qd0.s
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return C2911x.s((i0) obj);
                    }
                };
                interfaceC3901qJ.w(objE4);
            }
            float f11 = 16;
            C3423nc.o(strB, e3.n(x3.h(w.d(companion2, false, (l) objE4, 1, null), 0.0f, 1, null), l6.i.j(f11)), 0L, null, 0L, null, fontWeightB, null, 0L, null, i6.j.h(i6.j.INSTANCE.a()), 0L, 0, false, 0, 0, null, null, interfaceC3901qJ, 1572864, 0, 261052);
            C3735e0.g(abstractC3745h1N, t2.i0.e(j0Var, x3.h(companion2, 0.0f, 1, null), 1.0f, false, 2, null), null, null, 0, 0.0f, null, null, false, false, null, null, null, null, h4.m.e(1166065579, true, new r() { // from class: qd0.t
                @Override // z30.r
                public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                    return C2911x.t(list, (InterfaceC3777u0) obj, ((Integer) obj2).intValue(), (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
                }
            }, interfaceC3901qJ, 54), interfaceC3901qJ, 0, 24576, 16380);
            Integer numValueOf = Integer.valueOf(abstractC3745h1N.A());
            boolean zG3 = interfaceC3901qJ.G(o0Var) | interfaceC3901qJ.X(abstractC3745h1N2) | interfaceC3901qJ.X(abstractC3745h1N);
            Object objE5 = interfaceC3901qJ.E();
            if (zG3 || objE5 == companion.a()) {
                objE5 = new a(o0Var, abstractC3745h1N2, abstractC3745h1N, null);
                interfaceC3901qJ.w(objE5);
            }
            C3833g1.f(numValueOf, (p) objE5, interfaceC3901qJ, 0);
            images = list;
            C3735e0.g(abstractC3745h1N2, x3.h(companion2, 0.0f, 1, null), e3.f(l6.i.j(32), l6.i.j(f11)), new InterfaceC3764o.b(l6.i.j(100), null), 0, l6.i.j(f11), null, null, false, false, null, null, null, null, h4.m.e(499651106, true, new r() { // from class: qd0.u
                @Override // z30.r
                public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                    return C2911x.u(list, o0Var, abstractC3745h1N, (InterfaceC3777u0) obj, ((Integer) obj2).intValue(), (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
                }
            }, interfaceC3901qJ, 54), interfaceC3901qJ, 197040, 24576, 16336);
            interfaceC3901qJ = interfaceC3901qJ;
            a4.a(x4.g(companion2), interfaceC3901qJ, 0);
            interfaceC3901qJ.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
            num2 = num3;
        } else {
            interfaceC3901qJ.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new p() { // from class: qd0.v
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return C2911x.x(num2, images, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int q(List list) {
        return list.size();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int r(List list) {
        return list.size();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 s(i0 semantics) {
        s.i(semantics, "$this$semantics");
        g0.E0(semantics, true);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 t(List list, InterfaceC3777u0 HorizontalPager, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        s.i(HorizontalPager, "$this$HorizontalPager");
        if (C3804c0.m()) {
            C3804c0.q(1166065579, i12, -1, "nl.kruidvat.customer.app.ui.productdetail.composable.bottomsheet.BottomSheetGalleryImageContent.<anonymous>.<anonymous> (BottomSheetGalleryImage.kt:108)");
        }
        C3126q1.b((String) list.get(i11), a80.i.d(x3.f(o4.m.INSTANCE, 0.0f, 1, null), a80.g.a(0.0f, 0L, null, 0.0f, interfaceC3901q, 0, 15), false, false, null, null, null, null, null, 254, null), null, null, null, null, null, interfaceC3901q, 0, R.styleable.AppCompatTheme_windowMinWidthMajor);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 u(List list, final o0 o0Var, final AbstractC3745h1 abstractC3745h1, InterfaceC3777u0 HorizontalPager, final int i11, InterfaceC3901q interfaceC3901q, int i12) {
        final String strC;
        s.i(HorizontalPager, "$this$HorizontalPager");
        if (C3804c0.m()) {
            C3804c0.q(499651106, i12, -1, "nl.kruidvat.customer.app.ui.productdetail.composable.bottomsheet.BottomSheetGalleryImageContent.<anonymous>.<anonymous> (BottomSheetGalleryImage.kt:131)");
        }
        if (i11 == u.p(list)) {
            interfaceC3901q.Y(-1250439534);
            strC = s5.f.c(nl.kruidvat.voordeelkaart.R.string.gallery_image_last_description, new Object[]{Integer.valueOf(i11 + 1), Integer.valueOf(list.size())}, interfaceC3901q, 6);
            interfaceC3901q.R();
        } else {
            interfaceC3901q.Y(-1250324617);
            strC = s5.f.c(nl.kruidvat.voordeelkaart.R.string.gallery_image_description, new Object[]{Integer.valueOf(i11 + 1), Integer.valueOf(list.size())}, interfaceC3901q, 6);
            interfaceC3901q.R();
        }
        String str = (String) list.get(i11);
        m.Companion companion = o4.m.INSTANCE;
        boolean zX = interfaceC3901q.X(strC);
        Object objE = interfaceC3901q.E();
        if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
            objE = new l() { // from class: qd0.w
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return C2911x.v(strC, (i0) obj);
                }
            };
            interfaceC3901q.w(objE);
        }
        o4.m mVarD = w.d(companion, false, (l) objE, 1, null);
        float f11 = 8;
        o4.m mVarA = s4.f.a(mVarD, b3.g.c(l6.i.j(f11)));
        boolean zG = interfaceC3901q.G(o0Var) | interfaceC3901q.X(abstractC3745h1) | ((((i12 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) ^ 48) > 32 && interfaceC3901q.d(i11)) || (i12 & 48) == 32);
        Object objE2 = interfaceC3901q.E();
        if (zG || objE2 == InterfaceC3901q.INSTANCE.a()) {
            objE2 = new z30.a() { // from class: qd0.n
                @Override // z30.a
                public final Object invoke() {
                    return C2911x.w(o0Var, abstractC3745h1, i11);
                }
            };
            interfaceC3901q.w(objE2);
        }
        C3126q1.b(str, n2.p.h(x3.r(l0.l(mVarA, (z30.a) objE2), l6.i.j(100)), l6.i.j(1), r1.n(ce0.a.i(), i11 == abstractC3745h1.A() ? 1.0f : 0.3f, 0.0f, 0.0f, 0.0f, 14, null), b3.g.c(l6.i.j(f11))), null, null, null, null, null, interfaceC3901q, 0, R.styleable.AppCompatTheme_windowMinWidthMajor);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 v(String str, i0 semantics) {
        s.i(semantics, "$this$semantics");
        g0.b0(semantics, str);
        g0.p0(semantics, u5.l.INSTANCE.e());
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 w(o0 o0Var, AbstractC3745h1 abstractC3745h1, int i11) {
        k.d(o0Var, null, null, new b(abstractC3745h1, i11, null), 3, null);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 x(Integer num, List list, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        p(num, list, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }
}
