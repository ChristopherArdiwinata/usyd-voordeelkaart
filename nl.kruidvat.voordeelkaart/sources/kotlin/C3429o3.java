package kotlin;

import androidx.compose.ui.platform.z1;
import com.adyen.threeds2.R;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import h4.f;
import i2.a1;
import i2.g2;
import i2.h0;
import i2.o;
import i2.o3;
import i2.r2;
import i2.u2;
import kotlin.C3804c0;
import kotlin.C3873m;
import kotlin.C3877m3;
import kotlin.C3881n0;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.s;
import l30.j0;
import l6.i;
import n2.BorderStroke;
import n2.g3;
import n2.v2;
import n5.g;
import o4.e;
import o4.k;
import o4.m;
import t2.e2;
import t2.e3;
import t2.f0;
import t2.g2;
import t2.h3;
import t2.i0;
import t2.j;
import t2.q3;
import t2.t3;
import t2.u3;
import t2.x3;
import t2.y;
import v4.c3;
import v4.d3;
import v4.e4;
import v4.m4;
import v4.r1;
import y3.u;
import z30.p;
import z30.q;

/* JADX INFO: renamed from: v3.o3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Menu.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u0007\n\u0002\b\u0003\u001ay\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u0013H\u0001¢\u0006\u0004\b\u0017\u0010\u0018\u001au\u0010%\u001a\u00020\u00152\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00150\u00192\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00150\u00192\u0006\u0010\u0001\u001a\u00020\u00002\u000e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00192\u000e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00192\u0006\u0010\u001e\u001a\u00020\u00032\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!2\b\u0010$\u001a\u0004\u0018\u00010#H\u0001¢\u0006\u0004\b%\u0010&\u001a\u001f\u0010*\u001a\u00020\u00062\u0006\u0010(\u001a\u00020'2\u0006\u0010)\u001a\u00020'H\u0000¢\u0006\u0004\b*\u0010+\"\u001a\u00100\u001a\u00020\u000e8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0014\u00102\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010-\"\u0014\u00104\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010-\"\u001a\u00106\u001a\u00020\u000e8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0017\u0010-\u001a\u0004\b5\u0010/\"\u0014\u00108\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u0010-\"\u0014\u0010:\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010-¨\u0006>²\u0006\f\u0010<\u001a\u00020;8\nX\u008a\u0084\u0002²\u0006\f\u0010=\u001a\u00020;8\nX\u008a\u0084\u0002"}, d2 = {"Lo4/m;", "modifier", "Li2/a1;", "", "expandedState", "Lz3/i2;", "Lv4/m4;", "transformOriginState", "Ln2/g3;", "scrollState", "Lv4/e4;", "shape", "Lv4/r1;", "containerColor", "Ll6/i;", "tonalElevation", "shadowElevation", "Ln2/x;", "border", "Lkotlin/Function1;", "Lt2/i0;", "Ll30/j0;", "content", "d", "(Lo4/m;Li2/a1;Lz3/i2;Ln2/g3;Lv4/e4;JFFLn2/x;Lz30/q;Lz3/q;I)V", "Lkotlin/Function0;", "text", "onClick", "leadingIcon", "trailingIcon", "enabled", "Lv3/k3;", "colors", "Lt2/h3;", "contentPadding", "Lr2/m;", "interactionSource", "i", "(Lz30/p;Lz30/a;Lo4/m;Lz30/p;Lz30/p;ZLv3/k3;Lt2/h3;Lr2/m;Lz3/q;I)V", "Ll6/q;", "anchorBounds", "menuBounds", "l", "(Ll6/q;Ll6/q;)J", "a", "F", "n", "()F", "MenuVerticalMargin", "b", "MenuListItemContainerHeight", "c", "DropdownMenuItemHorizontalPadding", "m", "DropdownMenuVerticalPadding", "e", "DropdownMenuItemDefaultMinWidth", "f", "DropdownMenuItemDefaultMaxWidth", "", "scale", "alpha", "material3"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3429o3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f78785a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f78786b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f78787c = i.j(12);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final float f78788d = i.j(8);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final float f78789e = i.j(R.styleable.AppCompatTheme_toolbarNavigationButtonStyle);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final float f78790f = i.j(280);

    /* JADX INFO: renamed from: v3.o3$a */
    /* JADX INFO: compiled from: Menu.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a implements p<InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ m f78791a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ g3 f78792b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ q<i0, InterfaceC3901q, Integer, j0> f78793c;

        /* JADX WARN: Multi-variable type inference failed */
        a(m mVar, g3 g3Var, q<? super i0, ? super InterfaceC3901q, ? super Integer, j0> qVar) {
            this.f78791a = mVar;
            this.f78792b = g3Var;
            this.f78793c = qVar;
        }

        public final void a(InterfaceC3901q interfaceC3901q, int i11) {
            if (!interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
                interfaceC3901q.N();
                return;
            }
            if (C3804c0.m()) {
                C3804c0.q(-1463404422, i11, -1, "androidx.compose.material3.DropdownMenuContent.<anonymous> (Menu.kt:406)");
            }
            m mVarI = v2.i(e2.b(e3.p(this.f78791a, 0.0f, C3429o3.m(), 1, null), g2.Max), this.f78792b, false, null, false, 14, null);
            q<i0, InterfaceC3901q, Integer, j0> qVar = this.f78793c;
            InterfaceC2455v0 interfaceC2455v0A = f0.a(j.f70622a.k(), e.INSTANCE.k(), interfaceC3901q, 0);
            int iA = C3873m.a(interfaceC3901q, 0);
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            m mVarE = k.e(interfaceC3901q, mVarI);
            g.Companion companion = g.INSTANCE;
            z30.a<g> aVarB = companion.b();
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion.f());
            p<g, Integer, j0> pVarC = companion.c();
            if (interfaceC3901qC.getInserting() || !s.e(interfaceC3901qC.E(), Integer.valueOf(iA))) {
                interfaceC3901qC.w(Integer.valueOf(iA));
                interfaceC3901qC.f(Integer.valueOf(iA), pVarC);
            }
            C3970z5.i(interfaceC3901qC, mVarE, companion.e());
            qVar.invoke(t2.j0.f70646a, interfaceC3901q, 6);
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

    /* JADX INFO: renamed from: v3.o3$b */
    /* JADX INFO: compiled from: Menu.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class b implements q<g2.b<Boolean>, InterfaceC3901q, Integer, h0<Float>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ h0<Float> f78794a;

        b(h0<Float> h0Var) {
            this.f78794a = h0Var;
        }

        public final h0<Float> a(g2.b<Boolean> bVar, InterfaceC3901q interfaceC3901q, int i11) {
            interfaceC3901q.Y(2839488);
            if (C3804c0.m()) {
                C3804c0.q(2839488, i11, -1, "androidx.compose.material3.DropdownMenuContent.<anonymous> (Menu.kt:381)");
            }
            h0<Float> h0Var = this.f78794a;
            if (C3804c0.m()) {
                C3804c0.p();
            }
            interfaceC3901q.R();
            return h0Var;
        }

        @Override // z30.q
        public /* bridge */ /* synthetic */ h0<Float> invoke(g2.b<Boolean> bVar, InterfaceC3901q interfaceC3901q, Integer num) {
            return a(bVar, interfaceC3901q, num.intValue());
        }
    }

    /* JADX INFO: renamed from: v3.o3$c */
    /* JADX INFO: compiled from: Menu.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class c implements q<g2.b<Boolean>, InterfaceC3901q, Integer, h0<Float>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ h0<Float> f78795a;

        c(h0<Float> h0Var) {
            this.f78795a = h0Var;
        }

        public final h0<Float> a(g2.b<Boolean> bVar, InterfaceC3901q interfaceC3901q, int i11) {
            interfaceC3901q.Y(-745957716);
            if (C3804c0.m()) {
                C3804c0.q(-745957716, i11, -1, "androidx.compose.material3.DropdownMenuContent.<anonymous> (Menu.kt:376)");
            }
            h0<Float> h0Var = this.f78795a;
            if (C3804c0.m()) {
                C3804c0.p();
            }
            interfaceC3901q.R();
            return h0Var;
        }

        @Override // z30.q
        public /* bridge */ /* synthetic */ h0<Float> invoke(g2.b<Boolean> bVar, InterfaceC3901q interfaceC3901q, Integer num) {
            return a(bVar, interfaceC3901q, num.intValue());
        }
    }

    /* JADX INFO: renamed from: v3.o3$d */
    /* JADX INFO: compiled from: Menu.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class d implements p<InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ p<InterfaceC3901q, Integer, j0> f78796a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C3369k3 f78797b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f78798c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ p<InterfaceC3901q, Integer, j0> f78799d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ t3 f78800e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ p<InterfaceC3901q, Integer, j0> f78801f;

        /* JADX INFO: renamed from: v3.o3$d$a */
        /* JADX INFO: compiled from: Menu.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class a implements p<InterfaceC3901q, Integer, j0> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ p<InterfaceC3901q, Integer, j0> f78802a;

            /* JADX WARN: Multi-variable type inference failed */
            a(p<? super InterfaceC3901q, ? super Integer, j0> pVar) {
                this.f78802a = pVar;
            }

            public final void a(InterfaceC3901q interfaceC3901q, int i11) {
                if (!interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
                    interfaceC3901q.N();
                    return;
                }
                if (C3804c0.m()) {
                    C3804c0.q(1241781204, i11, -1, "androidx.compose.material3.DropdownMenuItemContent.<anonymous>.<anonymous>.<anonymous> (Menu.kt:454)");
                }
                m mVarB = x3.b(m.INSTANCE, y3.s.f89424a.i(), 0.0f, 2, null);
                p<InterfaceC3901q, Integer, j0> pVar = this.f78802a;
                InterfaceC2455v0 interfaceC2455v0I = t2.s.i(e.INSTANCE.o(), false);
                int iA = C3873m.a(interfaceC3901q, 0);
                InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
                m mVarE = k.e(interfaceC3901q, mVarB);
                g.Companion companion = g.INSTANCE;
                z30.a<g> aVarB = companion.b();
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
                C3970z5.i(interfaceC3901qC, interfaceC2455v0I, companion.d());
                C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion.f());
                p<g, Integer, j0> pVarC = companion.c();
                if (interfaceC3901qC.getInserting() || !s.e(interfaceC3901qC.E(), Integer.valueOf(iA))) {
                    interfaceC3901qC.w(Integer.valueOf(iA));
                    interfaceC3901qC.f(Integer.valueOf(iA), pVarC);
                }
                C3970z5.i(interfaceC3901qC, mVarE, companion.e());
                y yVar = y.f70889a;
                pVar.invoke(interfaceC3901q, 0);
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

        /* JADX INFO: renamed from: v3.o3$d$b */
        /* JADX INFO: compiled from: Menu.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class b implements p<InterfaceC3901q, Integer, j0> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ t3 f78803a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ p<InterfaceC3901q, Integer, j0> f78804b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ p<InterfaceC3901q, Integer, j0> f78805c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ p<InterfaceC3901q, Integer, j0> f78806d;

            /* JADX WARN: Multi-variable type inference failed */
            b(t3 t3Var, p<? super InterfaceC3901q, ? super Integer, j0> pVar, p<? super InterfaceC3901q, ? super Integer, j0> pVar2, p<? super InterfaceC3901q, ? super Integer, j0> pVar3) {
                this.f78803a = t3Var;
                this.f78804b = pVar;
                this.f78805c = pVar2;
                this.f78806d = pVar3;
            }

            public final void a(InterfaceC3901q interfaceC3901q, int i11) {
                if (!interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
                    interfaceC3901q.N();
                    return;
                }
                if (C3804c0.m()) {
                    C3804c0.q(-893579015, i11, -1, "androidx.compose.material3.DropdownMenuItemContent.<anonymous>.<anonymous>.<anonymous> (Menu.kt:460)");
                }
                m mVarR = e3.r(t3.e(this.f78803a, m.INSTANCE, 1.0f, false, 2, null), this.f78804b != null ? C3429o3.f78787c : i.j(0), 0.0f, this.f78805c != null ? C3429o3.f78787c : i.j(0), 0.0f, 10, null);
                p<InterfaceC3901q, Integer, j0> pVar = this.f78806d;
                InterfaceC2455v0 interfaceC2455v0I = t2.s.i(e.INSTANCE.o(), false);
                int iA = C3873m.a(interfaceC3901q, 0);
                InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
                m mVarE = k.e(interfaceC3901q, mVarR);
                g.Companion companion = g.INSTANCE;
                z30.a<g> aVarB = companion.b();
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
                C3970z5.i(interfaceC3901qC, interfaceC2455v0I, companion.d());
                C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion.f());
                p<g, Integer, j0> pVarC = companion.c();
                if (interfaceC3901qC.getInserting() || !s.e(interfaceC3901qC.E(), Integer.valueOf(iA))) {
                    interfaceC3901qC.w(Integer.valueOf(iA));
                    interfaceC3901qC.f(Integer.valueOf(iA), pVarC);
                }
                C3970z5.i(interfaceC3901qC, mVarE, companion.e());
                y yVar = y.f70889a;
                pVar.invoke(interfaceC3901q, 0);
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

        /* JADX INFO: renamed from: v3.o3$d$c */
        /* JADX INFO: compiled from: Menu.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class c implements p<InterfaceC3901q, Integer, j0> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ p<InterfaceC3901q, Integer, j0> f78807a;

            /* JADX WARN: Multi-variable type inference failed */
            c(p<? super InterfaceC3901q, ? super Integer, j0> pVar) {
                this.f78807a = pVar;
            }

            public final void a(InterfaceC3901q interfaceC3901q, int i11) {
                if (!interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
                    interfaceC3901q.N();
                    return;
                }
                if (C3804c0.m()) {
                    C3804c0.q(-782441013, i11, -1, "androidx.compose.material3.DropdownMenuItemContent.<anonymous>.<anonymous>.<anonymous> (Menu.kt:484)");
                }
                m mVarB = x3.b(m.INSTANCE, y3.s.f89424a.k(), 0.0f, 2, null);
                p<InterfaceC3901q, Integer, j0> pVar = this.f78807a;
                InterfaceC2455v0 interfaceC2455v0I = t2.s.i(e.INSTANCE.o(), false);
                int iA = C3873m.a(interfaceC3901q, 0);
                InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
                m mVarE = k.e(interfaceC3901q, mVarB);
                g.Companion companion = g.INSTANCE;
                z30.a<g> aVarB = companion.b();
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
                C3970z5.i(interfaceC3901qC, interfaceC2455v0I, companion.d());
                C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion.f());
                p<g, Integer, j0> pVarC = companion.c();
                if (interfaceC3901qC.getInserting() || !s.e(interfaceC3901qC.E(), Integer.valueOf(iA))) {
                    interfaceC3901qC.w(Integer.valueOf(iA));
                    interfaceC3901qC.f(Integer.valueOf(iA), pVarC);
                }
                C3970z5.i(interfaceC3901qC, mVarE, companion.e());
                y yVar = y.f70889a;
                pVar.invoke(interfaceC3901q, 0);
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

        /* JADX WARN: Multi-variable type inference failed */
        d(p<? super InterfaceC3901q, ? super Integer, j0> pVar, C3369k3 c3369k3, boolean z11, p<? super InterfaceC3901q, ? super Integer, j0> pVar2, t3 t3Var, p<? super InterfaceC3901q, ? super Integer, j0> pVar3) {
            this.f78796a = pVar;
            this.f78797b = c3369k3;
            this.f78798c = z11;
            this.f78799d = pVar2;
            this.f78800e = t3Var;
            this.f78801f = pVar3;
        }

        public final void a(InterfaceC3901q interfaceC3901q, int i11) {
            if (!interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
                interfaceC3901q.N();
                return;
            }
            if (C3804c0.m()) {
                C3804c0.q(865999929, i11, -1, "androidx.compose.material3.DropdownMenuItemContent.<anonymous>.<anonymous> (Menu.kt:450)");
            }
            if (this.f78796a != null) {
                interfaceC3901q.Y(-864613220);
                C3881n0.c(C3412n1.a().d(r1.j(this.f78797b.a(this.f78798c))), h4.m.e(1241781204, true, new a(this.f78796a), interfaceC3901q, 54), interfaceC3901q, C3877m3.f91614i | 48);
                interfaceC3901q.R();
            } else {
                interfaceC3901q.Y(-864293207);
                interfaceC3901q.R();
            }
            C3877m3<r1> c3877m3D = C3412n1.a().d(r1.j(this.f78797b.b(this.f78798c)));
            f fVarE = h4.m.e(-893579015, true, new b(this.f78800e, this.f78796a, this.f78799d, this.f78801f), interfaceC3901q, 54);
            int i12 = C3877m3.f91614i;
            C3881n0.c(c3877m3D, fVarE, interfaceC3901q, i12 | 48);
            if (this.f78799d != null) {
                interfaceC3901q.Y(-863394951);
                C3881n0.c(C3412n1.a().d(r1.j(this.f78797b.c(this.f78798c))), h4.m.e(-782441013, true, new c(this.f78799d), interfaceC3901q, 54), interfaceC3901q, i12 | 48);
                interfaceC3901q.R();
            } else {
                interfaceC3901q.Y(-863072055);
                interfaceC3901q.R();
            }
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

    static {
        float f11 = 48;
        f78785a = i.j(f11);
        f78786b = i.j(f11);
    }

    public static final void d(final m mVar, final a1<Boolean> a1Var, final InterfaceC3848i2<m4> interfaceC3848i2, final g3 g3Var, final e4 e4Var, final long j11, final float f11, final float f12, final BorderStroke borderStroke, final q<? super i0, ? super InterfaceC3901q, ? super Integer, j0> qVar, InterfaceC3901q interfaceC3901q, final int i11) throws Throwable {
        int i12;
        InterfaceC3901q interfaceC3901q2;
        boolean z11;
        Object obj;
        int i13;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(848986741);
        if ((i11 & 6) == 0) {
            i12 = (interfaceC3901qJ.X(mVar) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= (i11 & 64) == 0 ? interfaceC3901qJ.X(a1Var) : interfaceC3901qJ.G(a1Var) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i12 |= interfaceC3901qJ.X(interfaceC3848i2) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i12 |= interfaceC3901qJ.X(g3Var) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if ((i11 & 24576) == 0) {
            i12 |= interfaceC3901qJ.X(e4Var) ? 16384 : 8192;
        }
        if ((196608 & i11) == 0) {
            i12 |= interfaceC3901qJ.e(j11) ? WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT : WXMediaMessage.THUMB_LENGTH_LIMIT;
        }
        if ((i11 & 1572864) == 0) {
            i12 |= interfaceC3901qJ.c(f11) ? 1048576 : 524288;
        }
        if ((i11 & 12582912) == 0) {
            i12 |= interfaceC3901qJ.c(f12) ? 8388608 : 4194304;
        }
        if ((i11 & 100663296) == 0) {
            i12 |= interfaceC3901qJ.X(borderStroke) ? 67108864 : 33554432;
        }
        if ((i11 & 805306368) == 0) {
            i12 |= interfaceC3901qJ.G(qVar) ? 536870912 : 268435456;
        }
        if (interfaceC3901qJ.q((i12 & 306783379) != 306783378, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(848986741, i12, -1, "androidx.compose.material3.DropdownMenuContent (Menu.kt:369)");
            }
            i2.g2 g2VarY = r2.y(a1Var, "DropDownMenu", interfaceC3901qJ, a1.f36005d | 48 | ((i12 >> 3) & 14), 0);
            h0 h0VarB = C3296f5.b(u.FastSpatial, interfaceC3901qJ, 6);
            h0 h0VarB2 = C3296f5.b(u.FastEffects, interfaceC3901qJ, 6);
            c cVar = new c(h0VarB);
            l lVar = l.f45120a;
            u2<Float, o> u2VarL = o3.L(lVar);
            boolean zBooleanValue = ((Boolean) g2VarY.p()).booleanValue();
            interfaceC3901qJ.Y(143964305);
            if (C3804c0.m()) {
                C3804c0.q(143964305, 0, -1, "androidx.compose.material3.DropdownMenuContent.<anonymous> (Menu.kt:377)");
            }
            float f13 = zBooleanValue ? 1.0f : 0.8f;
            if (C3804c0.m()) {
                C3804c0.p();
            }
            interfaceC3901qJ.R();
            Float fValueOf = Float.valueOf(f13);
            boolean zBooleanValue2 = ((Boolean) g2VarY.x()).booleanValue();
            interfaceC3901qJ.Y(143964305);
            if (C3804c0.m()) {
                C3804c0.q(143964305, 0, -1, "androidx.compose.material3.DropdownMenuContent.<anonymous> (Menu.kt:377)");
            }
            float f14 = zBooleanValue2 ? 1.0f : 0.8f;
            if (C3804c0.m()) {
                C3804c0.p();
            }
            interfaceC3901qJ.R();
            final InterfaceC3928t5 interfaceC3928t5T = r2.t(g2VarY, fValueOf, Float.valueOf(f14), cVar.invoke(g2VarY.v(), interfaceC3901qJ, 0), u2VarL, "FloatAnimation", interfaceC3901qJ, 0);
            b bVar = new b(h0VarB2);
            u2<Float, o> u2VarL2 = o3.L(lVar);
            boolean zBooleanValue3 = ((Boolean) g2VarY.p()).booleanValue();
            interfaceC3901qJ.Y(892761509);
            if (C3804c0.m()) {
                C3804c0.q(892761509, 0, -1, "androidx.compose.material3.DropdownMenuContent.<anonymous> (Menu.kt:382)");
            }
            float f15 = zBooleanValue3 ? 1.0f : 0.0f;
            if (C3804c0.m()) {
                C3804c0.p();
            }
            interfaceC3901qJ.R();
            Float fValueOf2 = Float.valueOf(f15);
            boolean zBooleanValue4 = ((Boolean) g2VarY.x()).booleanValue();
            interfaceC3901qJ.Y(892761509);
            if (C3804c0.m()) {
                z11 = false;
                C3804c0.q(892761509, 0, -1, "androidx.compose.material3.DropdownMenuContent.<anonymous> (Menu.kt:382)");
            } else {
                z11 = false;
            }
            float f16 = zBooleanValue4 ? 1.0f : 0.0f;
            if (C3804c0.m()) {
                C3804c0.p();
            }
            interfaceC3901qJ.R();
            boolean z12 = z11;
            final InterfaceC3928t5 interfaceC3928t5T2 = r2.t(g2VarY, fValueOf2, Float.valueOf(f16), bVar.invoke(g2VarY.v(), interfaceC3901qJ, 0), u2VarL2, "FloatAnimation", interfaceC3901qJ, 0);
            final boolean zBooleanValue5 = ((Boolean) interfaceC3901qJ.Q(z1.a())).booleanValue();
            m.Companion companion = m.INSTANCE;
            boolean zB = interfaceC3901qJ.b(zBooleanValue5) | interfaceC3901qJ.X(interfaceC3928t5T) | (((i12 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) == 32 || ((i12 & 64) != 0 && interfaceC3901qJ.G(a1Var))) ? true : z12) | interfaceC3901qJ.X(interfaceC3928t5T2);
            if ((i12 & 896) == 256) {
                z12 = true;
            }
            boolean z13 = zB | z12;
            Object objE = interfaceC3901qJ.E();
            if (z13 || objE == InterfaceC3901q.INSTANCE.a()) {
                i13 = i12;
                obj = new z30.l() { // from class: v3.l3
                    @Override // z30.l
                    public final Object invoke(Object obj2) {
                        return C3429o3.g(zBooleanValue5, a1Var, interfaceC3848i2, interfaceC3928t5T, interfaceC3928t5T2, (d3) obj2);
                    }
                };
                interfaceC3901qJ.w(obj);
            } else {
                obj = objE;
                i13 = i12;
            }
            int i14 = i13 >> 9;
            int i15 = i13 >> 6;
            C3480r9.c(c3.c(companion, (z30.l) obj), e4Var, j11, 0L, f11, f12, borderStroke, h4.m.e(-1463404422, true, new a(mVar, g3Var, qVar), interfaceC3901qJ, 54), interfaceC3901qJ, (i14 & 896) | (i14 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) | 12582912 | (57344 & i15) | (458752 & i15) | (i15 & 3670016), 8);
            interfaceC3901q2 = interfaceC3901qJ;
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new p() { // from class: v3.m3
                @Override // z30.p
                public final Object invoke(Object obj2, Object obj3) {
                    return C3429o3.h(mVar, a1Var, interfaceC3848i2, g3Var, e4Var, j11, f11, f12, borderStroke, qVar, i11, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    private static final float e(InterfaceC3928t5<Float> interfaceC3928t5) {
        return interfaceC3928t5.getValue().floatValue();
    }

    private static final float f(InterfaceC3928t5<Float> interfaceC3928t5) {
        return interfaceC3928t5.getValue().floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 g(boolean z11, a1 a1Var, InterfaceC3848i2 interfaceC3848i2, InterfaceC3928t5 interfaceC3928t5, InterfaceC3928t5 interfaceC3928t52, d3 d3Var) {
        float fE = 0.8f;
        float f11 = 1.0f;
        d3Var.n(!z11 ? e(interfaceC3928t5) : ((Boolean) a1Var.b()).booleanValue() ? 1.0f : 0.8f);
        if (!z11) {
            fE = e(interfaceC3928t5);
        } else if (((Boolean) a1Var.b()).booleanValue()) {
            fE = 1.0f;
        }
        d3Var.E(fE);
        if (!z11) {
            f11 = f(interfaceC3928t52);
        } else if (!((Boolean) a1Var.b()).booleanValue()) {
            f11 = 0.0f;
        }
        d3Var.g(f11);
        d3Var.Q0(((m4) interfaceC3848i2.getValue()).getPackedValue());
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 h(m mVar, a1 a1Var, InterfaceC3848i2 interfaceC3848i2, g3 g3Var, e4 e4Var, long j11, float f11, float f12, BorderStroke borderStroke, q qVar, int i11, InterfaceC3901q interfaceC3901q, int i12) throws Throwable {
        d(mVar, a1Var, interfaceC3848i2, g3Var, e4Var, j11, f11, f12, borderStroke, qVar, interfaceC3901q, C3905q3.a(i11 | 1));
        return j0.f45804a;
    }

    public static final void i(final p<? super InterfaceC3901q, ? super Integer, j0> pVar, final z30.a<j0> aVar, final m mVar, final p<? super InterfaceC3901q, ? super Integer, j0> pVar2, final p<? super InterfaceC3901q, ? super Integer, j0> pVar3, final boolean z11, final C3369k3 c3369k3, final h3 h3Var, final r2.m mVar2, InterfaceC3901q interfaceC3901q, final int i11) {
        p<? super InterfaceC3901q, ? super Integer, j0> pVar4;
        int i12;
        z30.a<j0> aVar2;
        p<? super InterfaceC3901q, ? super Integer, j0> pVar5;
        p<? super InterfaceC3901q, ? super Integer, j0> pVar6;
        C3369k3 c3369k32;
        r2.m mVar3;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-1325192924);
        if ((i11 & 6) == 0) {
            pVar4 = pVar;
            i12 = (interfaceC3901qJ.G(pVar4) ? 4 : 2) | i11;
        } else {
            pVar4 = pVar;
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            aVar2 = aVar;
            i12 |= interfaceC3901qJ.G(aVar2) ? 32 : 16;
        } else {
            aVar2 = aVar;
        }
        if ((i11 & 384) == 0) {
            i12 |= interfaceC3901qJ.X(mVar) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            pVar5 = pVar2;
            i12 |= interfaceC3901qJ.G(pVar5) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        } else {
            pVar5 = pVar2;
        }
        if ((i11 & 24576) == 0) {
            pVar6 = pVar3;
            i12 |= interfaceC3901qJ.G(pVar6) ? 16384 : 8192;
        } else {
            pVar6 = pVar3;
        }
        if ((196608 & i11) == 0) {
            i12 |= interfaceC3901qJ.b(z11) ? WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT : WXMediaMessage.THUMB_LENGTH_LIMIT;
        }
        if ((1572864 & i11) == 0) {
            c3369k32 = c3369k3;
            i12 |= interfaceC3901qJ.X(c3369k32) ? 1048576 : 524288;
        } else {
            c3369k32 = c3369k3;
        }
        if ((12582912 & i11) == 0) {
            i12 |= interfaceC3901qJ.X(h3Var) ? 8388608 : 4194304;
        }
        if ((100663296 & i11) == 0) {
            mVar3 = mVar2;
            i12 |= interfaceC3901qJ.X(mVar3) ? 67108864 : 33554432;
        } else {
            mVar3 = mVar2;
        }
        if (interfaceC3901qJ.q((38347923 & i12) != 38347922, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1325192924, i12, -1, "androidx.compose.material3.DropdownMenuItemContent (Menu.kt:428)");
            }
            m mVarL = e3.l(x3.v(x3.h(n2.f0.l(mVar, mVar3, C3507t6.e(true, 0.0f, 0L, 6, null), z11, null, null, aVar2, 24, null), 0.0f, 1, null), f78789e, f78786b, f78790f, 0.0f, 8, null), h3Var);
            InterfaceC2455v0 interfaceC2455v0B = q3.b(j.f70622a.j(), e.INSTANCE.i(), interfaceC3901qJ, 48);
            int iA = C3873m.a(interfaceC3901qJ, 0);
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            m mVarE = k.e(interfaceC3901qJ, mVarL);
            g.Companion companion = g.INSTANCE;
            z30.a<g> aVarB = companion.b();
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0B, companion.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion.f());
            p<g, Integer, j0> pVarC = companion.c();
            if (interfaceC3901qC.getInserting() || !s.e(interfaceC3901qC.E(), Integer.valueOf(iA))) {
                interfaceC3901qC.w(Integer.valueOf(iA));
                interfaceC3901qC.f(Integer.valueOf(iA), pVarC);
            }
            C3970z5.i(interfaceC3901qC, mVarE, companion.e());
            C3369k3 c3369k33 = c3369k32;
            p<? super InterfaceC3901q, ? super Integer, j0> pVar7 = pVar5;
            C3423nc.k(C3294f3.f77854a.e(interfaceC3901qJ, 6).getLabelLarge(), h4.m.e(865999929, true, new d(pVar7, c3369k33, z11, pVar6, u3.f70811a, pVar4), interfaceC3901qJ, 54), interfaceC3901qJ, 48);
            interfaceC3901qJ.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901qJ.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new p() { // from class: v3.n3
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return C3429o3.j(pVar, aVar, mVar, pVar2, pVar3, z11, c3369k3, h3Var, mVar2, i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 j(p pVar, z30.a aVar, m mVar, p pVar2, p pVar3, boolean z11, C3369k3 c3369k3, h3 h3Var, r2.m mVar2, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        i(pVar, aVar, mVar, pVar2, pVar3, z11, c3369k3, h3Var, mVar2, interfaceC3901q, C3905q3.a(i11 | 1));
        return j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:4:0x000d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final long l(l6.q r5, l6.q r6) {
        /*
            int r0 = r6.getLeft()
            int r1 = r5.getRight()
            r2 = 1065353216(0x3f800000, float:1.0)
            r3 = 0
            if (r0 < r1) goto Lf
        Ld:
            r0 = r3
            goto L49
        Lf:
            int r0 = r6.getRight()
            int r1 = r5.getLeft()
            if (r0 > r1) goto L1b
            r0 = r2
            goto L49
        L1b:
            int r0 = r6.l()
            if (r0 != 0) goto L22
            goto Ld
        L22:
            int r0 = r5.getLeft()
            int r1 = r6.getLeft()
            int r0 = java.lang.Math.max(r0, r1)
            int r1 = r5.getRight()
            int r4 = r6.getRight()
            int r1 = java.lang.Math.min(r1, r4)
            int r0 = r0 + r1
            int r0 = r0 / 2
            int r1 = r6.getLeft()
            int r0 = r0 - r1
            float r0 = (float) r0
            int r1 = r6.l()
            float r1 = (float) r1
            float r0 = r0 / r1
        L49:
            int r1 = r6.getTop()
            int r4 = r5.getBottom()
            if (r1 < r4) goto L55
        L53:
            r2 = r3
            goto L8f
        L55:
            int r1 = r6.getBottom()
            int r4 = r5.getTop()
            if (r1 > r4) goto L60
            goto L8f
        L60:
            int r1 = r6.f()
            if (r1 != 0) goto L67
            goto L53
        L67:
            int r1 = r5.getTop()
            int r2 = r6.getTop()
            int r1 = java.lang.Math.max(r1, r2)
            int r5 = r5.getBottom()
            int r2 = r6.getBottom()
            int r5 = java.lang.Math.min(r5, r2)
            int r1 = r1 + r5
            int r1 = r1 / 2
            int r5 = r6.getTop()
            int r1 = r1 - r5
            float r5 = (float) r1
            int r6 = r6.f()
            float r6 = (float) r6
            float r2 = r5 / r6
        L8f:
            long r5 = v4.n4.a(r0, r2)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C3429o3.l(l6.q, l6.q):long");
    }

    public static final float m() {
        return f78788d;
    }

    public static final float n() {
        return f78785a;
    }
}
