package nl.kruidvat.customer.app.ui.gandalf.composable;

import com.adyen.threeds2.R;
import java.util.List;
import kotlin.C3804c0;
import kotlin.C3905q3;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import o4.e;

/* JADX INFO: compiled from: KVCarouselRow.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0006\u001as\u0010\u0011\u001a\u00020\u000f\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\u001e\u0010\u0010\u001a\u001a\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u000f0\rH\u0007¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0015²\u0006\u000e\u0010\u0013\u001a\u00020\u00078\n@\nX\u008a\u008e\u0002²\u0006\f\u0010\u0014\u001a\u00020\u000e8\nX\u008a\u0084\u0002"}, d2 = {"T", "", "list", "Lo4/m;", "modifier", "Lo4/e$c;", "verticalAlignment", "", "isAutoPlayed", "Ll6/i;", "itemWidth", "", "speedMillis", "Lkotlin/Function3;", "", "Ll30/j0;", "content", "f", "(Ljava/util/List;Lo4/m;Lo4/e$c;ZFJLz30/s;Lz3/q;II)V", "isVisible", "firstVisibleIndex", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class w1 {

    /* JADX INFO: compiled from: KVCarouselRow.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.gandalf.composable.KVCarouselRowKt$KVCarouselRow$2$1", f = "KVCarouselRow.kt", l = {R.styleable.AppCompatTheme_colorPrimary, R.styleable.AppCompatTheme_controlBackground}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        long f53889a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f53890b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f53891c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f53892d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f53893e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f53894f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f53895g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f53896h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ boolean f53897i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ List<T> f53898j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ long f53899k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ v2.z0 f53900l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ int f53901m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ InterfaceC3928t5<Integer> f53902n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<Boolean> f53903o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(boolean z11, List<? extends T> list, long j11, v2.z0 z0Var, int i11, InterfaceC3928t5<Integer> interfaceC3928t5, InterfaceC3848i2<Boolean> interfaceC3848i2, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f53897i = z11;
            this.f53898j = list;
            this.f53899k = j11;
            this.f53900l = z0Var;
            this.f53901m = i11;
            this.f53902n = interfaceC3928t5;
            this.f53903o = interfaceC3848i2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new a(this.f53897i, this.f53898j, this.f53899k, this.f53900l, this.f53901m, this.f53902n, this.f53903o, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        /* JADX WARN: Removed duplicated region for block: B:20:0x0091  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x00b9  */
        /* JADX WARN: Removed duplicated region for block: B:38:0x00f7  */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r20) {
            /*
                Method dump skipped, instruction units count: 263
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: nl.kruidvat.customer.app.ui.gandalf.composable.w1.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: LazyDsl.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b implements z30.l<Integer, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f53904a;

        public b(List list) {
            this.f53904a = list;
        }

        public final Object a(int i11) {
            this.f53904a.get(i11);
            return null;
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return a(num.intValue());
        }
    }

    /* JADX INFO: compiled from: LazyDsl.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class c implements z30.r<v2.f, Integer, InterfaceC3901q, Integer, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f53905a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z30.s f53906b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ float f53907c;

        public c(List list, z30.s sVar, float f11) {
            this.f53905a = list;
            this.f53906b = sVar;
            this.f53907c = f11;
        }

        public final void a(v2.f fVar, int i11, InterfaceC3901q interfaceC3901q, int i12) {
            int i13;
            if ((i12 & 6) == 0) {
                i13 = (interfaceC3901q.X(fVar) ? 4 : 2) | i12;
            } else {
                i13 = i12;
            }
            if ((i12 & 48) == 0) {
                i13 |= interfaceC3901q.d(i11) ? 32 : 16;
            }
            if (!interfaceC3901q.q((i13 & 147) != 146, i13 & 1)) {
                interfaceC3901q.N();
                return;
            }
            if (C3804c0.m()) {
                C3804c0.q(2039820996, i13, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:214)");
            }
            Object obj = this.f53905a.get(i11);
            interfaceC3901q.Y(-1473368657);
            this.f53906b.y(t2.e3.n(t2.x3.w(o4.m.INSTANCE, this.f53907c), l6.i.j(16)), Integer.valueOf(i11), obj, interfaceC3901q, Integer.valueOf(i13 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle));
            interfaceC3901q.R();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }

        @Override // z30.r
        public /* bridge */ /* synthetic */ l30.j0 f(v2.f fVar, Integer num, InterfaceC3901q interfaceC3901q, Integer num2) {
            a(fVar, num.intValue(), interfaceC3901q, num2.intValue());
            return l30.j0.f45804a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:144:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:149:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00cf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <T> void f(final java.util.List<? extends T> r31, o4.m r32, o4.e.c r33, final boolean r34, final float r35, long r36, final z30.s<? super o4.m, ? super java.lang.Integer, ? super T, ? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r38, kotlin.InterfaceC3901q r39, final int r40, final int r41) {
        /*
            Method dump skipped, instruction units count: 677
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: nl.kruidvat.customer.app.ui.gandalf.composable.w1.f(java.util.List, o4.m, o4.e$c, boolean, float, long, z30.s, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 g(List list, o4.m mVar, e.c cVar, boolean z11, float f11, long j11, z30.s sVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        f(list, mVar, cVar, z11, f11, j11, sVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 h(List list, o4.m mVar, e.c cVar, boolean z11, float f11, long j11, z30.s sVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        f(list, mVar, cVar, z11, f11, j11, sVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean i(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    private static final void j(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int k(v2.z0 z0Var) {
        return z0Var.x();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int l(InterfaceC3928t5<Integer> interfaceC3928t5) {
        return interfaceC3928t5.getValue().intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 m(InterfaceC3848i2 interfaceC3848i2, boolean z11) {
        j(interfaceC3848i2, z11);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 n(List list, z30.s sVar, float f11, v2.r0 LazyRow) {
        kotlin.jvm.internal.s.i(LazyRow, "$this$LazyRow");
        LazyRow.c(list.size(), null, new b(list), h4.m.c(2039820996, true, new c(list, sVar, f11)));
        return l30.j0.f45804a;
    }
}
