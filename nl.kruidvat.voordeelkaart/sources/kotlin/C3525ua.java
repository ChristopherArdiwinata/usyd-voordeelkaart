package kotlin;

import com.adyen.threeds2.R;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import i2.g2;
import i2.h0;
import i2.r2;
import i2.u2;
import java.util.List;
import kotlin.AbstractC2444s1;
import kotlin.C2246u;
import kotlin.C2374b;
import kotlin.C2387e0;
import kotlin.C3525ua;
import kotlin.C3804c0;
import kotlin.C3873m;
import kotlin.C3877m3;
import kotlin.C3881n0;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2451u0;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC2458w0;
import kotlin.InterfaceC2461x0;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import l30.j0;
import l6.i;
import l6.x;
import n2.t1;
import n5.g;
import o4.e;
import o4.k;
import o4.m;
import t2.e3;
import t2.f0;
import t2.i0;
import t2.j;
import t2.x3;
import t2.y;
import u5.l;
import v4.r1;
import x5.TextStyle;
import y3.u;
import y3.z;
import z30.p;
import z30.q;

/* JADX INFO: renamed from: v3.ua, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Tab.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a}\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00002\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001am\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00002\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00030\u0011H\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001a5\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0003¢\u0006\u0004\b\u0018\u0010\u0019\u001a/\u0010\u001a\u001a\u00020\u00032\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0003¢\u0006\u0004\b\u001a\u0010\u001b\u001a#\u0010!\u001a\u00020\u0003*\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"\u001aK\u0010*\u001a\u00020\u0003*\u00020\u001c2\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020\u001d2\u0006\u0010&\u001a\u00020\u001d2\u0006\u0010'\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010(\u001a\u00020\u001f2\u0006\u0010)\u001a\u00020\u001fH\u0002¢\u0006\u0004\b*\u0010+\"\u0014\u0010/\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.\"\u0014\u00101\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010.\"\u001a\u00105\u001a\u00020,8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b2\u0010.\u001a\u0004\b3\u00104\"\u0014\u00107\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u0010.\"\u0014\u00108\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010.\"\u0014\u0010;\u001a\u0002098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010:\"\u0014\u0010<\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010.¨\u0006>²\u0006\f\u0010=\u001a\u00020\n8\nX\u008a\u0084\u0002"}, d2 = {"", "selected", "Lkotlin/Function0;", "Ll30/j0;", "onClick", "Lo4/m;", "modifier", "enabled", "text", "icon", "Lv4/r1;", "selectedContentColor", "unselectedContentColor", "Lr2/m;", "interactionSource", "f", "(ZLz30/a;Lo4/m;ZLz30/p;Lz30/p;JJLr2/m;Lz3/q;II)V", "Lkotlin/Function1;", "Lt2/i0;", "content", "e", "(ZLz30/a;Lo4/m;ZJJLr2/m;Lz30/q;Lz3/q;II)V", "activeColor", "inactiveColor", "i", "(JJZLz30/p;Lz3/q;I)V", "g", "(Lz30/p;Lz30/p;Lz3/q;I)V", "Ll5/s1$a;", "Ll5/s1;", "textOrIconPlaceable", "", "tabHeight", "v", "(Ll5/s1$a;Ll5/s1;I)V", "Ll6/e;", "density", "textPlaceable", "iconPlaceable", "tabWidth", "firstBaseline", "lastBaseline", "u", "(Ll5/s1$a;Ll6/e;Ll5/s1;Ll5/s1;IIII)V", "Ll6/i;", "a", "F", "SmallTabHeight", "b", "LargeTabHeight", "c", "t", "()F", "HorizontalTextPadding", "d", "SingleLineTextBaselineWithIcon", "DoubleLineTextBaselineWithIcon", "Ll6/w;", "J", "IconDistanceFromBaseline", "TextDistanceFromLeadingIcon", "color", "material3"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3525ua {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f79453a = z.f89567a.e();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f79454b = i.j(72);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f79455c = i.j(16);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final float f79456d = i.j(14);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final float f79457e = i.j(6);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final long f79458f = x.g(20);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final float f79459g = i.j(8);

    /* JADX INFO: renamed from: v3.ua$a */
    /* JADX INFO: compiled from: Tab.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a implements q<i0, InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ p<InterfaceC3901q, Integer, j0> f79460a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ p<InterfaceC3901q, Integer, j0> f79461b;

        /* JADX WARN: Multi-variable type inference failed */
        a(p<? super InterfaceC3901q, ? super Integer, j0> pVar, p<? super InterfaceC3901q, ? super Integer, j0> pVar2) {
            this.f79460a = pVar;
            this.f79461b = pVar2;
        }

        public final void a(i0 i0Var, InterfaceC3901q interfaceC3901q, int i11) {
            if (!interfaceC3901q.q((i11 & 17) != 16, i11 & 1)) {
                interfaceC3901q.N();
                return;
            }
            if (C3804c0.m()) {
                C3804c0.q(-906085472, i11, -1, "androidx.compose.material3.Tab.<anonymous> (Tab.kt:120)");
            }
            C3525ua.g(this.f79460a, this.f79461b, interfaceC3901q, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }

        @Override // z30.q
        public /* bridge */ /* synthetic */ j0 invoke(i0 i0Var, InterfaceC3901q interfaceC3901q, Integer num) {
            a(i0Var, interfaceC3901q, num.intValue());
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: v3.ua$b */
    /* JADX INFO: compiled from: Tab.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class b implements p<InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ m f79462a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f79463b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ r2.m f79464c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ t1 f79465d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ boolean f79466e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ z30.a<j0> f79467f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ q<i0, InterfaceC3901q, Integer, j0> f79468g;

        /* JADX WARN: Multi-variable type inference failed */
        b(m mVar, boolean z11, r2.m mVar2, t1 t1Var, boolean z12, z30.a<j0> aVar, q<? super i0, ? super InterfaceC3901q, ? super Integer, j0> qVar) {
            this.f79462a = mVar;
            this.f79463b = z11;
            this.f79464c = mVar2;
            this.f79465d = t1Var;
            this.f79466e = z12;
            this.f79467f = aVar;
            this.f79468g = qVar;
        }

        public final void a(InterfaceC3901q interfaceC3901q, int i11) {
            if (!interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
                interfaceC3901q.N();
                return;
            }
            if (C3804c0.m()) {
                C3804c0.q(1128552423, i11, -1, "androidx.compose.material3.Tab.<anonymous> (Tab.kt:244)");
            }
            m mVarH = x3.h(a3.d.a(this.f79462a, this.f79463b, this.f79464c, this.f79465d, this.f79466e, l.j(l.INSTANCE.h()), this.f79467f), 0.0f, 1, null);
            e.b bVarG = o4.e.INSTANCE.g();
            j.f fVarE = j.f70622a.e();
            q<i0, InterfaceC3901q, Integer, j0> qVar = this.f79468g;
            InterfaceC2455v0 interfaceC2455v0A = f0.a(fVarE, bVarG, interfaceC3901q, 54);
            int iA = C3873m.a(interfaceC3901q, 0);
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            m mVarE = k.e(interfaceC3901q, mVarH);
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

    /* JADX INFO: renamed from: v3.ua$c */
    /* JADX INFO: compiled from: Tab.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class c implements p<InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ p<InterfaceC3901q, Integer, j0> f79469a;

        /* JADX WARN: Multi-variable type inference failed */
        c(p<? super InterfaceC3901q, ? super Integer, j0> pVar) {
            this.f79469a = pVar;
        }

        public final void a(InterfaceC3901q interfaceC3901q, int i11) {
            if (!interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
                interfaceC3901q.N();
                return;
            }
            if (C3804c0.m()) {
                C3804c0.q(-1745256900, i11, -1, "androidx.compose.material3.Tab.<anonymous>.<anonymous> (Tab.kt:104)");
            }
            C3423nc.k(TextStyle.c(C3514td.e(z.f89567a.f(), interfaceC3901q, 6), 0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, i6.j.INSTANCE.a(), 0, 0L, null, null, null, 0, 0, null, 16744447, null), this.f79469a, interfaceC3901q, 0);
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

    /* JADX INFO: renamed from: v3.ua$d */
    /* JADX INFO: compiled from: Tab.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class d implements InterfaceC2455v0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ p<InterfaceC3901q, Integer, j0> f79470a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ p<InterfaceC3901q, Integer, j0> f79471b;

        /* JADX WARN: Multi-variable type inference failed */
        d(p<? super InterfaceC3901q, ? super Integer, j0> pVar, p<? super InterfaceC3901q, ? super Integer, j0> pVar2) {
            this.f79470a = pVar;
            this.f79471b = pVar2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final j0 c(AbstractC2444s1 abstractC2444s1, AbstractC2444s1 abstractC2444s12, InterfaceC2461x0 interfaceC2461x0, int i11, int i12, Integer num, Integer num2, AbstractC2444s1.a aVar) {
            if (abstractC2444s1 != null && abstractC2444s12 != null) {
                s.f(num);
                int iIntValue = num.intValue();
                s.f(num2);
                C3525ua.u(aVar, interfaceC2461x0, abstractC2444s1, abstractC2444s12, i11, i12, iIntValue, num2.intValue());
            } else if (abstractC2444s1 != null) {
                C3525ua.v(aVar, abstractC2444s1, i12);
            } else if (abstractC2444s12 != null) {
                C3525ua.v(aVar, abstractC2444s12, i12);
            }
            return j0.f45804a;
        }

        @Override // kotlin.InterfaceC2455v0
        public final InterfaceC2458w0 f(final InterfaceC2461x0 interfaceC2461x0, List<? extends InterfaceC2451u0> list, long j11) {
            AbstractC2444s1 abstractC2444s1N0;
            AbstractC2444s1 abstractC2444s1N02;
            if (this.f79470a != null) {
                int size = list.size();
                for (int i11 = 0; i11 < size; i11++) {
                    InterfaceC2451u0 interfaceC2451u0 = list.get(i11);
                    if (s.e(C2387e0.a(interfaceC2451u0), "text")) {
                        abstractC2444s1N0 = interfaceC2451u0.n0(l6.c.d(j11, 0, 0, 0, 0, 11, null));
                    }
                }
                n6.b.f("Collection contains no element matching the predicate.");
                throw new KotlinNothingValueException();
            }
            abstractC2444s1N0 = null;
            if (this.f79471b != null) {
                int size2 = list.size();
                for (int i12 = 0; i12 < size2; i12++) {
                    InterfaceC2451u0 interfaceC2451u02 = list.get(i12);
                    if (s.e(C2387e0.a(interfaceC2451u02), "icon")) {
                        abstractC2444s1N02 = interfaceC2451u02.n0(j11);
                    }
                }
                n6.b.f("Collection contains no element matching the predicate.");
                throw new KotlinNothingValueException();
            }
            abstractC2444s1N02 = null;
            final int iMax = Math.max(abstractC2444s1N0 != null ? abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String() : 0, abstractC2444s1N02 != null ? abstractC2444s1N02.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String() : 0);
            final int iMax2 = Math.max(interfaceC2461x0.O0((abstractC2444s1N0 == null || abstractC2444s1N02 == null) ? C3525ua.f79453a : C3525ua.f79454b), (abstractC2444s1N02 != null ? abstractC2444s1N02.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String() : 0) + (abstractC2444s1N0 != null ? abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String() : 0) + interfaceC2461x0.X1(C3525ua.f79458f));
            final Integer numValueOf = abstractC2444s1N0 != null ? Integer.valueOf(abstractC2444s1N0.P(C2374b.a())) : null;
            final Integer numValueOf2 = abstractC2444s1N0 != null ? Integer.valueOf(abstractC2444s1N0.P(C2374b.b())) : null;
            final AbstractC2444s1 abstractC2444s1 = abstractC2444s1N0;
            final AbstractC2444s1 abstractC2444s12 = abstractC2444s1N02;
            return InterfaceC2461x0.U1(interfaceC2461x0, iMax, iMax2, null, new z30.l() { // from class: v3.va
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return C3525ua.d.c(abstractC2444s1, abstractC2444s12, interfaceC2461x0, iMax, iMax2, numValueOf, numValueOf2, (AbstractC2444s1.a) obj);
                }
            }, 4, null);
        }
    }

    /* JADX INFO: renamed from: v3.ua$e */
    /* JADX INFO: compiled from: Tab.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class e implements q<g2.b<Boolean>, InterfaceC3901q, Integer, h0<r1>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final e f79472a = new e();

        e() {
        }

        public final h0<r1> a(g2.b<Boolean> bVar, InterfaceC3901q interfaceC3901q, int i11) {
            h0<r1> h0VarB;
            interfaceC3901q.Y(1058649156);
            if (C3804c0.m()) {
                C3804c0.q(1058649156, i11, -1, "androidx.compose.material3.TabTransition.<anonymous> (Tab.kt:280)");
            }
            if (bVar.g(Boolean.FALSE, Boolean.TRUE)) {
                interfaceC3901q.Y(272207019);
                h0VarB = C3296f5.b(u.DefaultEffects, interfaceC3901q, 6);
                interfaceC3901q.R();
            } else {
                interfaceC3901q.Y(272326989);
                h0VarB = C3296f5.b(u.FastEffects, interfaceC3901q, 6);
                interfaceC3901q.R();
            }
            if (C3804c0.m()) {
                C3804c0.p();
            }
            interfaceC3901q.R();
            return h0VarB;
        }

        @Override // z30.q
        public /* bridge */ /* synthetic */ h0<r1> invoke(g2.b<Boolean> bVar, InterfaceC3901q interfaceC3901q, Integer num) {
            return a(bVar, interfaceC3901q, num.intValue());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:124:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:134:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0104  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void e(final boolean r23, final z30.a<l30.j0> r24, o4.m r25, boolean r26, long r27, long r29, r2.m r31, final z30.q<? super t2.i0, ? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r32, kotlin.InterfaceC3901q r33, final int r34, final int r35) {
        /*
            Method dump skipped, instruction units count: 480
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C3525ua.e(boolean, z30.a, o4.m, boolean, long, long, r2.m, z30.q, z3.q, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:154:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00fd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void f(final boolean r27, final z30.a<l30.j0> r28, o4.m r29, boolean r30, z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r31, z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r32, long r33, long r35, r2.m r37, kotlin.InterfaceC3901q r38, final int r39, final int r40) {
        /*
            Method dump skipped, instruction units count: 575
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C3525ua.f(boolean, z30.a, o4.m, boolean, z30.p, z30.p, long, long, r2.m, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(final p<? super InterfaceC3901q, ? super Integer, j0> pVar, final p<? super InterfaceC3901q, ? super Integer, j0> pVar2, InterfaceC3901q interfaceC3901q, final int i11) {
        int i12;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-1349901398);
        if ((i11 & 6) == 0) {
            i12 = (interfaceC3901qJ.G(pVar) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901qJ.G(pVar2) ? 32 : 16;
        }
        if (interfaceC3901qJ.q((i12 & 19) != 18, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1349901398, i12, -1, "androidx.compose.material3.TabBaselineLayout (Tab.kt:300)");
            }
            int i13 = i12 & 14;
            boolean z11 = (i13 == 4) | ((i12 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) == 32);
            Object objE = interfaceC3901qJ.E();
            if (z11 || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new d(pVar, pVar2);
                interfaceC3901qJ.w(objE);
            }
            InterfaceC2455v0 interfaceC2455v0 = (InterfaceC2455v0) objE;
            m.Companion companion = m.INSTANCE;
            int iA = C3873m.a(interfaceC3901qJ, 0);
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            m mVarE = k.e(interfaceC3901qJ, companion);
            g.Companion companion2 = g.INSTANCE;
            z30.a<g> aVarB = companion2.b();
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0, companion2.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion2.f());
            p<g, Integer, j0> pVarC = companion2.c();
            if (interfaceC3901qC.getInserting() || !s.e(interfaceC3901qC.E(), Integer.valueOf(iA))) {
                interfaceC3901qC.w(Integer.valueOf(iA));
                interfaceC3901qC.f(Integer.valueOf(iA), pVarC);
            }
            C3970z5.i(interfaceC3901qC, mVarE, companion2.e());
            if (pVar != null) {
                interfaceC3901qJ.Y(870361332);
                m mVarP = e3.p(C2387e0.b(companion, "text"), f79455c, 0.0f, 2, null);
                InterfaceC2455v0 interfaceC2455v0I = t2.s.i(o4.e.INSTANCE.o(), false);
                int iA2 = C3873m.a(interfaceC3901qJ, 0);
                InterfaceC3888o0 interfaceC3888o0T2 = interfaceC3901qJ.t();
                m mVarE2 = k.e(interfaceC3901qJ, mVarP);
                z30.a<g> aVarB2 = companion2.b();
                if (interfaceC3901qJ.l() == null) {
                    C3873m.d();
                }
                interfaceC3901qJ.J();
                if (interfaceC3901qJ.getInserting()) {
                    interfaceC3901qJ.M(aVarB2);
                } else {
                    interfaceC3901qJ.u();
                }
                InterfaceC3901q interfaceC3901qC2 = C3970z5.c(interfaceC3901qJ);
                C3970z5.i(interfaceC3901qC2, interfaceC2455v0I, companion2.d());
                C3970z5.i(interfaceC3901qC2, interfaceC3888o0T2, companion2.f());
                p<g, Integer, j0> pVarC2 = companion2.c();
                if (interfaceC3901qC2.getInserting() || !s.e(interfaceC3901qC2.E(), Integer.valueOf(iA2))) {
                    interfaceC3901qC2.w(Integer.valueOf(iA2));
                    interfaceC3901qC2.f(Integer.valueOf(iA2), pVarC2);
                }
                C3970z5.i(interfaceC3901qC2, mVarE2, companion2.e());
                y yVar = y.f70889a;
                pVar.invoke(interfaceC3901qJ, Integer.valueOf(i13));
                interfaceC3901qJ.y();
                interfaceC3901qJ.R();
            } else {
                interfaceC3901qJ.Y(870466081);
                interfaceC3901qJ.R();
            }
            if (pVar2 != null) {
                interfaceC3901qJ.Y(870494880);
                m mVarB = C2387e0.b(companion, "icon");
                InterfaceC2455v0 interfaceC2455v0I2 = t2.s.i(o4.e.INSTANCE.o(), false);
                int iA3 = C3873m.a(interfaceC3901qJ, 0);
                InterfaceC3888o0 interfaceC3888o0T3 = interfaceC3901qJ.t();
                m mVarE3 = k.e(interfaceC3901qJ, mVarB);
                z30.a<g> aVarB3 = companion2.b();
                if (interfaceC3901qJ.l() == null) {
                    C3873m.d();
                }
                interfaceC3901qJ.J();
                if (interfaceC3901qJ.getInserting()) {
                    interfaceC3901qJ.M(aVarB3);
                } else {
                    interfaceC3901qJ.u();
                }
                InterfaceC3901q interfaceC3901qC3 = C3970z5.c(interfaceC3901qJ);
                C3970z5.i(interfaceC3901qC3, interfaceC2455v0I2, companion2.d());
                C3970z5.i(interfaceC3901qC3, interfaceC3888o0T3, companion2.f());
                p<g, Integer, j0> pVarC3 = companion2.c();
                if (interfaceC3901qC3.getInserting() || !s.e(interfaceC3901qC3.E(), Integer.valueOf(iA3))) {
                    interfaceC3901qC3.w(Integer.valueOf(iA3));
                    interfaceC3901qC3.f(Integer.valueOf(iA3), pVarC3);
                }
                C3970z5.i(interfaceC3901qC3, mVarE3, companion2.e());
                y yVar2 = y.f70889a;
                pVar2.invoke(interfaceC3901qJ, Integer.valueOf((i12 >> 3) & 14));
                interfaceC3901qJ.y();
                interfaceC3901qJ.R();
            } else {
                interfaceC3901qJ.Y(870557345);
                interfaceC3901qJ.R();
            }
            interfaceC3901qJ.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901qJ.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new p() { // from class: v3.ta
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return C3525ua.h(pVar, pVar2, i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 h(p pVar, p pVar2, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        g(pVar, pVar2, interfaceC3901q, C3905q3.a(i11 | 1));
        return j0.f45804a;
    }

    private static final void i(final long j11, final long j12, boolean z11, final p<? super InterfaceC3901q, ? super Integer, j0> pVar, InterfaceC3901q interfaceC3901q, final int i11) {
        int i12;
        final boolean z12;
        int i13;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-833145221);
        if ((i11 & 6) == 0) {
            i12 = (interfaceC3901qJ.e(j11) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901qJ.e(j12) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            z12 = z11;
            i12 |= interfaceC3901qJ.b(z12) ? 256 : 128;
        } else {
            z12 = z11;
        }
        if ((i11 & 3072) == 0) {
            i12 |= interfaceC3901qJ.G(pVar) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if (interfaceC3901qJ.q((i12 & 1171) != 1170, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-833145221, i12, -1, "androidx.compose.material3.TabTransition (Tab.kt:274)");
            }
            int i14 = i12 >> 6;
            g2 g2VarZ = r2.z(Boolean.valueOf(z12), null, interfaceC3901qJ, i14 & 14, 2);
            e eVar = e.f79472a;
            boolean zBooleanValue = ((Boolean) g2VarZ.x()).booleanValue();
            interfaceC3901qJ.Y(-1069234984);
            if (C3804c0.m()) {
                C3804c0.q(-1069234984, 0, -1, "androidx.compose.material3.TabTransition.<anonymous> (Tab.kt:289)");
            }
            long j13 = zBooleanValue ? j11 : j12;
            if (C3804c0.m()) {
                C3804c0.p();
            }
            interfaceC3901qJ.R();
            w4.c cVarS = r1.s(j13);
            boolean zX = interfaceC3901qJ.X(cVarS);
            Object objE = interfaceC3901qJ.E();
            if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = (u2) C2246u.a(r1.INSTANCE).invoke(cVarS);
                interfaceC3901qJ.w(objE);
            }
            u2 u2Var = (u2) objE;
            boolean zBooleanValue2 = ((Boolean) g2VarZ.p()).booleanValue();
            interfaceC3901qJ.Y(-1069234984);
            if (C3804c0.m()) {
                C3804c0.q(-1069234984, 0, -1, "androidx.compose.material3.TabTransition.<anonymous> (Tab.kt:289)");
            }
            long j14 = zBooleanValue2 ? j11 : j12;
            if (C3804c0.m()) {
                C3804c0.p();
            }
            interfaceC3901qJ.R();
            r1 r1VarJ = r1.j(j14);
            boolean zBooleanValue3 = ((Boolean) g2VarZ.x()).booleanValue();
            interfaceC3901qJ.Y(-1069234984);
            if (C3804c0.m()) {
                i13 = i14;
                C3804c0.q(-1069234984, 0, -1, "androidx.compose.material3.TabTransition.<anonymous> (Tab.kt:289)");
            } else {
                i13 = i14;
            }
            long j15 = zBooleanValue3 ? j11 : j12;
            if (C3804c0.m()) {
                C3804c0.p();
            }
            interfaceC3901qJ.R();
            C3881n0.c(C3412n1.a().d(r1.j(j(r2.t(g2VarZ, r1VarJ, r1.j(j15), eVar.invoke(g2VarZ.v(), interfaceC3901qJ, 0), u2Var, "ColorAnimation", interfaceC3901qJ, 0)))), pVar, interfaceC3901qJ, C3877m3.f91614i | (i13 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle));
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901qJ.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new p() { // from class: v3.qa
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return C3525ua.k(j11, j12, z12, pVar, i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final long j(InterfaceC3928t5<r1> interfaceC3928t5) {
        return interfaceC3928t5.getValue().getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 k(long j11, long j12, boolean z11, p pVar, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        i(j11, j12, z11, pVar, interfaceC3901q, C3905q3.a(i11 | 1));
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 l(boolean z11, z30.a aVar, m mVar, boolean z12, long j11, long j12, r2.m mVar2, q qVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        e(z11, aVar, mVar, z12, j11, j12, mVar2, qVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 m(boolean z11, z30.a aVar, m mVar, boolean z12, p pVar, p pVar2, long j11, long j12, r2.m mVar2, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        f(z11, aVar, mVar, z12, pVar, pVar2, j11, j12, mVar2, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    public static final float t() {
        return f79455c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u(AbstractC2444s1.a aVar, l6.e eVar, AbstractC2444s1 abstractC2444s1, AbstractC2444s1 abstractC2444s12, int i11, int i12, int i13, int i14) {
        int iO0 = eVar.O0(i13 == i14 ? f79456d : f79457e) + eVar.O0(z.f89567a.b());
        int i15 = (abstractC2444s12.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String() + eVar.X1(f79458f)) - i13;
        int i16 = (i12 - i14) - iO0;
        AbstractC2444s1.a.M(aVar, abstractC2444s1, (i11 - abstractC2444s1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String()) / 2, i16, 0.0f, 4, null);
        AbstractC2444s1.a.M(aVar, abstractC2444s12, (i11 - abstractC2444s12.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String()) / 2, i16 - i15, 0.0f, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v(AbstractC2444s1.a aVar, AbstractC2444s1 abstractC2444s1, int i11) {
        AbstractC2444s1.a.M(aVar, abstractC2444s1, 0, (i11 - abstractC2444s1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String()) / 2, 0.0f, 4, null);
    }
}
