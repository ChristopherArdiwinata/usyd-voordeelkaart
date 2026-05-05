package kotlin;

import com.adyen.threeds2.R;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import f2.i0;
import f70.o0;
import i2.h0;
import java.util.ArrayList;
import java.util.List;
import kotlin.AbstractC2444s1;
import kotlin.C2380c1;
import kotlin.C2401h2;
import kotlin.C2403i0;
import kotlin.C3317gb;
import kotlin.C3804c0;
import kotlin.C3833g1;
import kotlin.C3873m;
import kotlin.C3886n5;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2372a1;
import kotlin.InterfaceC2413k2;
import kotlin.InterfaceC2451u0;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC2458w0;
import kotlin.InterfaceC2461x0;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.k0;
import kotlin.jvm.internal.l0;
import l30.j0;
import l6.c;
import l6.i;
import n2.g3;
import n2.v2;
import n5.g;
import o4.e;
import o4.k;
import o4.m;
import t2.s;
import t2.x3;
import t2.y;
import z30.l;
import z30.p;
import z30.q;

/* JADX INFO: renamed from: v3.gb, reason: case insensitive filesystem */
/* JADX INFO: compiled from: TabRow.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\u001a\u0087\u0001\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\t2\u0014\b\u0002\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\t2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\r0\u000fH\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001aw\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u000f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\r0\u000fH\u0003¢\u0006\u0004\b\u0015\u0010\u0016\u001a]\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0018\u0010\u000e\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u0017\u0012\u0004\u0012\u00020\r0\u000b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u000f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\r0\u000fH\u0003¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u007f\u0010\u001b\u001a\u00020\r2\u0006\u0010\u0001\u001a\u00020\u00002\u0018\u0010\u000e\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u0017\u0012\u0004\u0012\u00020\r0\u000b2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\t2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u000f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\r0\u000f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u001b\u0010\u001c\u001ao\u0010\u001d\u001a\u00020\r2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\u001a\b\u0002\u0010\u000e\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u0017\u0012\u0004\u0012\u00020\r0\u000b2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u000f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\r0\u000fH\u0007¢\u0006\u0004\b\u001d\u0010\u001e\u001ay\u0010\u001f\u001a\u00020\r2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\t2\u001a\b\u0002\u0010\u000e\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u0017\u0012\u0004\u0012\u00020\r0\u000b2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u000f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\r0\u000fH\u0007¢\u0006\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"", "selectedTabIndex", "Lo4/m;", "modifier", "Ln2/g3;", "scrollState", "Lv4/r1;", "containerColor", "contentColor", "Ll6/i;", "edgePadding", "Lkotlin/Function1;", "Lv3/pa;", "Ll30/j0;", "indicator", "Lkotlin/Function0;", "divider", "minTabWidth", "tabs", "m", "(ILo4/m;Ln2/g3;JJFLz30/q;Lz30/p;FLz30/p;Lz3/q;II)V", "h", "(ILo4/m;JJFFLn2/g3;Lz30/q;Lz30/p;Lz30/p;Lz3/q;I)V", "", "Lv3/wa;", "p", "(Lo4/m;JJLz30/q;Lz30/p;Lz30/p;Lz3/q;I)V", "j", "(ILz30/q;Lo4/m;JJFLz30/p;Lz30/p;Ln2/g3;Lz3/q;II)V", "o", "(ILo4/m;JJLz30/q;Lz30/p;Lz30/p;Lz3/q;II)V", "g", "(ILo4/m;JJFLz30/q;Lz30/p;Lz30/p;Lz3/q;II)V", "material3"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3317gb {

    /* JADX INFO: renamed from: v3.gb$a */
    /* JADX INFO: compiled from: TabRow.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a implements q<List<? extends TabPosition>, InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f78064a;

        a(int i11) {
            this.f78064a = i11;
        }

        public final void a(List<TabPosition> list, InterfaceC3901q interfaceC3901q, int i11) {
            if (C3804c0.m()) {
                C3804c0.q(-720441215, i11, -1, "androidx.compose.material3.ScrollableTabRow.<anonymous> (TabRow.kt:1407)");
            }
            C3581ya c3581ya = C3581ya.f79765a;
            c3581ya.b(c3581ya.j(m.INSTANCE, list.get(this.f78064a)), 0.0f, 0L, interfaceC3901q, 3072, 6);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }

        @Override // z30.q
        public /* bridge */ /* synthetic */ j0 invoke(List<? extends TabPosition> list, InterfaceC3901q interfaceC3901q, Integer num) {
            a(list, interfaceC3901q, num.intValue());
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: v3.gb$b */
    /* JADX INFO: compiled from: TabRow.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class b implements p<InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ g3 f78065a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ p<InterfaceC3901q, Integer, j0> f78066b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ p<InterfaceC3901q, Integer, j0> f78067c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ float f78068d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ float f78069e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f78070f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ q<InterfaceC3451pa, InterfaceC3901q, Integer, j0> f78071g;

        /* JADX INFO: renamed from: v3.gb$b$a */
        /* JADX INFO: compiled from: TabRow.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class a implements p<InterfaceC3901q, Integer, j0> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ q<InterfaceC3451pa, InterfaceC3901q, Integer, j0> f78072a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ c f78073b;

            /* JADX WARN: Multi-variable type inference failed */
            a(q<? super InterfaceC3451pa, ? super InterfaceC3901q, ? super Integer, j0> qVar, c cVar) {
                this.f78072a = qVar;
                this.f78073b = cVar;
            }

            public final void a(InterfaceC3901q interfaceC3901q, int i11) {
                if (!interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
                    interfaceC3901q.N();
                    return;
                }
                if (C3804c0.m()) {
                    C3804c0.q(509386037, i11, -1, "androidx.compose.material3.ScrollableTabRowImpl.<anonymous>.<anonymous>.<anonymous> (TabRow.kt:571)");
                }
                this.f78072a.invoke(this.f78073b, interfaceC3901q, 6);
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

        /* JADX INFO: renamed from: v3.gb$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: TabRow.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class C1160b implements InterfaceC2372a1 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ float f78074a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ float f78075b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ c f78076c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ int f78077d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ C3268d7 f78078e;

            C1160b(float f11, float f12, c cVar, int i11, C3268d7 c3268d7) {
                this.f78074a = f11;
                this.f78075b = f12;
                this.f78076c = cVar;
                this.f78077d = i11;
                this.f78078e = c3268d7;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final j0 c(k0 k0Var, float f11, List list, List list2, C3268d7 c3268d7, InterfaceC2461x0 interfaceC2461x0, int i11, List list3, int i12, int i13, AbstractC2444s1.a aVar) {
                k0Var.f45119a = f11;
                int size = list.size();
                for (int i14 = 0; i14 < size; i14++) {
                    AbstractC2444s1.a.M(aVar, (AbstractC2444s1) list.get(i14), interfaceC2461x0.O0(k0Var.f45119a), 0, 0.0f, 4, null);
                    k0Var.f45119a = i.j(k0Var.f45119a + ((TabPosition) list3.get(i14)).getWidth());
                }
                int size2 = list2.size();
                for (int i15 = 0; i15 < size2; i15++) {
                    AbstractC2444s1 abstractC2444s1 = (AbstractC2444s1) list2.get(i15);
                    AbstractC2444s1.a.M(aVar, abstractC2444s1, Math.max(0, (interfaceC2461x0.O0(((TabPosition) list3.get(i12)).getWidth()) - abstractC2444s1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String()) / 2), i13 - abstractC2444s1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), 0.0f, 4, null);
                }
                c3268d7.d(interfaceC2461x0, i11, list3, i12);
                return j0.f45804a;
            }

            @Override // kotlin.InterfaceC2372a1
            public final InterfaceC2458w0 f(final InterfaceC2461x0 interfaceC2461x0, List<? extends List<? extends InterfaceC2451u0>> list, long j11) {
                List<? extends InterfaceC2451u0> list2 = list.get(0);
                List<? extends InterfaceC2451u0> list3 = list.get(1);
                final int iO0 = interfaceC2461x0.O0(this.f78074a);
                int size = list2.size();
                Integer numValueOf = 0;
                int size2 = list2.size();
                for (int i11 = 0; i11 < size2; i11++) {
                    numValueOf = Integer.valueOf(Math.max(numValueOf.intValue(), list2.get(i11).s(Integer.MAX_VALUE)));
                }
                final int iIntValue = numValueOf.intValue();
                int i12 = iO0 * 2;
                long jD = l6.c.d(j11, interfaceC2461x0.O0(this.f78075b), 0, iIntValue, iIntValue, 2, null);
                k0 k0Var = new k0();
                k0Var.f45119a = this.f78074a;
                ArrayList arrayList = new ArrayList(list2.size());
                int size3 = list2.size();
                for (int i13 = 0; i13 < size3; i13++) {
                    arrayList.add(list2.get(i13).n0(jD));
                }
                i0 i0Var = new i0(0, 1, null);
                int size4 = list2.size();
                for (int i14 = 0; i14 < size4; i14++) {
                    i0Var.k(list2.get(i14).m0(Integer.MAX_VALUE));
                }
                float f11 = this.f78075b;
                final ArrayList arrayList2 = new ArrayList(size);
                int iO02 = i12;
                for (int i15 = 0; i15 < size; i15++) {
                    float value = ((i) o30.a.l(i.d(f11), i.d(interfaceC2461x0.I1(((AbstractC2444s1) arrayList.get(i15)).getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String())))).getValue();
                    iO02 += interfaceC2461x0.O0(value);
                    TabPosition tabPosition = new TabPosition(k0Var.f45119a, value, ((i) o30.a.l(i.d(i.j(interfaceC2461x0.I1(i0Var.e(i15)) - i.j(C3525ua.t() * 2))), i.d(i.j(24)))).getValue(), null);
                    k0Var.f45119a = i.j(k0Var.f45119a + value);
                    arrayList2.add(tabPosition);
                }
                this.f78076c.c(arrayList2);
                int i16 = this.f78077d;
                final ArrayList arrayList3 = new ArrayList(list3.size());
                int size5 = list3.size();
                int i17 = 0;
                while (i17 < size5) {
                    arrayList3.add(list3.get(i17).n0(l6.c.c(j11, 0, interfaceC2461x0.O0(((TabPosition) arrayList2.get(i16)).getContentWidth()), 0, iIntValue)));
                    i17++;
                    k0Var = k0Var;
                    arrayList = arrayList;
                }
                final k0 k0Var2 = k0Var;
                final ArrayList arrayList4 = arrayList;
                final float f12 = this.f78074a;
                final C3268d7 c3268d7 = this.f78078e;
                final int i18 = this.f78077d;
                return InterfaceC2461x0.U1(interfaceC2461x0, iO02, iIntValue, null, new l() { // from class: v3.hb
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return C3317gb.b.C1160b.c(k0Var2, f12, arrayList4, arrayList3, c3268d7, interfaceC2461x0, iO0, arrayList2, i18, iIntValue, (AbstractC2444s1.a) obj);
                    }
                }, 4, null);
            }
        }

        /* JADX INFO: renamed from: v3.gb$b$c */
        /* JADX INFO: compiled from: TabRow.kt */
        @Metadata(d1 = {"\u00009\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J#\u0010\b\u001a\u00020\u0003*\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000e\u001a\u00020\r2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR#\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"v3/gb$b$c", "Lv3/pa;", "", "Lo4/m;", "", "selectedTabIndex", "", "matchContentSize", "b", "(Lo4/m;IZ)Lo4/m;", "", "Lv3/wa;", "positions", "Ll30/j0;", "c", "(Ljava/util/List;)V", "Lz3/i2;", "a", "Lz3/i2;", "getTabPositions", "()Lz3/i2;", "tabPositions", "material3"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class c implements InterfaceC3451pa {

            /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
            private final InterfaceC3848i2<List<TabPosition>> tabPositions = C3886n5.e(u.n(), null, 2, null);

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ h0<i> f78080b;

            c(h0<i> h0Var) {
                this.f78080b = h0Var;
            }

            @Override // kotlin.InterfaceC3451pa
            public m b(m mVar, int i11, boolean z11) {
                return mVar.x(new TabIndicatorModifier(this.tabPositions, i11, z11, this.f78080b));
            }

            public void c(List<TabPosition> positions) {
                this.tabPositions.setValue(positions);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        b(g3 g3Var, p<? super InterfaceC3901q, ? super Integer, j0> pVar, p<? super InterfaceC3901q, ? super Integer, j0> pVar2, float f11, float f12, int i11, q<? super InterfaceC3451pa, ? super InterfaceC3901q, ? super Integer, j0> qVar) {
            this.f78065a = g3Var;
            this.f78066b = pVar;
            this.f78067c = pVar2;
            this.f78068d = f11;
            this.f78069e = f12;
            this.f78070f = i11;
            this.f78071g = qVar;
        }

        public final void a(InterfaceC3901q interfaceC3901q, int i11) {
            if (!interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
                interfaceC3901q.N();
                return;
            }
            if (C3804c0.m()) {
                C3804c0.q(1878374785, i11, -1, "androidx.compose.material3.ScrollableTabRowImpl.<anonymous> (TabRow.kt:523)");
            }
            Object objE = interfaceC3901q.E();
            InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
            if (objE == companion.a()) {
                objE = C3833g1.j(p30.i.f60821a, interfaceC3901q);
                interfaceC3901q.w(objE);
            }
            o0 o0Var = (o0) objE;
            y3.u uVar = y3.u.DefaultSpatial;
            h0 h0VarB = C3296f5.b(uVar, interfaceC3901q, 6);
            h0 h0VarB2 = C3296f5.b(uVar, interfaceC3901q, 6);
            boolean zX = interfaceC3901q.X(this.f78065a) | interfaceC3901q.X(o0Var);
            g3 g3Var = this.f78065a;
            Object objE2 = interfaceC3901q.E();
            if (zX || objE2 == companion.a()) {
                objE2 = new C3268d7(g3Var, o0Var, h0VarB);
                interfaceC3901q.w(objE2);
            }
            C3268d7 c3268d7 = (C3268d7) objE2;
            Object objE3 = interfaceC3901q.E();
            if (objE3 == companion.a()) {
                objE3 = new c(h0VarB2);
                interfaceC3901q.w(objE3);
            }
            c cVar = (c) objE3;
            e.Companion companion2 = o4.e.INSTANCE;
            o4.e eVarD = companion2.d();
            p<InterfaceC3901q, Integer, j0> pVar = this.f78066b;
            p<InterfaceC3901q, Integer, j0> pVar2 = this.f78067c;
            g3 g3Var2 = this.f78065a;
            float f11 = this.f78068d;
            float f12 = this.f78069e;
            int i12 = this.f78070f;
            q<InterfaceC3451pa, InterfaceC3901q, Integer, j0> qVar = this.f78071g;
            m.Companion companion3 = m.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0I = s.i(eVarD, false);
            int iA = C3873m.a(interfaceC3901q, 0);
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            m mVarE = k.e(interfaceC3901q, companion3);
            g.Companion companion4 = g.INSTANCE;
            z30.a<g> aVarB = companion4.b();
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0I, companion4.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion4.f());
            p<g, Integer, j0> pVarC = companion4.c();
            if (interfaceC3901qC.getInserting() || !kotlin.jvm.internal.s.e(interfaceC3901qC.E(), Integer.valueOf(iA))) {
                interfaceC3901qC.w(Integer.valueOf(iA));
                interfaceC3901qC.f(Integer.valueOf(iA), pVarC);
            }
            C3970z5.i(interfaceC3901qC, mVarE, companion4.e());
            y yVar = y.f70889a;
            pVar.invoke(interfaceC3901q, 0);
            List listQ = u.q(pVar2, h4.m.e(509386037, true, new a(qVar, cVar), interfaceC3901q, 54));
            m mVarB = s4.f.b(a3.c.b(v2.c(x3.C(x3.h(companion3, 0.0f, 1, null), companion2.h(), false, 2, null), g3Var2, false, null, false, 14, null)));
            boolean zC = interfaceC3901q.c(f11) | interfaceC3901q.c(f12) | interfaceC3901q.d(i12) | interfaceC3901q.G(c3268d7);
            Object objE4 = interfaceC3901q.E();
            if (zC || objE4 == companion.a()) {
                Object c1160b = new C1160b(f11, f12, cVar, i12, c3268d7);
                interfaceC3901q.w(c1160b);
                objE4 = c1160b;
            }
            InterfaceC2372a1 interfaceC2372a1 = (InterfaceC2372a1) objE4;
            p<InterfaceC3901q, Integer, j0> pVarB = C2403i0.b(listQ);
            boolean zX2 = interfaceC3901q.X(interfaceC2372a1);
            Object objE5 = interfaceC3901q.E();
            if (zX2 || objE5 == companion.a()) {
                objE5 = C2380c1.a(interfaceC2372a1);
                interfaceC3901q.w(objE5);
            }
            InterfaceC2455v0 interfaceC2455v0 = (InterfaceC2455v0) objE5;
            int iA2 = C3873m.a(interfaceC3901q, 0);
            InterfaceC3888o0 interfaceC3888o0T2 = interfaceC3901q.t();
            m mVarE2 = k.e(interfaceC3901q, mVarB);
            z30.a<g> aVarB2 = companion4.b();
            if (interfaceC3901q.l() == null) {
                C3873m.d();
            }
            interfaceC3901q.J();
            if (interfaceC3901q.getInserting()) {
                interfaceC3901q.M(aVarB2);
            } else {
                interfaceC3901q.u();
            }
            InterfaceC3901q interfaceC3901qC2 = C3970z5.c(interfaceC3901q);
            C3970z5.i(interfaceC3901qC2, interfaceC2455v0, companion4.d());
            C3970z5.i(interfaceC3901qC2, interfaceC3888o0T2, companion4.f());
            p<g, Integer, j0> pVarC2 = companion4.c();
            if (interfaceC3901qC2.getInserting() || !kotlin.jvm.internal.s.e(interfaceC3901qC2.E(), Integer.valueOf(iA2))) {
                interfaceC3901qC2.w(Integer.valueOf(iA2));
                interfaceC3901qC2.f(Integer.valueOf(iA2), pVarC2);
            }
            C3970z5.i(interfaceC3901qC2, mVarE2, companion4.e());
            pVarB.invoke(interfaceC3901q, 0);
            interfaceC3901q.y();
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

    /* JADX INFO: renamed from: v3.gb$c */
    /* JADX INFO: compiled from: TabRow.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class c implements p<InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ g3 f78081a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ float f78082b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ p<InterfaceC3901q, Integer, j0> f78083c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ p<InterfaceC3901q, Integer, j0> f78084d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ q<List<TabPosition>, InterfaceC3901q, Integer, j0> f78085e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f78086f;

        /* JADX INFO: renamed from: v3.gb$c$a */
        /* JADX INFO: compiled from: TabRow.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class a implements p<InterfaceC3901q, Integer, j0> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ q<List<TabPosition>, InterfaceC3901q, Integer, j0> f78087a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ List<TabPosition> f78088b;

            /* JADX WARN: Multi-variable type inference failed */
            a(q<? super List<TabPosition>, ? super InterfaceC3901q, ? super Integer, j0> qVar, List<TabPosition> list) {
                this.f78087a = qVar;
                this.f78088b = list;
            }

            public final void a(InterfaceC3901q interfaceC3901q, int i11) {
                if (!interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
                    interfaceC3901q.N();
                    return;
                }
                if (C3804c0.m()) {
                    C3804c0.q(2125766411, i11, -1, "androidx.compose.material3.ScrollableTabRowWithSubcomposeImpl.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TabRow.kt:920)");
                }
                this.f78087a.invoke(this.f78088b, interfaceC3901q, 0);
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
        c(g3 g3Var, float f11, p<? super InterfaceC3901q, ? super Integer, j0> pVar, p<? super InterfaceC3901q, ? super Integer, j0> pVar2, q<? super List<TabPosition>, ? super InterfaceC3901q, ? super Integer, j0> qVar, int i11) {
            this.f78081a = g3Var;
            this.f78082b = f11;
            this.f78083c = pVar;
            this.f78084d = pVar2;
            this.f78085e = qVar;
            this.f78086f = i11;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final InterfaceC2458w0 d(float f11, p pVar, final p pVar2, final C3268d7 c3268d7, final int i11, final q qVar, final InterfaceC2413k2 interfaceC2413k2, final l6.c cVar) {
            int iO0 = interfaceC2413k2.O0(C3581ya.f79765a.g());
            final int iO02 = interfaceC2413k2.O0(f11);
            List<InterfaceC2451u0> listT0 = interfaceC2413k2.t0(EnumC3407mb.Tabs, pVar);
            Integer numValueOf = 0;
            int size = listT0.size();
            for (int i12 = 0; i12 < size; i12++) {
                numValueOf = Integer.valueOf(Math.max(numValueOf.intValue(), listT0.get(i12).s(Integer.MAX_VALUE)));
            }
            final int iIntValue = numValueOf.intValue();
            long jD = l6.c.d(cVar.getValue(), iO0, 0, iIntValue, iIntValue, 2, null);
            final ArrayList arrayList = new ArrayList();
            final ArrayList arrayList2 = new ArrayList();
            int size2 = listT0.size();
            for (int i13 = 0; i13 < size2; i13++) {
                InterfaceC2451u0 interfaceC2451u0 = listT0.get(i13);
                AbstractC2444s1 abstractC2444s1N0 = interfaceC2451u0.n0(jD);
                float fJ = i.j(interfaceC2413k2.I1(Math.min(interfaceC2451u0.m0(abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String()), abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String())) - i.j(C3525ua.t() * 2));
                arrayList.add(abstractC2444s1N0);
                arrayList2.add(i.d(fJ));
            }
            Integer numValueOf2 = Integer.valueOf(iO02 * 2);
            int size3 = arrayList.size();
            for (int i14 = 0; i14 < size3; i14++) {
                numValueOf2 = Integer.valueOf(numValueOf2.intValue() + ((AbstractC2444s1) arrayList.get(i14)).getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String());
            }
            final int iIntValue2 = numValueOf2.intValue();
            return InterfaceC2461x0.U1(interfaceC2413k2, iIntValue2, iIntValue, null, new l() { // from class: v3.ib
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return C3317gb.c.e(iO02, arrayList, interfaceC2413k2, pVar2, c3268d7, i11, arrayList2, cVar, iIntValue2, iIntValue, qVar, (AbstractC2444s1.a) obj);
                }
            }, 4, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final j0 e(int i11, List list, InterfaceC2413k2 interfaceC2413k2, p pVar, C3268d7 c3268d7, int i12, List list2, l6.c cVar, int i13, int i14, q qVar, AbstractC2444s1.a aVar) {
            ArrayList arrayList = new ArrayList();
            int size = list.size();
            int i15 = i11;
            for (int i16 = 0; i16 < size; i16++) {
                AbstractC2444s1 abstractC2444s1 = (AbstractC2444s1) list.get(i16);
                AbstractC2444s1.a.M(aVar, abstractC2444s1, i15, 0, 0.0f, 4, null);
                arrayList.add(new TabPosition(interfaceC2413k2.I1(i15), interfaceC2413k2.I1(abstractC2444s1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String()), ((i) list2.get(i16)).getValue(), null));
                i15 += abstractC2444s1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String();
            }
            List<InterfaceC2451u0> listT0 = interfaceC2413k2.t0(EnumC3407mb.Divider, pVar);
            int size2 = listT0.size();
            for (int i17 = 0; i17 < size2; i17++) {
                AbstractC2444s1 abstractC2444s1N0 = listT0.get(i17).n0(l6.c.d(cVar.getValue(), i13, i13, 0, 0, 8, null));
                AbstractC2444s1.a.M(aVar, abstractC2444s1N0, 0, i14 - abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), 0.0f, 4, null);
            }
            List<InterfaceC2451u0> listT02 = interfaceC2413k2.t0(EnumC3407mb.Indicator, h4.m.c(2125766411, true, new a(qVar, arrayList)));
            int size3 = listT02.size();
            for (int i18 = 0; i18 < size3; i18++) {
                AbstractC2444s1.a.M(aVar, listT02.get(i18).n0(l6.c.INSTANCE.c(i13, i14)), 0, 0, 0.0f, 4, null);
            }
            c3268d7.d(interfaceC2413k2, i11, arrayList, i12);
            return j0.f45804a;
        }

        public final void c(InterfaceC3901q interfaceC3901q, int i11) {
            if (!interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
                interfaceC3901q.N();
                return;
            }
            if (C3804c0.m()) {
                C3804c0.q(2077251399, i11, -1, "androidx.compose.material3.ScrollableTabRowWithSubcomposeImpl.<anonymous> (TabRow.kt:836)");
            }
            Object objE = interfaceC3901q.E();
            InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
            if (objE == companion.a()) {
                objE = C3833g1.j(p30.i.f60821a, interfaceC3901q);
                interfaceC3901q.w(objE);
            }
            o0 o0Var = (o0) objE;
            h0 h0VarB = C3296f5.b(y3.u.DefaultSpatial, interfaceC3901q, 6);
            boolean zX = interfaceC3901q.X(this.f78081a) | interfaceC3901q.X(o0Var);
            g3 g3Var = this.f78081a;
            Object objE2 = interfaceC3901q.E();
            if (zX || objE2 == companion.a()) {
                objE2 = new C3268d7(g3Var, o0Var, h0VarB);
                interfaceC3901q.w(objE2);
            }
            final C3268d7 c3268d7 = (C3268d7) objE2;
            m mVarB = s4.f.b(a3.c.b(v2.c(x3.C(x3.h(m.INSTANCE, 0.0f, 1, null), o4.e.INSTANCE.h(), false, 2, null), this.f78081a, false, null, false, 14, null)));
            boolean zC = interfaceC3901q.c(this.f78082b) | interfaceC3901q.X(this.f78083c) | interfaceC3901q.X(this.f78084d) | interfaceC3901q.X(this.f78085e) | interfaceC3901q.G(c3268d7) | interfaceC3901q.d(this.f78086f);
            final float f11 = this.f78082b;
            final p<InterfaceC3901q, Integer, j0> pVar = this.f78083c;
            final p<InterfaceC3901q, Integer, j0> pVar2 = this.f78084d;
            final int i12 = this.f78086f;
            final q<List<TabPosition>, InterfaceC3901q, Integer, j0> qVar = this.f78085e;
            Object objE3 = interfaceC3901q.E();
            if (zC || objE3 == companion.a()) {
                Object obj = new p() { // from class: v3.jb
                    @Override // z30.p
                    public final Object invoke(Object obj2, Object obj3) {
                        return C3317gb.c.d(f11, pVar, pVar2, c3268d7, i12, qVar, (InterfaceC2413k2) obj2, (c) obj3);
                    }
                };
                interfaceC3901q.w(obj);
                objE3 = obj;
            }
            C2401h2.b(mVarB, (p) objE3, interfaceC3901q, 0, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(InterfaceC3901q interfaceC3901q, Integer num) {
            c(interfaceC3901q, num.intValue());
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: v3.gb$d */
    /* JADX INFO: compiled from: TabRow.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class d implements q<InterfaceC3451pa, InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f78089a;

        d(int i11) {
            this.f78089a = i11;
        }

        public final void a(InterfaceC3451pa interfaceC3451pa, InterfaceC3901q interfaceC3901q, int i11) {
            if ((i11 & 6) == 0) {
                i11 |= (i11 & 8) == 0 ? interfaceC3901q.X(interfaceC3451pa) : interfaceC3901q.G(interfaceC3451pa) ? 4 : 2;
            }
            if (!interfaceC3901q.q((i11 & 19) != 18, i11 & 1)) {
                interfaceC3901q.N();
                return;
            }
            if (C3804c0.m()) {
                C3804c0.q(610355265, i11, -1, "androidx.compose.material3.SecondaryScrollableTabRow.<anonymous> (TabRow.kt:332)");
            }
            C3581ya.f79765a.b(interfaceC3451pa.b(m.INSTANCE, this.f78089a, false), 0.0f, 0L, interfaceC3901q, 3072, 6);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }

        @Override // z30.q
        public /* bridge */ /* synthetic */ j0 invoke(InterfaceC3451pa interfaceC3451pa, InterfaceC3901q interfaceC3901q, Integer num) {
            a(interfaceC3451pa, interfaceC3901q, num.intValue());
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: v3.gb$e */
    /* JADX INFO: compiled from: TabRow.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class e implements q<List<? extends TabPosition>, InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f78090a;

        e(int i11) {
            this.f78090a = i11;
        }

        public final void a(List<TabPosition> list, InterfaceC3901q interfaceC3901q, int i11) {
            if (C3804c0.m()) {
                C3804c0.q(906699528, i11, -1, "androidx.compose.material3.TabRow.<anonymous> (TabRow.kt:1340)");
            }
            if (this.f78090a < list.size()) {
                interfaceC3901q.Y(436390614);
                C3581ya c3581ya = C3581ya.f79765a;
                c3581ya.b(c3581ya.j(m.INSTANCE, list.get(this.f78090a)), 0.0f, 0L, interfaceC3901q, 3072, 6);
                interfaceC3901q.R();
            } else {
                interfaceC3901q.Y(436548218);
                interfaceC3901q.R();
            }
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }

        @Override // z30.q
        public /* bridge */ /* synthetic */ j0 invoke(List<? extends TabPosition> list, InterfaceC3901q interfaceC3901q, Integer num) {
            a(list, interfaceC3901q, num.intValue());
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: v3.gb$f */
    /* JADX INFO: compiled from: TabRow.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class f implements p<InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ p<InterfaceC3901q, Integer, j0> f78091a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ p<InterfaceC3901q, Integer, j0> f78092b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ q<List<TabPosition>, InterfaceC3901q, Integer, j0> f78093c;

        /* JADX INFO: renamed from: v3.gb$f$a */
        /* JADX INFO: compiled from: TabRow.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class a implements p<InterfaceC3901q, Integer, j0> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ q<List<TabPosition>, InterfaceC3901q, Integer, j0> f78094a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ List<TabPosition> f78095b;

            /* JADX WARN: Multi-variable type inference failed */
            a(q<? super List<TabPosition>, ? super InterfaceC3901q, ? super Integer, j0> qVar, List<TabPosition> list) {
                this.f78094a = qVar;
                this.f78095b = list;
            }

            public final void a(InterfaceC3901q interfaceC3901q, int i11) {
                if (!interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
                    interfaceC3901q.N();
                    return;
                }
                if (C3804c0.m()) {
                    C3804c0.q(1918742627, i11, -1, "androidx.compose.material3.TabRowWithSubcomposeImpl.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TabRow.kt:814)");
                }
                this.f78094a.invoke(this.f78095b, interfaceC3901q, 0);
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
        f(p<? super InterfaceC3901q, ? super Integer, j0> pVar, p<? super InterfaceC3901q, ? super Integer, j0> pVar2, q<? super List<TabPosition>, ? super InterfaceC3901q, ? super Integer, j0> qVar) {
            this.f78091a = pVar;
            this.f78092b = pVar2;
            this.f78093c = qVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final InterfaceC2458w0 d(p pVar, final p pVar2, final q qVar, final InterfaceC2413k2 interfaceC2413k2, final l6.c cVar) {
            final int iL = l6.c.l(cVar.getValue());
            List<InterfaceC2451u0> listT0 = interfaceC2413k2.t0(EnumC3407mb.Tabs, pVar);
            int size = listT0.size();
            final l0 l0Var = new l0();
            if (size > 0) {
                l0Var.f45121a = iL / size;
            }
            Integer numValueOf = 0;
            int size2 = listT0.size();
            for (int i11 = 0; i11 < size2; i11++) {
                numValueOf = Integer.valueOf(Math.max(listT0.get(i11).s(l0Var.f45121a), numValueOf.intValue()));
            }
            final int iIntValue = numValueOf.intValue();
            final ArrayList arrayList = new ArrayList(listT0.size());
            int size3 = listT0.size();
            for (int i12 = 0; i12 < size3; i12++) {
                InterfaceC2451u0 interfaceC2451u0 = listT0.get(i12);
                long value = cVar.getValue();
                int i13 = l0Var.f45121a;
                arrayList.add(interfaceC2451u0.n0(l6.c.c(value, i13, i13, iIntValue, iIntValue)));
            }
            final ArrayList arrayList2 = new ArrayList(size);
            for (int i14 = 0; i14 < size; i14++) {
                arrayList2.add(new TabPosition(i.j(interfaceC2413k2.I1(l0Var.f45121a) * i14), interfaceC2413k2.I1(l0Var.f45121a), ((i) o30.a.l(i.d(i.j(interfaceC2413k2.I1(Math.min(listT0.get(i14).m0(iIntValue), l0Var.f45121a)) - i.j(C3525ua.t() * 2))), i.d(i.j(24)))).getValue(), null));
            }
            return InterfaceC2461x0.U1(interfaceC2413k2, iL, iIntValue, null, new l() { // from class: v3.lb
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return C3317gb.f.e(arrayList, interfaceC2413k2, pVar2, l0Var, cVar, iIntValue, qVar, arrayList2, iL, (AbstractC2444s1.a) obj);
                }
            }, 4, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final j0 e(List list, InterfaceC2413k2 interfaceC2413k2, p pVar, l0 l0Var, l6.c cVar, int i11, q qVar, List list2, int i12, AbstractC2444s1.a aVar) {
            int size = list.size();
            for (int i13 = 0; i13 < size; i13++) {
                AbstractC2444s1.a.M(aVar, (AbstractC2444s1) list.get(i13), i13 * l0Var.f45121a, 0, 0.0f, 4, null);
            }
            List<InterfaceC2451u0> listT0 = interfaceC2413k2.t0(EnumC3407mb.Divider, pVar);
            int size2 = listT0.size();
            for (int i14 = 0; i14 < size2; i14++) {
                AbstractC2444s1 abstractC2444s1N0 = listT0.get(i14).n0(l6.c.d(cVar.getValue(), 0, 0, 0, 0, 11, null));
                AbstractC2444s1.a.M(aVar, abstractC2444s1N0, 0, i11 - abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), 0.0f, 4, null);
            }
            List<InterfaceC2451u0> listT02 = interfaceC2413k2.t0(EnumC3407mb.Indicator, h4.m.c(1918742627, true, new a(qVar, list2)));
            int size3 = listT02.size();
            for (int i15 = 0; i15 < size3; i15++) {
                AbstractC2444s1.a.M(aVar, listT02.get(i15).n0(l6.c.INSTANCE.c(i12, i11)), 0, 0, 0.0f, 4, null);
            }
            return j0.f45804a;
        }

        public final void c(InterfaceC3901q interfaceC3901q, int i11) {
            if (!interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
                interfaceC3901q.N();
                return;
            }
            if (C3804c0.m()) {
                C3804c0.q(-1815327065, i11, -1, "androidx.compose.material3.TabRowWithSubcomposeImpl.<anonymous> (TabRow.kt:768)");
            }
            m mVarH = x3.h(m.INSTANCE, 0.0f, 1, null);
            boolean zX = interfaceC3901q.X(this.f78091a) | interfaceC3901q.X(this.f78092b) | interfaceC3901q.X(this.f78093c);
            final p<InterfaceC3901q, Integer, j0> pVar = this.f78091a;
            final p<InterfaceC3901q, Integer, j0> pVar2 = this.f78092b;
            final q<List<TabPosition>, InterfaceC3901q, Integer, j0> qVar = this.f78093c;
            Object objE = interfaceC3901q.E();
            if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new p() { // from class: v3.kb
                    @Override // z30.p
                    public final Object invoke(Object obj, Object obj2) {
                        return C3317gb.f.d(pVar, pVar2, qVar, (InterfaceC2413k2) obj, (c) obj2);
                    }
                };
                interfaceC3901q.w(objE);
            }
            C2401h2.b(mVarH, (p) objE, interfaceC3901q, 6, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(InterfaceC3901q interfaceC3901q, Integer num) {
            c(interfaceC3901q, num.intValue());
            return j0.f45804a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:129:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:139:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0101  */
    @l30.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void g(final int r21, o4.m r22, long r23, long r25, float r27, z30.q<? super java.util.List<kotlin.TabPosition>, ? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r28, z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r29, final z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r30, kotlin.InterfaceC3901q r31, final int r32, final int r33) {
        /*
            Method dump skipped, instruction units count: 499
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C3317gb.g(int, o4.m, long, long, float, z30.q, z30.p, z30.p, z3.q, int, int):void");
    }

    private static final void h(final int i11, final m mVar, final long j11, final long j12, final float f11, final float f12, final g3 g3Var, final q<? super InterfaceC3451pa, ? super InterfaceC3901q, ? super Integer, j0> qVar, final p<? super InterfaceC3901q, ? super Integer, j0> pVar, final p<? super InterfaceC3901q, ? super Integer, j0> pVar2, InterfaceC3901q interfaceC3901q, final int i12) {
        int i13;
        g3 g3Var2;
        p<? super InterfaceC3901q, ? super Integer, j0> pVar3;
        InterfaceC3901q interfaceC3901q2;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(414860860);
        if ((i12 & 6) == 0) {
            i13 = (interfaceC3901qJ.d(i11) ? 4 : 2) | i12;
        } else {
            i13 = i12;
        }
        if ((i12 & 48) == 0) {
            i13 |= interfaceC3901qJ.X(mVar) ? 32 : 16;
        }
        if ((i12 & 384) == 0) {
            i13 |= interfaceC3901qJ.e(j11) ? 256 : 128;
        }
        if ((i12 & 3072) == 0) {
            i13 |= interfaceC3901qJ.e(j12) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if ((i12 & 24576) == 0) {
            i13 |= interfaceC3901qJ.c(f11) ? 16384 : 8192;
        }
        if ((196608 & i12) == 0) {
            i13 |= interfaceC3901qJ.c(f12) ? WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT : WXMediaMessage.THUMB_LENGTH_LIMIT;
        }
        if ((1572864 & i12) == 0) {
            g3Var2 = g3Var;
            i13 |= interfaceC3901qJ.X(g3Var2) ? 1048576 : 524288;
        } else {
            g3Var2 = g3Var;
        }
        if ((i12 & 12582912) == 0) {
            i13 |= interfaceC3901qJ.G(qVar) ? 8388608 : 4194304;
        }
        if ((100663296 & i12) == 0) {
            pVar3 = pVar;
            i13 |= interfaceC3901qJ.G(pVar3) ? 67108864 : 33554432;
        } else {
            pVar3 = pVar;
        }
        if ((i12 & 805306368) == 0) {
            i13 |= interfaceC3901qJ.G(pVar2) ? 536870912 : 268435456;
        }
        if (interfaceC3901qJ.q((i13 & 306783379) != 306783378, i13 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(414860860, i13, -1, "androidx.compose.material3.ScrollableTabRowImpl (TabRow.kt:521)");
            }
            interfaceC3901q2 = interfaceC3901qJ;
            C3480r9.c(mVar, null, j11, j12, 0.0f, 0.0f, null, h4.m.e(1878374785, true, new b(g3Var2, pVar3, pVar2, f11, f12, i11, qVar), interfaceC3901qJ, 54), interfaceC3901q2, ((i13 >> 3) & 14) | 12582912 | (i13 & 896) | (i13 & 7168), R.styleable.AppCompatTheme_tooltipForegroundColor);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new p() { // from class: v3.cb
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return C3317gb.i(i11, mVar, j11, j12, f11, f12, g3Var, qVar, pVar, pVar2, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 i(int i11, m mVar, long j11, long j12, float f11, float f12, g3 g3Var, q qVar, p pVar, p pVar2, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        h(i11, mVar, j11, j12, f11, f12, g3Var, qVar, pVar, pVar2, interfaceC3901q, C3905q3.a(i12 | 1));
        return j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:143:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00f9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final void j(final int r27, final z30.q<? super java.util.List<kotlin.TabPosition>, ? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r28, o4.m r29, long r30, long r32, float r34, z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r35, final z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r36, final n2.g3 r37, kotlin.InterfaceC3901q r38, final int r39, final int r40) {
        /*
            Method dump skipped, instruction units count: 507
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C3317gb.j(int, z30.q, o4.m, long, long, float, z30.p, z30.p, n2.g3, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 k(int i11, q qVar, m mVar, long j11, long j12, float f11, p pVar, p pVar2, g3 g3Var, int i12, int i13, InterfaceC3901q interfaceC3901q, int i14) {
        j(i11, qVar, mVar, j11, j12, f11, pVar, pVar2, g3Var, interfaceC3901q, C3905q3.a(i12 | 1), i13);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 l(int i11, m mVar, long j11, long j12, float f11, q qVar, p pVar, p pVar2, int i12, int i13, InterfaceC3901q interfaceC3901q, int i14) {
        g(i11, mVar, j11, j12, f11, qVar, pVar, pVar2, interfaceC3901q, C3905q3.a(i12 | 1), i13);
        return j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:172:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00fa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m(final int r24, o4.m r25, n2.g3 r26, long r27, long r29, float r31, z30.q<? super kotlin.InterfaceC3451pa, ? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r32, z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r33, float r34, final z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r35, kotlin.InterfaceC3901q r36, final int r37, final int r38) {
        /*
            Method dump skipped, instruction units count: 635
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C3317gb.m(int, o4.m, n2.g3, long, long, float, z30.q, z30.p, float, z30.p, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 n(int i11, m mVar, g3 g3Var, long j11, long j12, float f11, q qVar, p pVar, float f12, p pVar2, int i12, int i13, InterfaceC3901q interfaceC3901q, int i14) {
        m(i11, mVar, g3Var, j11, j12, f11, qVar, pVar, f12, pVar2, interfaceC3901q, C3905q3.a(i12 | 1), i13);
        return j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:125:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00e0  */
    @l30.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void o(final int r21, o4.m r22, long r23, long r25, z30.q<? super java.util.List<kotlin.TabPosition>, ? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r27, z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r28, final z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r29, kotlin.InterfaceC3901q r30, final int r31, final int r32) {
        /*
            Method dump skipped, instruction units count: 423
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C3317gb.o(int, o4.m, long, long, z30.q, z30.p, z30.p, z3.q, int, int):void");
    }

    private static final void p(m mVar, final long j11, final long j12, final q<? super List<TabPosition>, ? super InterfaceC3901q, ? super Integer, j0> qVar, final p<? super InterfaceC3901q, ? super Integer, j0> pVar, final p<? super InterfaceC3901q, ? super Integer, j0> pVar2, InterfaceC3901q interfaceC3901q, final int i11) {
        m mVar2;
        int i12;
        InterfaceC3901q interfaceC3901q2;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(148841506);
        if ((i11 & 6) == 0) {
            mVar2 = mVar;
            i12 = (interfaceC3901qJ.X(mVar2) ? 4 : 2) | i11;
        } else {
            mVar2 = mVar;
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901qJ.e(j11) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i12 |= interfaceC3901qJ.e(j12) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i12 |= interfaceC3901qJ.G(qVar) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if ((i11 & 24576) == 0) {
            i12 |= interfaceC3901qJ.G(pVar) ? 16384 : 8192;
        }
        if ((196608 & i11) == 0) {
            i12 |= interfaceC3901qJ.G(pVar2) ? WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT : WXMediaMessage.THUMB_LENGTH_LIMIT;
        }
        if (interfaceC3901qJ.q((74899 & i12) != 74898, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(148841506, i12, -1, "androidx.compose.material3.TabRowWithSubcomposeImpl (TabRow.kt:762)");
            }
            int i13 = i12 << 3;
            interfaceC3901q2 = interfaceC3901qJ;
            C3480r9.c(a3.c.b(mVar2), null, j11, j12, 0.0f, 0.0f, null, h4.m.e(-1815327065, true, new f(pVar2, pVar, qVar), interfaceC3901qJ, 54), interfaceC3901q2, (i13 & 896) | 12582912 | (i13 & 7168), R.styleable.AppCompatTheme_tooltipForegroundColor);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            final m mVar3 = mVar2;
            interfaceC3878m4M.a(new p() { // from class: v3.db
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return C3317gb.q(mVar3, j11, j12, qVar, pVar, pVar2, i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 q(m mVar, long j11, long j12, q qVar, p pVar, p pVar2, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        p(mVar, j11, j12, qVar, pVar, pVar2, interfaceC3901q, C3905q3.a(i11 | 1));
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 r(int i11, m mVar, long j11, long j12, q qVar, p pVar, p pVar2, int i12, int i13, InterfaceC3901q interfaceC3901q, int i14) {
        o(i11, mVar, j11, j12, qVar, pVar, pVar2, interfaceC3901q, C3905q3.a(i12 | 1), i13);
        return j0.f45804a;
    }
}
