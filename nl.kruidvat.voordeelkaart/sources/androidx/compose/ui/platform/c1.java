package androidx.compose.ui.platform;

import b6.l;
import b6.m;
import com.adyen.threeds2.R;
import kotlin.AbstractC3853j0;
import kotlin.AbstractC3870l3;
import kotlin.C3804c0;
import kotlin.C3877m3;
import kotlin.C3881n0;
import kotlin.C3905q3;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3901q;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;

/* JADX INFO: compiled from: CompositionLocals.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000Ô\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a-\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\r\"\u001f\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u000e8\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"(\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u000e8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0015\u0010\u0010\u0012\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0016\u0010\u0012\"&\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001a0\u000e8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0011\u0010\u0010\u0012\u0004\b\u001c\u0010\u0018\u001a\u0004\b\u001b\u0010\u0012\"\u001f\u0010 \u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\u000e8\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0010\u001a\u0004\b\u001f\u0010\u0012\"&\u0010%\u001a\b\u0012\u0004\u0012\u00020!0\u000e8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\"\u0010\u0010\u0012\u0004\b$\u0010\u0018\u001a\u0004\b#\u0010\u0012\"\u001d\u0010'\u001a\b\u0012\u0004\u0012\u00020&0\u000e8\u0006¢\u0006\f\n\u0004\b#\u0010\u0010\u001a\u0004\b\"\u0010\u0012\"\u001d\u0010+\u001a\b\u0012\u0004\u0012\u00020(0\u000e8\u0006¢\u0006\f\n\u0004\b)\u0010\u0010\u001a\u0004\b*\u0010\u0012\"\u001d\u0010.\u001a\b\u0012\u0004\u0012\u00020,0\u000e8\u0006¢\u0006\f\n\u0004\b-\u0010\u0010\u001a\u0004\b-\u0010\u0012\"\u001d\u00101\u001a\b\u0012\u0004\u0012\u00020/0\u000e8\u0006¢\u0006\f\n\u0004\b0\u0010\u0010\u001a\u0004\b0\u0010\u0012\"&\u00106\u001a\b\u0012\u0004\u0012\u0002020\u000e8\u0007X\u0087\u0004¢\u0006\u0012\n\u0004\b3\u0010\u0010\u0012\u0004\b5\u0010\u0018\u001a\u0004\b4\u0010\u0012\"\u001d\u00108\u001a\b\u0012\u0004\u0012\u0002070\u000e8\u0006¢\u0006\f\n\u0004\b*\u0010\u0010\u001a\u0004\b3\u0010\u0012\"\u001d\u0010;\u001a\b\u0012\u0004\u0012\u0002090\u000e8\u0006¢\u0006\f\n\u0004\b:\u0010\u0010\u001a\u0004\b:\u0010\u0012\"\u001d\u0010>\u001a\b\u0012\u0004\u0012\u00020<0\u000e8\u0006¢\u0006\f\n\u0004\b=\u0010\u0010\u001a\u0004\b=\u0010\u0012\"\u001d\u0010A\u001a\b\u0012\u0004\u0012\u00020?0\u000e8\u0006¢\u0006\f\n\u0004\b@\u0010\u0010\u001a\u0004\b@\u0010\u0012\"(\u0010F\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010B0\u000e8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bC\u0010\u0010\u0012\u0004\bE\u0010\u0018\u001a\u0004\bD\u0010\u0012\"\u001f\u0010J\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010G0\u000e8\u0006¢\u0006\f\n\u0004\bH\u0010\u0010\u001a\u0004\bI\u0010\u0012\"\u001d\u0010N\u001a\b\u0012\u0004\u0012\u00020K0\u000e8\u0006¢\u0006\f\n\u0004\bL\u0010\u0010\u001a\u0004\bM\u0010\u0012\"\u001d\u0010P\u001a\b\u0012\u0004\u0012\u00020\u00020\u000e8\u0006¢\u0006\f\n\u0004\bI\u0010\u0010\u001a\u0004\bO\u0010\u0012\"\u001d\u0010S\u001a\b\u0012\u0004\u0012\u00020Q0\u000e8\u0006¢\u0006\f\n\u0004\bM\u0010\u0010\u001a\u0004\bR\u0010\u0012\"\u001d\u0010V\u001a\b\u0012\u0004\u0012\u00020T0\u000e8\u0006¢\u0006\f\n\u0004\bO\u0010\u0010\u001a\u0004\bU\u0010\u0012\"\"\u0010X\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010W0\u000e8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bR\u0010\u0010\u001a\u0004\bC\u0010\u0012\" \u0010Z\u001a\b\u0012\u0004\u0012\u00020Y0\u000e8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bU\u0010\u0010\u001a\u0004\bH\u0010\u0012\"\u001d\u0010[\u001a\b\u0012\u0004\u0012\u00020Y0\u000e8\u0006¢\u0006\f\n\u0004\b\f\u0010\u0010\u001a\u0004\b)\u0010\u0012\"\u0017\u0010^\u001a\b\u0012\u0004\u0012\u00020Y0\\8F¢\u0006\u0006\u001a\u0004\bL\u0010]¨\u0006_"}, d2 = {"Ln5/q1;", "owner", "Landroidx/compose/ui/platform/c3;", "uriHandler", "Lkotlin/Function0;", "Ll30/j0;", "content", "a", "(Ln5/q1;Landroidx/compose/ui/platform/c3;Lz30/p;Lz3/q;I)V", "", "name", "", "w", "(Ljava/lang/String;)Ljava/lang/Void;", "Lz3/l3;", "Landroidx/compose/ui/platform/i;", "Lz3/l3;", "c", "()Lz3/l3;", "LocalAccessibilityManager", "Lp4/l;", "b", "getLocalAutofill", "getLocalAutofill$annotations", "()V", "LocalAutofill", "Lp4/t;", "getLocalAutofillTree", "getLocalAutofillTree$annotations", "LocalAutofillTree", "Lp4/q;", "d", "LocalAutofillManager", "Landroidx/compose/ui/platform/a1;", "e", "f", "getLocalClipboardManager$annotations", "LocalClipboardManager", "Landroidx/compose/ui/platform/z0;", "LocalClipboard", "Lv4/a3;", "g", "k", "LocalGraphicsContext", "Ll6/e;", "h", "LocalDensity", "Lt4/o;", "i", "LocalFocusManager", "Lb6/l$b;", "j", "getLocalFontLoader", "getLocalFontLoader$annotations", "LocalFontLoader", "Lb6/m$b;", "LocalFontFamilyResolver", "Lc5/a;", "l", "LocalHapticFeedback", "Ld5/b;", "m", "LocalInputModeManager", "Ll6/u;", "n", "LocalLayoutDirection", "Lc6/v0;", "o", "getLocalTextInputService", "getLocalTextInputService$annotations", "LocalTextInputService", "Landroidx/compose/ui/platform/x2;", "p", "r", "LocalSoftwareKeyboardController", "Landroidx/compose/ui/platform/z2;", "q", "s", "LocalTextToolbar", "t", "LocalUriHandler", "Landroidx/compose/ui/platform/h3;", "u", "LocalViewConfiguration", "Landroidx/compose/ui/platform/o3;", "v", "LocalWindowInfo", "Lh5/w;", "LocalPointerIconService", "", "LocalProvidableScrollCaptureInProgress", "LocalCursorBlinkEnabled", "Lz3/j0;", "()Lz3/j0;", "LocalScrollCaptureInProgress", "ui"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final AbstractC3870l3<androidx.compose.ui.platform.i> f4466a = C3881n0.j(a.f4489b);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final AbstractC3870l3<p4.l> f4467b = C3881n0.j(b.f4490b);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final AbstractC3870l3<p4.t> f4468c = C3881n0.j(d.f4492b);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final AbstractC3870l3<p4.q> f4469d = C3881n0.j(c.f4491b);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final AbstractC3870l3<a1> f4470e = C3881n0.j(f.f4494b);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final AbstractC3870l3<z0> f4471f = C3881n0.j(e.f4493b);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final AbstractC3870l3<v4.a3> f4472g = C3881n0.j(l.f4500b);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final AbstractC3870l3<l6.e> f4473h = C3881n0.j(h.f4496b);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final AbstractC3870l3<t4.o> f4474i = C3881n0.j(i.f4497b);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final AbstractC3870l3<l.b> f4475j = C3881n0.j(k.f4499b);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final AbstractC3870l3<m.b> f4476k = C3881n0.j(j.f4498b);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final AbstractC3870l3<c5.a> f4477l = C3881n0.j(m.f4501b);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final AbstractC3870l3<d5.b> f4478m = C3881n0.j(n.f4502b);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final AbstractC3870l3<l6.u> f4479n = C3881n0.j(o.f4503b);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final AbstractC3870l3<c6.v0> f4480o = C3881n0.j(s.f4507b);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final AbstractC3870l3<x2> f4481p = C3881n0.j(r.f4506b);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final AbstractC3870l3<z2> f4482q = C3881n0.j(t.f4508b);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final AbstractC3870l3<c3> f4483r = C3881n0.j(u.f4509b);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final AbstractC3870l3<h3> f4484s = C3881n0.j(v.f4510b);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final AbstractC3870l3<o3> f4485t = C3881n0.j(w.f4511b);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final AbstractC3870l3<h5.w> f4486u = C3881n0.j(p.f4504b);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final AbstractC3870l3<Boolean> f4487v = C3881n0.h(null, q.f4505b, 1, null);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final AbstractC3870l3<Boolean> f4488w = C3881n0.j(g.f4495b);

    /* JADX INFO: compiled from: CompositionLocals.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/ui/platform/i;", "a", "()Landroidx/compose/ui/platform/i;"}, k = 3, mv = {2, 0, 0})
    static final class a extends kotlin.jvm.internal.u implements z30.a<androidx.compose.ui.platform.i> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f4489b = new a();

        a() {
            super(0);
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final androidx.compose.ui.platform.i invoke() {
            return null;
        }
    }

    /* JADX INFO: compiled from: CompositionLocals.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lp4/l;", "a", "()Lp4/l;"}, k = 3, mv = {2, 0, 0})
    static final class b extends kotlin.jvm.internal.u implements z30.a<p4.l> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f4490b = new b();

        b() {
            super(0);
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p4.l invoke() {
            return null;
        }
    }

    /* JADX INFO: compiled from: CompositionLocals.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lp4/q;", "a", "()Lp4/q;"}, k = 3, mv = {2, 0, 0})
    static final class c extends kotlin.jvm.internal.u implements z30.a<p4.q> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final c f4491b = new c();

        c() {
            super(0);
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p4.q invoke() {
            c1.w("LocalAutofillManager");
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: compiled from: CompositionLocals.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lp4/t;", "a", "()Lp4/t;"}, k = 3, mv = {2, 0, 0})
    static final class d extends kotlin.jvm.internal.u implements z30.a<p4.t> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final d f4492b = new d();

        d() {
            super(0);
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p4.t invoke() {
            c1.w("LocalAutofillTree");
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: compiled from: CompositionLocals.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/ui/platform/z0;", "a", "()Landroidx/compose/ui/platform/z0;"}, k = 3, mv = {2, 0, 0})
    static final class e extends kotlin.jvm.internal.u implements z30.a<z0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final e f4493b = new e();

        e() {
            super(0);
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final z0 invoke() {
            c1.w("LocalClipboard");
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: compiled from: CompositionLocals.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/ui/platform/a1;", "a", "()Landroidx/compose/ui/platform/a1;"}, k = 3, mv = {2, 0, 0})
    static final class f extends kotlin.jvm.internal.u implements z30.a<a1> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final f f4494b = new f();

        f() {
            super(0);
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final a1 invoke() {
            c1.w("LocalClipboardManager");
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: compiled from: CompositionLocals.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/Boolean;"}, k = 3, mv = {2, 0, 0})
    static final class g extends kotlin.jvm.internal.u implements z30.a<Boolean> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final g f4495b = new g();

        g() {
            super(0);
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke() {
            return Boolean.TRUE;
        }
    }

    /* JADX INFO: compiled from: CompositionLocals.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll6/e;", "a", "()Ll6/e;"}, k = 3, mv = {2, 0, 0})
    static final class h extends kotlin.jvm.internal.u implements z30.a<l6.e> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final h f4496b = new h();

        h() {
            super(0);
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final l6.e invoke() {
            c1.w("LocalDensity");
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: compiled from: CompositionLocals.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lt4/o;", "a", "()Lt4/o;"}, k = 3, mv = {2, 0, 0})
    static final class i extends kotlin.jvm.internal.u implements z30.a<t4.o> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final i f4497b = new i();

        i() {
            super(0);
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final t4.o invoke() {
            c1.w("LocalFocusManager");
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: compiled from: CompositionLocals.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lb6/m$b;", "a", "()Lb6/m$b;"}, k = 3, mv = {2, 0, 0})
    static final class j extends kotlin.jvm.internal.u implements z30.a<m.b> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final j f4498b = new j();

        j() {
            super(0);
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final m.b invoke() {
            c1.w("LocalFontFamilyResolver");
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: compiled from: CompositionLocals.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lb6/l$b;", "a", "()Lb6/l$b;"}, k = 3, mv = {2, 0, 0})
    static final class k extends kotlin.jvm.internal.u implements z30.a<l.b> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final k f4499b = new k();

        k() {
            super(0);
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final l.b invoke() {
            c1.w("LocalFontLoader");
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: compiled from: CompositionLocals.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv4/a3;", "a", "()Lv4/a3;"}, k = 3, mv = {2, 0, 0})
    static final class l extends kotlin.jvm.internal.u implements z30.a<v4.a3> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final l f4500b = new l();

        l() {
            super(0);
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final v4.a3 invoke() {
            c1.w("LocalGraphicsContext");
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: compiled from: CompositionLocals.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lc5/a;", "a", "()Lc5/a;"}, k = 3, mv = {2, 0, 0})
    static final class m extends kotlin.jvm.internal.u implements z30.a<c5.a> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final m f4501b = new m();

        m() {
            super(0);
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final c5.a invoke() {
            c1.w("LocalHapticFeedback");
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: compiled from: CompositionLocals.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ld5/b;", "a", "()Ld5/b;"}, k = 3, mv = {2, 0, 0})
    static final class n extends kotlin.jvm.internal.u implements z30.a<d5.b> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final n f4502b = new n();

        n() {
            super(0);
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final d5.b invoke() {
            c1.w("LocalInputManager");
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: compiled from: CompositionLocals.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll6/u;", "a", "()Ll6/u;"}, k = 3, mv = {2, 0, 0})
    static final class o extends kotlin.jvm.internal.u implements z30.a<l6.u> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final o f4503b = new o();

        o() {
            super(0);
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final l6.u invoke() {
            c1.w("LocalLayoutDirection");
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: compiled from: CompositionLocals.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lh5/w;", "a", "()Lh5/w;"}, k = 3, mv = {2, 0, 0})
    static final class p extends kotlin.jvm.internal.u implements z30.a<h5.w> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final p f4504b = new p();

        p() {
            super(0);
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final h5.w invoke() {
            return null;
        }
    }

    /* JADX INFO: compiled from: CompositionLocals.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/Boolean;"}, k = 3, mv = {2, 0, 0})
    static final class q extends kotlin.jvm.internal.u implements z30.a<Boolean> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final q f4505b = new q();

        q() {
            super(0);
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke() {
            return Boolean.FALSE;
        }
    }

    /* JADX INFO: compiled from: CompositionLocals.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/ui/platform/x2;", "a", "()Landroidx/compose/ui/platform/x2;"}, k = 3, mv = {2, 0, 0})
    static final class r extends kotlin.jvm.internal.u implements z30.a<x2> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final r f4506b = new r();

        r() {
            super(0);
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final x2 invoke() {
            return null;
        }
    }

    /* JADX INFO: compiled from: CompositionLocals.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lc6/v0;", "a", "()Lc6/v0;"}, k = 3, mv = {2, 0, 0})
    static final class s extends kotlin.jvm.internal.u implements z30.a<c6.v0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final s f4507b = new s();

        s() {
            super(0);
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final c6.v0 invoke() {
            return null;
        }
    }

    /* JADX INFO: compiled from: CompositionLocals.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/ui/platform/z2;", "a", "()Landroidx/compose/ui/platform/z2;"}, k = 3, mv = {2, 0, 0})
    static final class t extends kotlin.jvm.internal.u implements z30.a<z2> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final t f4508b = new t();

        t() {
            super(0);
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final z2 invoke() {
            c1.w("LocalTextToolbar");
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: compiled from: CompositionLocals.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/ui/platform/c3;", "a", "()Landroidx/compose/ui/platform/c3;"}, k = 3, mv = {2, 0, 0})
    static final class u extends kotlin.jvm.internal.u implements z30.a<c3> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final u f4509b = new u();

        u() {
            super(0);
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final c3 invoke() {
            c1.w("LocalUriHandler");
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: compiled from: CompositionLocals.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/ui/platform/h3;", "a", "()Landroidx/compose/ui/platform/h3;"}, k = 3, mv = {2, 0, 0})
    static final class v extends kotlin.jvm.internal.u implements z30.a<h3> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final v f4510b = new v();

        v() {
            super(0);
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final h3 invoke() {
            c1.w("LocalViewConfiguration");
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: compiled from: CompositionLocals.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/ui/platform/o3;", "a", "()Landroidx/compose/ui/platform/o3;"}, k = 3, mv = {2, 0, 0})
    static final class w extends kotlin.jvm.internal.u implements z30.a<o3> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final w f4511b = new w();

        w() {
            super(0);
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final o3 invoke() {
            c1.w("LocalWindowInfo");
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: compiled from: CompositionLocals.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class x extends kotlin.jvm.internal.u implements z30.p<InterfaceC3901q, Integer, l30.j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ n5.q1 f4512b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ c3 f4513c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ z30.p<InterfaceC3901q, Integer, l30.j0> f4514d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f4515e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        x(n5.q1 q1Var, c3 c3Var, z30.p<? super InterfaceC3901q, ? super Integer, l30.j0> pVar, int i11) {
            super(2);
            this.f4512b = q1Var;
            this.f4513c = c3Var;
            this.f4514d = pVar;
            this.f4515e = i11;
        }

        public final void a(InterfaceC3901q interfaceC3901q, int i11) {
            c1.a(this.f4512b, this.f4513c, this.f4514d, interfaceC3901q, C3905q3.a(this.f4515e | 1));
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ l30.j0 invoke(InterfaceC3901q interfaceC3901q, Integer num) {
            a(interfaceC3901q, num.intValue());
            return l30.j0.f45804a;
        }
    }

    public static final void a(n5.q1 q1Var, c3 c3Var, z30.p<? super InterfaceC3901q, ? super Integer, l30.j0> pVar, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(1925803616);
        if ((i11 & 6) == 0) {
            i12 = ((i11 & 8) == 0 ? interfaceC3901qJ.X(q1Var) : interfaceC3901qJ.G(q1Var) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= (i11 & 64) == 0 ? interfaceC3901qJ.X(c3Var) : interfaceC3901qJ.G(c3Var) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i12 |= interfaceC3901qJ.G(pVar) ? 256 : 128;
        }
        if (interfaceC3901qJ.q((i12 & 147) != 146, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1925803616, i12, -1, "androidx.compose.ui.platform.ProvideCommonCompositionLocals (CompositionLocals.kt:215)");
            }
            C3881n0.d(new C3877m3[]{f4466a.d(q1Var.getAccessibilityManager()), f4467b.d(q1Var.getAutofill()), f4469d.d(q1Var.getAutofillManager()), f4468c.d(q1Var.getAutofillTree()), f4470e.d(q1Var.getClipboardManager()), f4471f.d(q1Var.getClipboard()), f4473h.d(q1Var.getDensity()), f4474i.d(q1Var.getFocusOwner()), f4475j.e(q1Var.getFontLoader()), f4476k.e(q1Var.getFontFamilyResolver()), f4477l.d(q1Var.getHapticFeedBack()), f4478m.d(q1Var.getInputModeManager()), f4479n.d(q1Var.getLayoutDirection()), f4480o.d(q1Var.getTextInputService()), f4481p.d(q1Var.getSoftwareKeyboardController()), f4482q.d(q1Var.getTextToolbar()), f4483r.d(c3Var), f4484s.d(q1Var.getViewConfiguration()), f4485t.d(q1Var.getWindowInfo()), f4486u.d(q1Var.getPointerIconService()), f4472g.d(q1Var.getGraphicsContext()), i4.c.c().d(q1Var.getRetainedValuesStore())}, pVar, interfaceC3901qJ, ((i12 >> 3) & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) | C3877m3.f91614i);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901qJ.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new x(q1Var, c3Var, pVar, i11));
        }
    }

    public static final AbstractC3870l3<androidx.compose.ui.platform.i> c() {
        return f4466a;
    }

    public static final AbstractC3870l3<p4.q> d() {
        return f4469d;
    }

    public static final AbstractC3870l3<z0> e() {
        return f4471f;
    }

    public static final AbstractC3870l3<a1> f() {
        return f4470e;
    }

    public static final AbstractC3870l3<Boolean> g() {
        return f4488w;
    }

    public static final AbstractC3870l3<l6.e> h() {
        return f4473h;
    }

    public static final AbstractC3870l3<t4.o> i() {
        return f4474i;
    }

    public static final AbstractC3870l3<m.b> j() {
        return f4476k;
    }

    public static final AbstractC3870l3<v4.a3> k() {
        return f4472g;
    }

    public static final AbstractC3870l3<c5.a> l() {
        return f4477l;
    }

    public static final AbstractC3870l3<d5.b> m() {
        return f4478m;
    }

    public static final AbstractC3870l3<l6.u> n() {
        return f4479n;
    }

    public static final AbstractC3870l3<h5.w> o() {
        return f4486u;
    }

    public static final AbstractC3870l3<Boolean> p() {
        return f4487v;
    }

    public static final AbstractC3853j0<Boolean> q() {
        return f4487v;
    }

    public static final AbstractC3870l3<x2> r() {
        return f4481p;
    }

    public static final AbstractC3870l3<z2> s() {
        return f4482q;
    }

    public static final AbstractC3870l3<c3> t() {
        return f4483r;
    }

    public static final AbstractC3870l3<h3> u() {
        return f4484s;
    }

    public static final AbstractC3870l3<o3> v() {
        return f4485t;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Void w(String str) {
        throw new IllegalStateException(("CompositionLocal " + str + " not present").toString());
    }
}
