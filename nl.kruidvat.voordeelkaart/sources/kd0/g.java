package kd0;

import android.net.Uri;
import com.adyen.threeds2.R;
import com.ovolab.criteo.model.CriteoPlacementDetail;
import com.ovolab.criteo.model.CriteoPlacementFormat;
import f70.b2;
import f70.k;
import f70.o0;
import f70.w2;
import kotlin.C3905q3;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.m;
import l30.j0;
import l30.v;
import x60.r;
import z30.l;
import z30.p;

/* JADX INFO: compiled from: CriteoBanner.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0089\u0001\u0010\u0013\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0014\u0010\r\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\n0\f2\u0018\u0010\u0010\u001a\u0014\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\n0\u000e2\b\b\u0002\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u007f\u0010\u0015\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0014\u0010\r\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\n0\f2\u0018\u0010\u0010\u001a\u0014\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\n0\u000eH\u0007¢\u0006\u0004\b\u0015\u0010\u0016\"\u0014\u0010\u0019\u001a\u00020\u00058\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018\"\u0014\u0010\u001b\u001a\u00020\u00058\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001a\u0010\u0018¨\u0006\u001f²\u0006\u000e\u0010\u001c\u001a\u00020\u00118\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u001e\u001a\u00020\u001d8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u001c\u001a\u00020\u00118\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u001e\u001a\u00020\u001d8\n@\nX\u008a\u008e\u0002"}, d2 = {"Lo4/m;", "modifier", "", "url", "backgroundImage", "", "index", "Lkd0/h;", "criteoBeacon", "Lkotlin/Function0;", "Ll30/j0;", "onClick", "Lkotlin/Function1;", "onTrackBeacon", "Lkotlin/Function2;", "Lcom/ovolab/criteo/model/CriteoPlacementDetail;", "onViewBeacon", "", "enablePlaceholder", "g", "(Lo4/m;Ljava/lang/String;Ljava/lang/String;ILkd0/h;Lz30/a;Lz30/l;Lz30/p;ZLz3/q;II)V", "o", "(Lo4/m;Ljava/lang/String;Ljava/lang/String;ILkd0/h;Lz30/a;Lz30/l;Lz30/p;Lz3/q;II)V", "a", "I", "SAFE_ZONE_WIDTH", "b", "SAFE_ZONE_HEIGHT", "isVisible", "Lf70/b2;", "job", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f44309a = 180;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f44310b = 320;

    /* JADX INFO: compiled from: CriteoBanner.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.plp.criteo.CriteoBannerKt$CriteoBanner$1$1", f = "CriteoBanner.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f44311a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ o0 f44312b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<Boolean> f44313c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<b2> f44314d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f44315e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ CriteoBeacon f44316f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ int f44317g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ String f44318h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ p<CriteoPlacementDetail, String, j0> f44319i;

        /* JADX INFO: renamed from: kd0.g$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: CriteoBanner.kt */
        @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.plp.criteo.CriteoBannerKt$CriteoBanner$1$1$1", f = "CriteoBanner.kt", l = {R.styleable.AppCompatTheme_panelBackground}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
        static final class C0627a extends m implements p<o0, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f44320a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ String f44321b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ CriteoBeacon f44322c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ int f44323d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ String f44324e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ p<CriteoPlacementDetail, String, j0> f44325f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            C0627a(String str, CriteoBeacon criteoBeacon, int i11, String str2, p<? super CriteoPlacementDetail, ? super String, j0> pVar, Continuation<? super C0627a> continuation) {
                super(2, continuation);
                this.f44321b = str;
                this.f44322c = criteoBeacon;
                this.f44323d = i11;
                this.f44324e = str2;
                this.f44325f = pVar;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                return new C0627a(this.f44321b, this.f44322c, this.f44323d, this.f44324e, this.f44325f, continuation);
            }

            @Override // z30.p
            public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
                return ((C0627a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
            }

            /* JADX WARN: Removed duplicated region for block: B:34:0x0098  */
            /* JADX WARN: Removed duplicated region for block: B:37:0x00ab A[RETURN] */
            @Override // kotlin.coroutines.jvm.internal.a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r10) {
                /*
                    Method dump skipped, instruction units count: 202
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: kd0.g.a.C0627a.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(o0 o0Var, InterfaceC3848i2<Boolean> interfaceC3848i2, InterfaceC3848i2<b2> interfaceC3848i22, String str, CriteoBeacon criteoBeacon, int i11, String str2, p<? super CriteoPlacementDetail, ? super String, j0> pVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f44312b = o0Var;
            this.f44313c = interfaceC3848i2;
            this.f44314d = interfaceC3848i22;
            this.f44315e = str;
            this.f44316f = criteoBeacon;
            this.f44317g = i11;
            this.f44318h = str2;
            this.f44319i = pVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new a(this.f44312b, this.f44313c, this.f44314d, this.f44315e, this.f44316f, this.f44317g, this.f44318h, this.f44319i, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f44311a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            if (g.h(this.f44313c)) {
                k.d(this.f44312b, g.k(this.f44314d), null, new C0627a(this.f44315e, this.f44316f, this.f44317g, this.f44318h, this.f44319i, null), 2, null);
            } else {
                b2.a.a(g.k(this.f44314d), null, 1, null);
                g.l(this.f44314d, w2.b(null, 1, null));
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: CriteoBanner.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.plp.criteo.CriteoBannerKt$CriteoGridBanner$1$1", f = "CriteoBanner.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class b extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f44326a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ o0 f44327b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<Boolean> f44328c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<b2> f44329d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f44330e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ CriteoBeacon f44331f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ int f44332g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ String f44333h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ p<CriteoPlacementDetail, String, j0> f44334i;

        /* JADX INFO: compiled from: CriteoBanner.kt */
        @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.plp.criteo.CriteoBannerKt$CriteoGridBanner$1$1$1", f = "CriteoBanner.kt", l = {170}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
        static final class a extends m implements p<o0, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f44335a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ String f44336b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ CriteoBeacon f44337c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ int f44338d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ String f44339e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ p<CriteoPlacementDetail, String, j0> f44340f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(String str, CriteoBeacon criteoBeacon, int i11, String str2, p<? super CriteoPlacementDetail, ? super String, j0> pVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f44336b = str;
                this.f44337c = criteoBeacon;
                this.f44338d = i11;
                this.f44339e = str2;
                this.f44340f = pVar;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                return new a(this.f44336b, this.f44337c, this.f44338d, this.f44339e, this.f44340f, continuation);
            }

            @Override // z30.p
            public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
                return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
            }

            /* JADX WARN: Removed duplicated region for block: B:34:0x0098  */
            /* JADX WARN: Removed duplicated region for block: B:37:0x00ab A[RETURN] */
            @Override // kotlin.coroutines.jvm.internal.a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r10) {
                /*
                    Method dump skipped, instruction units count: 202
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: kd0.g.b.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(o0 o0Var, InterfaceC3848i2<Boolean> interfaceC3848i2, InterfaceC3848i2<b2> interfaceC3848i22, String str, CriteoBeacon criteoBeacon, int i11, String str2, p<? super CriteoPlacementDetail, ? super String, j0> pVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f44327b = o0Var;
            this.f44328c = interfaceC3848i2;
            this.f44329d = interfaceC3848i22;
            this.f44330e = str;
            this.f44331f = criteoBeacon;
            this.f44332g = i11;
            this.f44333h = str2;
            this.f44334i = pVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new b(this.f44327b, this.f44328c, this.f44329d, this.f44330e, this.f44331f, this.f44332g, this.f44333h, this.f44334i, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f44326a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            if (g.p(this.f44328c)) {
                k.d(this.f44327b, g.s(this.f44329d), null, new a(this.f44330e, this.f44331f, this.f44332g, this.f44333h, this.f44334i, null), 2, null);
            } else {
                b2.a.a(g.s(this.f44329d), null, 1, null);
                g.t(this.f44329d, w2.b(null, 1, null));
            }
            return j0.f45804a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0336  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0344  */
    /* JADX WARN: Removed duplicated region for block: B:182:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0113  */
    /* JADX WARN: Type inference failed for: r0v24 */
    /* JADX WARN: Type inference failed for: r0v25 */
    /* JADX WARN: Type inference failed for: r0v26 */
    /* JADX WARN: Type inference failed for: r0v27 */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r0v42 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v19 */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v23 */
    /* JADX WARN: Type inference failed for: r9v24 */
    /* JADX WARN: Type inference failed for: r9v25 */
    /* JADX WARN: Type inference failed for: r9v26 */
    /* JADX WARN: Type inference failed for: r9v27 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void g(o4.m r32, final java.lang.String r33, final java.lang.String r34, final int r35, kd0.CriteoBeacon r36, final z30.a<l30.j0> r37, final z30.l<? super java.lang.String, l30.j0> r38, final z30.p<? super com.ovolab.criteo.model.CriteoPlacementDetail, ? super java.lang.String, l30.j0> r39, boolean r40, kotlin.InterfaceC3901q r41, final int r42, final int r43) {
        /*
            Method dump skipped, instruction units count: 858
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kd0.g.g(o4.m, java.lang.String, java.lang.String, int, kd0.h, z30.a, z30.l, z30.p, boolean, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean h(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 i(o4.m mVar, String str, String str2, int i11, CriteoBeacon criteoBeacon, z30.a aVar, l lVar, p pVar, boolean z11, int i12, int i13, InterfaceC3901q interfaceC3901q, int i14) {
        g(mVar, str, str2, i11, criteoBeacon, aVar, lVar, pVar, z11, interfaceC3901q, C3905q3.a(i12 | 1), i13);
        return j0.f45804a;
    }

    private static final void j(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b2 k(InterfaceC3848i2<b2> interfaceC3848i2) {
        return interfaceC3848i2.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l(InterfaceC3848i2<b2> interfaceC3848i2, b2 b2Var) {
        interfaceC3848i2.setValue(b2Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 m(InterfaceC3848i2 interfaceC3848i2, boolean z11) {
        j(interfaceC3848i2, z11);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 n(l lVar, CriteoBeacon criteoBeacon, String str, int i11, String str2, z30.a aVar) {
        Uri uri;
        CriteoPlacementDetail placementDetail;
        CriteoPlacementFormat format;
        CriteoPlacementDetail placementDetail2;
        CriteoPlacementFormat format2;
        String lastPathSegment = null;
        lVar.invoke(criteoBeacon != null ? criteoBeacon.getOnClickBeacon() : null);
        e90.a aVar2 = e90.a.f25306a;
        String str3 = str + " | retailmedia";
        String rawValue = (criteoBeacon == null || (placementDetail2 = criteoBeacon.getPlacementDetail()) == null || (format2 = placementDetail2.getFormat()) == null) ? null : format2.getRawValue();
        String str4 = "c1_retailmedia_" + ((criteoBeacon == null || (placementDetail = criteoBeacon.getPlacementDetail()) == null || (format = placementDetail.getFormat()) == null) ? null : format.getRawValue()) + "_" + (i11 + 1);
        String strP = nl.kruidvat.customer.app.core.c.INSTANCE.p(str2);
        if (strP != null) {
            if (r.q0(strP)) {
                strP = null;
            }
            if (strP != null && (uri = Uri.parse(strP)) != null) {
                lastPathSegment = uri.getLastPathSegment();
            }
        }
        aVar2.a(new w80.d(str3, rawValue, lastPathSegment, str4));
        aVar.invoke();
        return j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:165:0x045e  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x046a  */
    /* JADX WARN: Removed duplicated region for block: B:170:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00e6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void o(o4.m r67, final java.lang.String r68, final java.lang.String r69, final int r70, kd0.CriteoBeacon r71, final z30.a<l30.j0> r72, final z30.l<? super java.lang.String, l30.j0> r73, final z30.p<? super com.ovolab.criteo.model.CriteoPlacementDetail, ? super java.lang.String, l30.j0> r74, kotlin.InterfaceC3901q r75, final int r76, final int r77) {
        /*
            Method dump skipped, instruction units count: 1155
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kd0.g.o(o4.m, java.lang.String, java.lang.String, int, kd0.h, z30.a, z30.l, z30.p, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean p(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 q(o4.m mVar, String str, String str2, int i11, CriteoBeacon criteoBeacon, z30.a aVar, l lVar, p pVar, int i12, int i13, InterfaceC3901q interfaceC3901q, int i14) {
        o(mVar, str, str2, i11, criteoBeacon, aVar, lVar, pVar, interfaceC3901q, C3905q3.a(i12 | 1), i13);
        return j0.f45804a;
    }

    private static final void r(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b2 s(InterfaceC3848i2<b2> interfaceC3848i2) {
        return interfaceC3848i2.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t(InterfaceC3848i2<b2> interfaceC3848i2, b2 b2Var) {
        interfaceC3848i2.setValue(b2Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 u(InterfaceC3848i2 interfaceC3848i2, boolean z11) {
        r(interfaceC3848i2, z11);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 v(l lVar, CriteoBeacon criteoBeacon, String str, int i11, String str2, z30.a aVar) {
        Uri uri;
        CriteoPlacementDetail placementDetail;
        CriteoPlacementFormat format;
        CriteoPlacementDetail placementDetail2;
        CriteoPlacementFormat format2;
        String lastPathSegment = null;
        lVar.invoke(criteoBeacon != null ? criteoBeacon.getOnClickBeacon() : null);
        e90.a aVar2 = e90.a.f25306a;
        String str3 = str + " | retailmedia";
        String rawValue = (criteoBeacon == null || (placementDetail2 = criteoBeacon.getPlacementDetail()) == null || (format2 = placementDetail2.getFormat()) == null) ? null : format2.getRawValue();
        String str4 = "c1_retailmedia_" + ((criteoBeacon == null || (placementDetail = criteoBeacon.getPlacementDetail()) == null || (format = placementDetail.getFormat()) == null) ? null : format.getRawValue()) + "_" + (i11 + 1);
        String strP = nl.kruidvat.customer.app.core.c.INSTANCE.p(str2);
        if (strP != null) {
            if (r.q0(strP)) {
                strP = null;
            }
            if (strP != null && (uri = Uri.parse(strP)) != null) {
                lastPathSegment = uri.getLastPathSegment();
            }
        }
        aVar2.a(new w80.d(str3, rawValue, lastPathSegment, str4));
        aVar.invoke();
        return j0.f45804a;
    }
}
