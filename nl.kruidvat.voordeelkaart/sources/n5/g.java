package n5;

import androidx.compose.ui.platform.h3;
import com.adyen.threeds2.R;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3888o0;
import kotlin.Metadata;

/* JADX INFO: compiled from: ComposeUiNode.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\b\ba\u0018\u0000 ,2\u00020\u0001:\u0001-R\u001c\u0010\u0007\u001a\u00020\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0003\u0010\u0004\"\u0004\b\u0005\u0010\u0006R\u001c\u0010\r\u001a\u00020\b8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\u0013\u001a\u00020\u000e8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0019\u001a\u00020\u00148&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001c\u0010\u001f\u001a\u00020\u001a8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001c\u0010%\u001a\u00020 8&@&X¦\u000e¢\u0006\f\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001c\u0010+\u001a\u00020&8&@&X¦\u000e¢\u0006\f\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006.À\u0006\u0001"}, d2 = {"Ln5/g;", "", "Ll5/v0;", "getMeasurePolicy", "()Ll5/v0;", "n", "(Ll5/v0;)V", "measurePolicy", "Ll6/u;", "getLayoutDirection", "()Ll6/u;", "c", "(Ll6/u;)V", "layoutDirection", "Ll6/e;", "getDensity", "()Ll6/e;", "b", "(Ll6/e;)V", "density", "Lo4/m;", "getModifier", "()Lo4/m;", "p", "(Lo4/m;)V", "modifier", "Landroidx/compose/ui/platform/h3;", "getViewConfiguration", "()Landroidx/compose/ui/platform/h3;", "k", "(Landroidx/compose/ui/platform/h3;)V", "viewConfiguration", "Lz3/o0;", "getCompositionLocalMap", "()Lz3/o0;", "e", "(Lz3/o0;)V", "compositionLocalMap", "", "getCompositeKeyHash", "()I", "f", "(I)V", "compositeKeyHash", "V", "a", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface g {

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.f51211a;

    /* JADX INFO: renamed from: n5.g$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ComposeUiNode.kt */
    @Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\bR\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0007\u001a\u0004\b\u000b\u0010\bR)\u0010\u0014\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R)\u0010\u0017\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u000f0\r8\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0016\u0010\u0013R)\u0010\u001a\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u000f0\r8\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0011\u001a\u0004\b\u0019\u0010\u0013R)\u0010\u001c\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u000f0\r8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0011\u001a\u0004\b\u0010\u0010\u0013R)\u0010 \u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u000f0\r8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0011\u001a\u0004\b\u001f\u0010\u0013R)\u0010$\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u000f0\r8\u0006¢\u0006\f\n\u0004\b\"\u0010\u0011\u001a\u0004\b#\u0010\u0013R)\u0010'\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u000f0\r8\u0006¢\u0006\f\n\u0004\b&\u0010\u0011\u001a\u0004\b\n\u0010\u0013R#\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000f0(8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,¨\u0006."}, d2 = {"Ln5/g$a;", "", "<init>", "()V", "Lkotlin/Function0;", "Ln5/g;", "b", "Lz30/a;", "()Lz30/a;", "Constructor", "c", "g", "VirtualConstructor", "Lkotlin/Function2;", "Lo4/m;", "Ll30/j0;", "d", "Lz30/p;", "e", "()Lz30/p;", "SetModifier", "Ll6/e;", "getSetDensity", "SetDensity", "Lz3/o0;", "f", "SetResolvedCompositionLocals", "Ll5/v0;", "SetMeasurePolicy", "Ll6/u;", "h", "getSetLayoutDirection", "SetLayoutDirection", "Landroidx/compose/ui/platform/h3;", "i", "getSetViewConfiguration", "SetViewConfiguration", "", "j", "SetCompositeKeyHash", "Lkotlin/Function1;", "k", "Lz30/l;", "a", "()Lz30/l;", "ApplyOnDeactivatedNodeAssertion", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ Companion f51211a = new Companion();

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private static final z30.a<g> Constructor = j0.INSTANCE.a();

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private static final z30.a<g> VirtualConstructor = i.f51230b;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private static final z30.p<g, o4.m, l30.j0> SetModifier = f.f51227b;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private static final z30.p<g, l6.e, l30.j0> SetDensity = c.f51224b;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        private static final z30.p<g, InterfaceC3888o0, l30.j0> SetResolvedCompositionLocals = C0775g.f51228b;

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
        private static final z30.p<g, InterfaceC2455v0, l30.j0> SetMeasurePolicy = e.f51226b;

        /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
        private static final z30.p<g, l6.u, l30.j0> SetLayoutDirection = d.f51225b;

        /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
        private static final z30.p<g, h3, l30.j0> SetViewConfiguration = h.f51229b;

        /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
        private static final z30.p<g, Integer, l30.j0> SetCompositeKeyHash = b.f51223b;

        /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
        private static final z30.l<g, l30.j0> ApplyOnDeactivatedNodeAssertion = C0774a.f51222b;

        /* JADX INFO: renamed from: n5.g$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ComposeUiNode.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ln5/g;", "Ll30/j0;", "a", "(Ln5/g;)V"}, k = 3, mv = {2, 0, 0})
        static final class C0774a extends kotlin.jvm.internal.u implements z30.l<g, l30.j0> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public static final C0774a f51222b = new C0774a();

            C0774a() {
                super(1);
            }

            public final void a(g gVar) {
                j0 j0Var = gVar instanceof j0 ? (j0) gVar : null;
                if (j0Var == null || !j0Var.getIsDeactivated()) {
                    return;
                }
                throw new IllegalStateException("Apply is called on deactivated node " + gVar);
            }

            @Override // z30.l
            public /* bridge */ /* synthetic */ l30.j0 invoke(g gVar) {
                a(gVar);
                return l30.j0.f45804a;
            }
        }

        /* JADX INFO: renamed from: n5.g$a$b */
        /* JADX INFO: compiled from: ComposeUiNode.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Ln5/g;", "", "it", "Ll30/j0;", "a", "(Ln5/g;I)V"}, k = 3, mv = {2, 0, 0})
        static final class b extends kotlin.jvm.internal.u implements z30.p<g, Integer, l30.j0> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public static final b f51223b = new b();

            b() {
                super(2);
            }

            public final void a(g gVar, int i11) {
                gVar.f(i11);
            }

            @Override // z30.p
            public /* bridge */ /* synthetic */ l30.j0 invoke(g gVar, Integer num) {
                a(gVar, num.intValue());
                return l30.j0.f45804a;
            }
        }

        /* JADX INFO: renamed from: n5.g$a$c */
        /* JADX INFO: compiled from: ComposeUiNode.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Ln5/g;", "Ll6/e;", "it", "Ll30/j0;", "a", "(Ln5/g;Ll6/e;)V"}, k = 3, mv = {2, 0, 0})
        static final class c extends kotlin.jvm.internal.u implements z30.p<g, l6.e, l30.j0> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public static final c f51224b = new c();

            c() {
                super(2);
            }

            public final void a(g gVar, l6.e eVar) {
                gVar.b(eVar);
            }

            @Override // z30.p
            public /* bridge */ /* synthetic */ l30.j0 invoke(g gVar, l6.e eVar) {
                a(gVar, eVar);
                return l30.j0.f45804a;
            }
        }

        /* JADX INFO: renamed from: n5.g$a$d */
        /* JADX INFO: compiled from: ComposeUiNode.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Ln5/g;", "Ll6/u;", "it", "Ll30/j0;", "a", "(Ln5/g;Ll6/u;)V"}, k = 3, mv = {2, 0, 0})
        static final class d extends kotlin.jvm.internal.u implements z30.p<g, l6.u, l30.j0> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public static final d f51225b = new d();

            d() {
                super(2);
            }

            public final void a(g gVar, l6.u uVar) {
                gVar.c(uVar);
            }

            @Override // z30.p
            public /* bridge */ /* synthetic */ l30.j0 invoke(g gVar, l6.u uVar) {
                a(gVar, uVar);
                return l30.j0.f45804a;
            }
        }

        /* JADX INFO: renamed from: n5.g$a$e */
        /* JADX INFO: compiled from: ComposeUiNode.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Ln5/g;", "Ll5/v0;", "it", "Ll30/j0;", "a", "(Ln5/g;Ll5/v0;)V"}, k = 3, mv = {2, 0, 0})
        static final class e extends kotlin.jvm.internal.u implements z30.p<g, InterfaceC2455v0, l30.j0> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public static final e f51226b = new e();

            e() {
                super(2);
            }

            public final void a(g gVar, InterfaceC2455v0 interfaceC2455v0) {
                gVar.n(interfaceC2455v0);
            }

            @Override // z30.p
            public /* bridge */ /* synthetic */ l30.j0 invoke(g gVar, InterfaceC2455v0 interfaceC2455v0) {
                a(gVar, interfaceC2455v0);
                return l30.j0.f45804a;
            }
        }

        /* JADX INFO: renamed from: n5.g$a$f */
        /* JADX INFO: compiled from: ComposeUiNode.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Ln5/g;", "Lo4/m;", "it", "Ll30/j0;", "a", "(Ln5/g;Lo4/m;)V"}, k = 3, mv = {2, 0, 0})
        static final class f extends kotlin.jvm.internal.u implements z30.p<g, o4.m, l30.j0> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public static final f f51227b = new f();

            f() {
                super(2);
            }

            public final void a(g gVar, o4.m mVar) {
                gVar.p(mVar);
            }

            @Override // z30.p
            public /* bridge */ /* synthetic */ l30.j0 invoke(g gVar, o4.m mVar) {
                a(gVar, mVar);
                return l30.j0.f45804a;
            }
        }

        /* JADX INFO: renamed from: n5.g$a$g, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ComposeUiNode.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Ln5/g;", "Lz3/o0;", "it", "Ll30/j0;", "a", "(Ln5/g;Lz3/o0;)V"}, k = 3, mv = {2, 0, 0})
        static final class C0775g extends kotlin.jvm.internal.u implements z30.p<g, InterfaceC3888o0, l30.j0> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public static final C0775g f51228b = new C0775g();

            C0775g() {
                super(2);
            }

            public final void a(g gVar, InterfaceC3888o0 interfaceC3888o0) {
                gVar.e(interfaceC3888o0);
            }

            @Override // z30.p
            public /* bridge */ /* synthetic */ l30.j0 invoke(g gVar, InterfaceC3888o0 interfaceC3888o0) {
                a(gVar, interfaceC3888o0);
                return l30.j0.f45804a;
            }
        }

        /* JADX INFO: renamed from: n5.g$a$h */
        /* JADX INFO: compiled from: ComposeUiNode.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Ln5/g;", "Landroidx/compose/ui/platform/h3;", "it", "Ll30/j0;", "a", "(Ln5/g;Landroidx/compose/ui/platform/h3;)V"}, k = 3, mv = {2, 0, 0})
        static final class h extends kotlin.jvm.internal.u implements z30.p<g, h3, l30.j0> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public static final h f51229b = new h();

            h() {
                super(2);
            }

            public final void a(g gVar, h3 h3Var) {
                gVar.k(h3Var);
            }

            @Override // z30.p
            public /* bridge */ /* synthetic */ l30.j0 invoke(g gVar, h3 h3Var) {
                a(gVar, h3Var);
                return l30.j0.f45804a;
            }
        }

        /* JADX INFO: renamed from: n5.g$a$i */
        /* JADX INFO: compiled from: ComposeUiNode.kt */
        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ln5/j0;", "a", "()Ln5/j0;"}, k = 3, mv = {2, 0, 0})
        static final class i extends kotlin.jvm.internal.u implements z30.a<j0> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public static final i f51230b = new i();

            i() {
                super(0);
            }

            @Override // z30.a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final j0 invoke() {
                return new j0(true, 0, 2, null);
            }
        }

        private Companion() {
        }

        public final z30.l<g, l30.j0> a() {
            return ApplyOnDeactivatedNodeAssertion;
        }

        public final z30.a<g> b() {
            return Constructor;
        }

        public final z30.p<g, Integer, l30.j0> c() {
            return SetCompositeKeyHash;
        }

        public final z30.p<g, InterfaceC2455v0, l30.j0> d() {
            return SetMeasurePolicy;
        }

        public final z30.p<g, o4.m, l30.j0> e() {
            return SetModifier;
        }

        public final z30.p<g, InterfaceC3888o0, l30.j0> f() {
            return SetResolvedCompositionLocals;
        }

        public final z30.a<g> g() {
            return VirtualConstructor;
        }
    }

    void b(l6.e eVar);

    void c(l6.u uVar);

    void e(InterfaceC3888o0 interfaceC3888o0);

    void f(int i11);

    void k(h3 h3Var);

    void n(InterfaceC2455v0 interfaceC2455v0);

    void p(o4.m mVar);
}
