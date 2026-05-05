package androidx.compose.ui.window;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import com.adyen.threeds2.R;
import f70.o0;
import java.util.List;
import java.util.UUID;
import kotlin.AbstractC2444s1;
import kotlin.AbstractC3870l3;
import kotlin.C2416l1;
import kotlin.C3804c0;
import kotlin.C3812d1;
import kotlin.C3873m;
import kotlin.C3877m3;
import kotlin.C3881n0;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2371a0;
import kotlin.InterfaceC2451u0;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC2458w0;
import kotlin.InterfaceC2461x0;
import kotlin.InterfaceC3805c1;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import l30.j0;
import n5.g;
import o4.m;
import u5.g0;
import u5.i0;

/* JADX INFO: compiled from: AndroidPopup.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\u001aM\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001aA\u0010\u000e\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f2\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001a'\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0013\u0010\u0019\u001a\u00020\u0010*\u00020\u0018H\u0000¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u001b\u0010\u001c\u001a\u00020\u0015*\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u0013\u0010 \u001a\u00020\u001f*\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!\" \u0010'\u001a\b\u0012\u0004\u0012\u00020#0\"8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000e\u0010$\u001a\u0004\b%\u0010&\" \u0010*\u001a\b\u0012\u0004\u0012\u00020\u00100\"8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b(\u0010$\u001a\u0004\b)\u0010&¨\u0006,²\u0006\u0012\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\nX\u008a\u0084\u0002"}, d2 = {"Lo4/e;", "alignment", "Ll6/o;", "offset", "Lkotlin/Function0;", "Ll30/j0;", "onDismissRequest", "Landroidx/compose/ui/window/v;", "properties", "content", "c", "(Lo4/e;JLz30/a;Landroidx/compose/ui/window/v;Lz30/p;Lz3/q;II)V", "Landroidx/compose/ui/window/u;", "popupPositionProvider", "a", "(Landroidx/compose/ui/window/u;Lz30/a;Landroidx/compose/ui/window/v;Lz30/p;Lz3/q;II)V", "", "focusable", "Landroidx/compose/ui/window/w;", "securePolicy", "clippingEnabled", "", "h", "(ZLandroidx/compose/ui/window/w;Z)I", "Landroid/view/View;", "k", "(Landroid/view/View;)Z", "isParentFlagSecureEnabled", "i", "(Landroidx/compose/ui/window/v;Z)I", "Landroid/graphics/Rect;", "Ll6/q;", "l", "(Landroid/graphics/Rect;)Ll6/q;", "Lz3/l3;", "", "Lz3/l3;", "getLocalPopupTestTag", "()Lz3/l3;", "LocalPopupTestTag", "b", "j", "LocalIsInPopupLayout", "currentContent", "ui"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final AbstractC3870l3<String> f5154a = C3881n0.h(null, b.f5157b, 1, null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final AbstractC3870l3<Boolean> f5155b = C3881n0.h(null, a.f5156b, 1, null);

    /* JADX INFO: compiled from: AndroidPopup.android.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/Boolean;"}, k = 3, mv = {2, 0, 0})
    static final class a extends kotlin.jvm.internal.u implements z30.a<Boolean> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f5156b = new a();

        a() {
            super(0);
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke() {
            return Boolean.FALSE;
        }
    }

    /* JADX INFO: compiled from: AndroidPopup.android.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {2, 0, 0})
    static final class b extends kotlin.jvm.internal.u implements z30.a<String> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f5157b = new b();

        b() {
            super(0);
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "DEFAULT_TEST_TAG";
        }
    }

    /* JADX INFO: renamed from: androidx.compose.ui.window.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AndroidPopup.android.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class C0058c extends kotlin.jvm.internal.u implements z30.p<InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ o4.e f5158b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ long f5159c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ z30.a<j0> f5160d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ v f5161e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ z30.p<InterfaceC3901q, Integer, j0> f5162f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ int f5163g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ int f5164h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C0058c(o4.e eVar, long j11, z30.a<j0> aVar, v vVar, z30.p<? super InterfaceC3901q, ? super Integer, j0> pVar, int i11, int i12) {
            super(2);
            this.f5158b = eVar;
            this.f5159c = j11;
            this.f5160d = aVar;
            this.f5161e = vVar;
            this.f5162f = pVar;
            this.f5163g = i11;
            this.f5164h = i12;
        }

        public final void a(InterfaceC3901q interfaceC3901q, int i11) {
            c.c(this.f5158b, this.f5159c, this.f5160d, this.f5161e, this.f5162f, interfaceC3901q, C3905q3.a(this.f5163g | 1), this.f5164h);
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(InterfaceC3901q interfaceC3901q, Integer num) {
            a(interfaceC3901q, num.intValue());
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: AndroidPopup.android.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lz3/d1;", "Lz3/c1;", "a", "(Lz3/d1;)Lz3/c1;"}, k = 3, mv = {2, 0, 0})
    static final class d extends kotlin.jvm.internal.u implements z30.l<C3812d1, InterfaceC3805c1> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ p f5165b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z30.a<j0> f5166c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ v f5167d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f5168e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ l6.u f5169f;

        /* JADX INFO: compiled from: Effects.kt */
        @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"androidx/compose/ui/window/c$d$a", "Lz3/c1;", "Ll30/j0;", "d", "()V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class a implements InterfaceC3805c1 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ p f5170a;

            public a(p pVar) {
                this.f5170a = pVar;
            }

            @Override // kotlin.InterfaceC3805c1
            public void d() {
                this.f5170a.e();
                this.f5170a.m();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(p pVar, z30.a<j0> aVar, v vVar, String str, l6.u uVar) {
            super(1);
            this.f5165b = pVar;
            this.f5166c = aVar;
            this.f5167d = vVar;
            this.f5168e = str;
            this.f5169f = uVar;
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC3805c1 invoke(C3812d1 c3812d1) {
            this.f5165b.q();
            this.f5165b.s(this.f5166c, this.f5167d, this.f5168e, this.f5169f);
            return new a(this.f5165b);
        }
    }

    /* JADX INFO: compiled from: AndroidPopup.android.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "a", "()V"}, k = 3, mv = {2, 0, 0})
    static final class e extends kotlin.jvm.internal.u implements z30.a<j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ p f5171b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z30.a<j0> f5172c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ v f5173d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f5174e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ l6.u f5175f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(p pVar, z30.a<j0> aVar, v vVar, String str, l6.u uVar) {
            super(0);
            this.f5171b = pVar;
            this.f5172c = aVar;
            this.f5173d = vVar;
            this.f5174e = str;
            this.f5175f = uVar;
        }

        public final void a() {
            this.f5171b.s(this.f5172c, this.f5173d, this.f5174e, this.f5175f);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ j0 invoke() {
            a();
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: AndroidPopup.android.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ll5/a0;", "childCoordinates", "Ll30/j0;", "a", "(Ll5/a0;)V"}, k = 3, mv = {2, 0, 0})
    static final class h extends kotlin.jvm.internal.u implements z30.l<InterfaceC2371a0, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ p f5182b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(p pVar) {
            super(1);
            this.f5182b = pVar;
        }

        public final void a(InterfaceC2371a0 interfaceC2371a0) {
            InterfaceC2371a0 interfaceC2371a0S0 = interfaceC2371a0.s0();
            kotlin.jvm.internal.s.f(interfaceC2371a0S0);
            this.f5182b.u(interfaceC2371a0S0);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(InterfaceC2371a0 interfaceC2371a0) {
            a(interfaceC2371a0);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: AndroidPopup.android.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class j extends kotlin.jvm.internal.u implements z30.p<InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ u f5186b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z30.a<j0> f5187c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ v f5188d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ z30.p<InterfaceC3901q, Integer, j0> f5189e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f5190f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ int f5191g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        j(u uVar, z30.a<j0> aVar, v vVar, z30.p<? super InterfaceC3901q, ? super Integer, j0> pVar, int i11, int i12) {
            super(2);
            this.f5186b = uVar;
            this.f5187c = aVar;
            this.f5188d = vVar;
            this.f5189e = pVar;
            this.f5190f = i11;
            this.f5191g = i12;
        }

        public final void a(InterfaceC3901q interfaceC3901q, int i11) {
            c.a(this.f5186b, this.f5187c, this.f5188d, this.f5189e, interfaceC3901q, C3905q3.a(this.f5190f | 1), this.f5191g);
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(InterfaceC3901q interfaceC3901q, Integer num) {
            a(interfaceC3901q, num.intValue());
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: AndroidPopup.android.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ljava/util/UUID;", "kotlin.jvm.PlatformType", "a", "()Ljava/util/UUID;"}, k = 3, mv = {2, 0, 0})
    static final class k extends kotlin.jvm.internal.u implements z30.a<UUID> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final k f5192b = new k();

        k() {
            super(0);
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final UUID invoke() {
            return UUID.randomUUID();
        }
    }

    /* JADX INFO: compiled from: AndroidPopup.android.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "a", "(Lz3/q;I)V"}, k = 3, mv = {2, 0, 0})
    static final class l extends kotlin.jvm.internal.u implements z30.p<InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ p f5193b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InterfaceC3928t5<z30.p<InterfaceC3901q, Integer, j0>> f5194c;

        /* JADX INFO: compiled from: AndroidPopup.android.kt */
        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "a", "(Lz3/q;I)V"}, k = 3, mv = {2, 0, 0})
        static final class a extends kotlin.jvm.internal.u implements z30.p<InterfaceC3901q, Integer, j0> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ p f5195b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ InterfaceC3928t5<z30.p<InterfaceC3901q, Integer, j0>> f5196c;

            /* JADX INFO: renamed from: androidx.compose.ui.window.c$l$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: AndroidPopup.android.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lu5/i0;", "Ll30/j0;", "a", "(Lu5/i0;)V"}, k = 3, mv = {2, 0, 0})
            static final class C0059a extends kotlin.jvm.internal.u implements z30.l<i0, j0> {

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public static final C0059a f5197b = new C0059a();

                C0059a() {
                    super(1);
                }

                public final void a(i0 i0Var) {
                    g0.P(i0Var);
                }

                @Override // z30.l
                public /* bridge */ /* synthetic */ j0 invoke(i0 i0Var) {
                    a(i0Var);
                    return j0.f45804a;
                }
            }

            /* JADX INFO: compiled from: AndroidPopup.android.kt */
            @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ll6/s;", "it", "Ll30/j0;", "a", "(J)V"}, k = 3, mv = {2, 0, 0})
            static final class b extends kotlin.jvm.internal.u implements z30.l<l6.s, j0> {

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ p f5198b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                b(p pVar) {
                    super(1);
                    this.f5198b = pVar;
                }

                public final void a(long j11) {
                    this.f5198b.m8setPopupContentSizefhxjrPA(l6.s.b(j11));
                    this.f5198b.w();
                }

                @Override // z30.l
                public /* bridge */ /* synthetic */ j0 invoke(l6.s sVar) {
                    a(sVar.getPackedValue());
                    return j0.f45804a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(p pVar, InterfaceC3928t5<? extends z30.p<? super InterfaceC3901q, ? super Integer, j0>> interfaceC3928t5) {
                super(2);
                this.f5195b = pVar;
                this.f5196c = interfaceC3928t5;
            }

            public final void a(InterfaceC3901q interfaceC3901q, int i11) {
                if (!interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
                    interfaceC3901q.N();
                    return;
                }
                if (C3804c0.m()) {
                    C3804c0.q(1022273628, i11, -1, "androidx.compose.ui.window.Popup.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AndroidPopup.android.kt:322)");
                }
                m.Companion companion = o4.m.INSTANCE;
                Object objE = interfaceC3901q.E();
                InterfaceC3901q.Companion aVar = InterfaceC3901q.INSTANCE;
                if (objE == aVar.a()) {
                    objE = C0059a.f5197b;
                    interfaceC3901q.w(objE);
                }
                o4.m mVarD = u5.w.d(companion, false, (z30.l) objE, 1, null);
                boolean zG = interfaceC3901q.G(this.f5195b);
                p pVar = this.f5195b;
                Object objE2 = interfaceC3901q.E();
                if (zG || objE2 == aVar.a()) {
                    objE2 = new b(pVar);
                    interfaceC3901q.w(objE2);
                }
                o4.m mVarA = s4.a.a(C2416l1.a(mVarD, (z30.l) objE2), this.f5195b.getCanCalculatePosition() ? 1.0f : 0.0f);
                z30.p pVarB = c.b(this.f5196c);
                Object objE3 = interfaceC3901q.E();
                if (objE3 == aVar.a()) {
                    objE3 = androidx.compose.ui.window.d.f5199a;
                    interfaceC3901q.w(objE3);
                }
                InterfaceC2455v0 interfaceC2455v0 = (InterfaceC2455v0) objE3;
                int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
                InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
                o4.m mVarE = o4.k.e(interfaceC3901q, mVarA);
                g.Companion aVar2 = n5.g.INSTANCE;
                z30.a<n5.g> aVarB = aVar2.b();
                if (interfaceC3901q.l() == null) {
                    C3873m.d();
                }
                interfaceC3901q.J();
                if (interfaceC3901q.getInserting()) {
                    interfaceC3901q.M(aVarB);
                } else {
                    interfaceC3901q.u();
                }
                InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901q);
                C3970z5.i(interfaceC3901qC, interfaceC2455v0, aVar2.d());
                C3970z5.i(interfaceC3901qC, interfaceC3888o0T, aVar2.f());
                C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), aVar2.c());
                C3970z5.g(interfaceC3901qC, aVar2.a());
                C3970z5.i(interfaceC3901qC, mVarE, aVar2.e());
                pVarB.invoke(interfaceC3901q, 0);
                interfaceC3901q.y();
                if (C3804c0.m()) {
                    C3804c0.p();
                }
            }

            @Override // z30.p
            public /* bridge */ /* synthetic */ j0 invoke(InterfaceC3901q interfaceC3901q, Integer num) {
                a(interfaceC3901q, num.intValue());
                return j0.f45804a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        l(p pVar, InterfaceC3928t5<? extends z30.p<? super InterfaceC3901q, ? super Integer, j0>> interfaceC3928t5) {
            super(2);
            this.f5193b = pVar;
            this.f5194c = interfaceC3928t5;
        }

        public final void a(InterfaceC3901q interfaceC3901q, int i11) {
            if (!interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
                interfaceC3901q.N();
                return;
            }
            if (C3804c0.m()) {
                C3804c0.q(-297523940, i11, -1, "androidx.compose.ui.window.Popup.<anonymous>.<anonymous>.<anonymous> (AndroidPopup.android.kt:321)");
            }
            C3881n0.c(c.j().d(Boolean.TRUE), h4.m.e(1022273628, true, new a(this.f5193b, this.f5194c), interfaceC3901q, 54), interfaceC3901q, C3877m3.f91614i | 48);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(InterfaceC3901q interfaceC3901q, Integer num) {
            a(interfaceC3901q, num.intValue());
            return j0.f45804a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x02d5  */
    /* JADX WARN: Removed duplicated region for block: B:130:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0078  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void a(androidx.compose.ui.window.u r28, z30.a<l30.j0> r29, androidx.compose.ui.window.v r30, z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r31, kotlin.InterfaceC3901q r32, int r33, int r34) {
        /*
            Method dump skipped, instruction units count: 739
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.window.c.a(androidx.compose.ui.window.u, z30.a, androidx.compose.ui.window.v, z30.p, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final z30.p<InterfaceC3901q, Integer, j0> b(InterfaceC3928t5<? extends z30.p<? super InterfaceC3901q, ? super Integer, j0>> interfaceC3928t5) {
        return (z30.p) interfaceC3928t5.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:97:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void c(o4.e r25, long r26, z30.a<l30.j0> r28, androidx.compose.ui.window.v r29, z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r30, kotlin.InterfaceC3901q r31, int r32, int r33) {
        /*
            Method dump skipped, instruction units count: 329
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.window.c.c(o4.e, long, z30.a, androidx.compose.ui.window.v, z30.p, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int h(boolean z11, w wVar, boolean z12) {
        int i11 = !z11 ? 262152 : 262144;
        if (wVar == w.SecureOn) {
            i11 |= 8192;
        }
        return !z12 ? i11 | 512 : i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int i(v vVar, boolean z11) {
        return (vVar.getInheritSecurePolicy() && z11) ? vVar.getFlags() | 8192 : (!vVar.getInheritSecurePolicy() || z11) ? vVar.getFlags() : vVar.getFlags() & (-8193);
    }

    public static final AbstractC3870l3<Boolean> j() {
        return f5155b;
    }

    public static final boolean k(View view) {
        ViewGroup.LayoutParams layoutParams = view.getRootView().getLayoutParams();
        WindowManager.LayoutParams layoutParams2 = layoutParams instanceof WindowManager.LayoutParams ? (WindowManager.LayoutParams) layoutParams : null;
        return (layoutParams2 == null || (layoutParams2.flags & 8192) == 0) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l6.q l(Rect rect) {
        return new l6.q(rect.left, rect.top, rect.right, rect.bottom);
    }

    /* JADX INFO: compiled from: AndroidPopup.android.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lz3/d1;", "Lz3/c1;", "a", "(Lz3/d1;)Lz3/c1;"}, k = 3, mv = {2, 0, 0})
    static final class f extends kotlin.jvm.internal.u implements z30.l<C3812d1, InterfaceC3805c1> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ p f5176b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ u f5177c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(p pVar, u uVar) {
            super(1);
            this.f5176b = pVar;
            this.f5177c = uVar;
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC3805c1 invoke(C3812d1 c3812d1) {
            this.f5176b.setPositionProvider(this.f5177c);
            this.f5176b.w();
            return new a();
        }

        /* JADX INFO: compiled from: Effects.kt */
        @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"androidx/compose/ui/window/c$f$a", "Lz3/c1;", "Ll30/j0;", "d", "()V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class a implements InterfaceC3805c1 {
            @Override // kotlin.InterfaceC3805c1
            public void d() {
            }
        }
    }

    /* JADX INFO: compiled from: AndroidPopup.android.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.ui.window.AndroidPopup_androidKt$Popup$5$1", f = "AndroidPopup.android.kt", l = {377}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class g extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f5178a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f5179b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ p f5180c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(p pVar, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f5180c = pVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            g gVar = new g(this.f5180c, continuation);
            gVar.f5179b = obj;
            return gVar;
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((g) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x0029  */
        /* JADX WARN: Removed duplicated region for block: B:15:0x003c  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0033 -> B:14:0x0036). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            /*
                r3 = this;
                java.lang.Object r0 = q30.b.f()
                int r1 = r3.f5178a
                r2 = 1
                if (r1 == 0) goto L1b
                if (r1 != r2) goto L13
                java.lang.Object r1 = r3.f5179b
                f70.o0 r1 = (f70.o0) r1
                l30.v.b(r4)
                goto L36
            L13:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r0)
                throw r4
            L1b:
                l30.v.b(r4)
                java.lang.Object r4 = r3.f5179b
                f70.o0 r4 = (f70.o0) r4
                r1 = r4
            L23:
                boolean r4 = f70.p0.h(r1)
                if (r4 == 0) goto L3c
                androidx.compose.ui.window.c$g$a r4 = androidx.compose.ui.window.c.g.a.f5181b
                r3.f5179b = r1
                r3.f5178a = r2
                java.lang.Object r4 = androidx.compose.ui.platform.w1.a(r4, r3)
                if (r4 != r0) goto L36
                return r0
            L36:
                androidx.compose.ui.window.p r4 = r3.f5180c
                r4.p()
                goto L23
            L3c:
                l30.j0 r4 = l30.j0.f45804a
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.window.c.g.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* JADX INFO: compiled from: AndroidPopup.android.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "Ll30/j0;", "a", "(J)V"}, k = 3, mv = {2, 0, 0})
        static final class a extends kotlin.jvm.internal.u implements z30.l<Long, j0> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public static final a f5181b = new a();

            a() {
                super(1);
            }

            @Override // z30.l
            public /* bridge */ /* synthetic */ j0 invoke(Long l11) {
                a(l11.longValue());
                return j0.f45804a;
            }

            public final void a(long j11) {
            }
        }
    }

    /* JADX INFO: compiled from: AndroidPopup.android.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Ll5/x0;", "", "Ll5/u0;", "<unused var>", "Ll6/c;", "Ll5/w0;", "f", "(Ll5/x0;Ljava/util/List;J)Ll5/w0;"}, k = 3, mv = {2, 0, 0})
    static final class i implements InterfaceC2455v0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ p f5183a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ l6.u f5184b;

        i(p pVar, l6.u uVar) {
            this.f5183a = pVar;
            this.f5184b = uVar;
        }

        @Override // kotlin.InterfaceC2455v0
        public final InterfaceC2458w0 f(InterfaceC2461x0 interfaceC2461x0, List<? extends InterfaceC2451u0> list, long j11) {
            this.f5183a.setParentLayoutDirection(this.f5184b);
            return InterfaceC2461x0.U1(interfaceC2461x0, 0, 0, null, a.f5185b, 4, null);
        }

        /* JADX INFO: compiled from: AndroidPopup.android.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ll5/s1$a;", "Ll30/j0;", "a", "(Ll5/s1$a;)V"}, k = 3, mv = {2, 0, 0})
        static final class a extends kotlin.jvm.internal.u implements z30.l<AbstractC2444s1.a, j0> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public static final a f5185b = new a();

            a() {
                super(1);
            }

            @Override // z30.l
            public /* bridge */ /* synthetic */ j0 invoke(AbstractC2444s1.a aVar) {
                a(aVar);
                return j0.f45804a;
            }

            public final void a(AbstractC2444s1.a aVar) {
            }
        }
    }
}
