package kotlin;

import android.content.Context;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import f70.k;
import f70.o0;
import java.util.List;
import kotlin.AbstractC3745h1;
import kotlin.C3804c0;
import kotlin.C3905q3;
import kotlin.InterfaceC3777u0;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.v;
import q30.b;
import t2.h3;
import u5.g0;
import u5.i0;
import u5.l;
import z30.p;
import z30.r;

/* JADX INFO: renamed from: tb0.t2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: KVCarousel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000B\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u001aw\u0010\u0011\u001a\u00020\u000f\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u000b2\u0018\u0010\u0010\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rH\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a3\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001aq\u0010\u0016\u001a\u00020\u000f\"\b\b\u0000\u0010\u0000*\u00020\u00152\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\u0018\u0010\u0010\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rH\u0007¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u001a²\u0006\f\u0010\u0019\u001a\u00020\u00188\nX\u008a\u0084\u0002"}, d2 = {"T", "", "pages", "Lv4/r1;", OTUXParamsKeys.OT_UX_BACKGROUND_COLOR, "Lo4/m;", "modifier", "Lt2/h3;", "pagerPadding", "activeIndicatorColor", "inactiveIndicatorColor", "Ly2/h1;", "pagerState", "Lkotlin/Function2;", "", "Ll30/j0;", "pageComposer", "q", "(Ljava/util/List;JLo4/m;Lt2/h3;JJLy2/h1;Lz30/r;Lz3/q;II)V", "j", "(Ly2/h1;Lo4/m;JJLz3/q;II)V", "", "i", "(Ljava/util/List;JLo4/m;Lt2/h3;JJLz30/r;Lz3/q;II)V", "", "isTalkbackActive", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3154t2 {

    /* JADX INFO: renamed from: tb0.t2$a */
    /* JADX INFO: compiled from: KVCarousel.kt */
    @f(c = "nl.kruidvat.customer.app.ui.common.KVCarouselKt$KVCarouselIndicators$2$1$1$1$1", f = "KVCarousel.kt", l = {R.styleable.AppCompatTheme_windowFixedHeightMinor}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f72920a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ AbstractC3745h1 f72921b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f72922c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(AbstractC3745h1 abstractC3745h1, int i11, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f72921b = abstractC3745h1;
            this.f72922c = i11;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new a(this.f72921b, this.f72922c, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.f72920a;
            if (i11 == 0) {
                v.b(obj);
                AbstractC3745h1 abstractC3745h1 = this.f72921b;
                int i12 = this.f72922c;
                this.f72920a = 1;
                if (AbstractC3745h1.k0(abstractC3745h1, i12, 0.0f, this, 2, null) == objF) {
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

    /* JADX WARN: Removed duplicated region for block: B:102:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:104:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0169  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <T> void i(final java.util.List<? extends T> r21, final long r22, o4.m r24, t2.h3 r25, long r26, long r28, final z30.r<? super T, ? super java.lang.Integer, ? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r30, kotlin.InterfaceC3901q r31, final int r32, final int r33) {
        /*
            Method dump skipped, instruction units count: 393
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C3154t2.i(java.util.List, long, o4.m, t2.h3, long, long, z30.r, z3.q, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:110:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0082  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void j(final kotlin.AbstractC3745h1 r25, final o4.m r26, long r27, long r29, kotlin.InterfaceC3901q r31, final int r32, final int r33) {
        /*
            Method dump skipped, instruction units count: 561
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C3154t2.j(y2.h1, o4.m, long, long, z3.q, int, int):void");
    }

    private static final boolean k(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 l(i0 semantics) {
        s.i(semantics, "$this$semantics");
        g0.p0(semantics, l.INSTANCE.b());
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 m(o0 o0Var, AbstractC3745h1 abstractC3745h1, int i11) {
        k.d(o0Var, null, null, new a(abstractC3745h1, i11, null), 3, null);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 n(boolean z11, Context context, int i11, AbstractC3745h1 abstractC3745h1, i0 semantics) {
        String string;
        s.i(semantics, "$this$semantics");
        g0.p0(semantics, l.INSTANCE.a());
        if (z11) {
            string = context.getString(nl.kruidvat.voordeelkaart.R.string.accessibility_list_index_selected, Integer.valueOf(i11 + 1), Integer.valueOf(abstractC3745h1.N()));
            s.f(string);
        } else {
            string = context.getString(nl.kruidvat.voordeelkaart.R.string.accessibility_list_index_unselected, Integer.valueOf(i11 + 1), Integer.valueOf(abstractC3745h1.N()));
            s.f(string);
        }
        g0.b0(semantics, string);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 o(AbstractC3745h1 abstractC3745h1, o4.m mVar, long j11, long j12, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        j(abstractC3745h1, mVar, j11, j12, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 p(List list, long j11, o4.m mVar, h3 h3Var, long j12, long j13, r rVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        i(list, j11, mVar, h3Var, j12, j13, rVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:134:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x02ea  */
    /* JADX WARN: Removed duplicated region for block: B:139:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00f0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <T> void q(final java.util.List<? extends T> r33, final long r34, o4.m r36, t2.h3 r37, long r38, long r40, kotlin.AbstractC3745h1 r42, final z30.r<? super T, ? super java.lang.Integer, ? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r43, kotlin.InterfaceC3901q r44, final int r45, final int r46) {
        /*
            Method dump skipped, instruction units count: 761
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C3154t2.q(java.util.List, long, o4.m, t2.h3, long, long, y2.h1, z30.r, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int r(List list) {
        return list.size();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 s(r rVar, List list, InterfaceC3777u0 HorizontalPager, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        s.i(HorizontalPager, "$this$HorizontalPager");
        if (C3804c0.m()) {
            C3804c0.q(-1165784634, i12, -1, "nl.kruidvat.customer.app.ui.common.KvGenericCarousel.<anonymous>.<anonymous> (KVCarousel.kt:68)");
        }
        rVar.f(list.get(i11), Integer.valueOf(i11 + 1), interfaceC3901q, 0);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 t(List list, long j11, o4.m mVar, h3 h3Var, long j12, long j13, AbstractC3745h1 abstractC3745h1, r rVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        q(list, j11, mVar, h3Var, j12, j13, abstractC3745h1, rVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }
}
