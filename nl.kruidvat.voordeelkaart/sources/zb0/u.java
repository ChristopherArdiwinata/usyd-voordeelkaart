package zb0;

import b3.RoundedCornerShape;
import b6.FontWeight;
import com.adjust.sdk.Constants;
import com.adyen.threeds2.R;
import com.ovolab.aswgandalf.model.GandalfDigitalSavings;
import com.ovolab.aswgandalf.model.GandalfDigitalSavingsComponent;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import ie0.DigitalSavingsBalanceState;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.AbstractC2444s1;
import kotlin.C2403i0;
import kotlin.C2488d0;
import kotlin.C2489e;
import kotlin.C2491f;
import kotlin.C2498l;
import kotlin.C2502p;
import kotlin.C2512z;
import kotlin.C3423nc;
import kotlin.C3804c0;
import kotlin.C3837g5;
import kotlin.C3873m;
import kotlin.C3886n5;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2451u0;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC2458w0;
import kotlin.InterfaceC2461x0;
import kotlin.InterfaceC2490e0;
import kotlin.InterfaceC2506t;
import kotlin.InterfaceC2509w;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import n5.g;
import t2.e3;
import t2.q3;
import t2.u3;
import t2.x3;
import x5.TextStyle;
import zb0.k2;

/* JADX INFO: compiled from: DigitalSavingBannerComposable.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u001a\u001b\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001aE\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u00072\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\b\b\u0002\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a=\u0010\u0012\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00072\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tH\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001a/\u0010\u0016\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00032\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0014H\u0003¢\u0006\u0004\b\u0016\u0010\u0017\u001a/\u0010\u0018\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00032\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0014H\u0003¢\u0006\u0004\b\u0018\u0010\u0017\u001a\u0017\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0003¢\u0006\u0004\b\u001b\u0010\u001c\u001a1\u0010\"\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001d2\u0006\u0010!\u001a\u00020 H\u0003¢\u0006\u0004\b\"\u0010#\u001a)\u0010%\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\u0006\u0010$\u001a\u00020\u001d2\u0006\u0010!\u001a\u00020 H\u0003¢\u0006\u0004\b%\u0010&¨\u0006(²\u0006\u000e\u0010'\u001a\u00020\u00078\n@\nX\u008a\u008e\u0002"}, d2 = {"Lcom/ovolab/aswgandalf/model/GandalfDigitalSavingsComponent;", "Lie0/o;", "balance", "Lzb0/v;", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21760u, "(Lcom/ovolab/aswgandalf/model/GandalfDigitalSavingsComponent;Lie0/o;)Lzb0/v;", "component", "", "isSingleBanner", "Lkotlin/Function1;", "", "Ll30/j0;", "onOpen", "Lo4/m;", "modifier", "r", "(Lcom/ovolab/aswgandalf/model/GandalfDigitalSavingsComponent;Lie0/o;ZLz30/l;Lo4/m;Lz3/q;II)V", "uiState", "s", "(Lo4/m;Lzb0/v;ZLz30/l;Lz3/q;II)V", "Lkotlin/Function0;", "onStart", "F", "(Lo4/m;Lzb0/v;Lz30/a;Lz3/q;II)V", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21753n, "Lx5/e;", "countdown", m20.a.f49006c, "(Lx5/e;Lz3/q;I)V", "", "collected", "required", "Ll6/i;", "counterSize", "n", "(Lo4/m;IIFLz3/q;II)V", "completed", "p", "(Lo4/m;IFLz3/q;II)V", "isVisibleForTheFirstTime", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class u {

    /* JADX INFO: compiled from: DigitalSavingBannerComposable.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a implements z30.l<C2489e, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ C2491f f92863a;

        a(C2491f c2491f) {
            this.f92863a = c2491f;
        }

        public final void a(C2489e constrainAs) {
            kotlin.jvm.internal.s.i(constrainAs, "$this$constrainAs");
            C2489e.d(constrainAs, constrainAs.getParent(), 0.0f, 2, null);
            InterfaceC2490e0.a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
            InterfaceC2490e0.a(constrainAs.getEnd(), this.f92863a.getStart(), 0.0f, 0.0f, 6, null);
            constrainAs.r(InterfaceC2506t.INSTANCE.a());
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(C2489e c2489e) {
            a(c2489e);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: DigitalSavingBannerComposable.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class b implements z30.q<t2.p1, InterfaceC3901q, Integer, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ DigitalSavingBannerUiModel f92864a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ float f92865b;

        b(DigitalSavingBannerUiModel digitalSavingBannerUiModel, float f11) {
            this.f92864a = digitalSavingBannerUiModel;
            this.f92865b = f11;
        }

        public final void a(t2.p1 FlowRow, InterfaceC3901q interfaceC3901q, int i11) {
            kotlin.jvm.internal.s.i(FlowRow, "$this$FlowRow");
            if (!interfaceC3901q.q((i11 & 17) != 16, i11 & 1)) {
                interfaceC3901q.N();
                return;
            }
            if (C3804c0.m()) {
                C3804c0.q(-699132631, i11, -1, "nl.kruidvat.customer.app.ui.digital_saving.DigitalSavingsHorizontalBannerComposable.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DigitalSavingBannerComposable.kt:262)");
            }
            u.p(e3.r(o4.m.INSTANCE, 0.0f, 0.0f, l6.i.j(8), 0.0f, 11, null), this.f92864a.getCompletedCards(), this.f92865b, interfaceC3901q, 6, 0);
            Integer incompleteStamps = this.f92864a.getIncompleteStamps();
            if (incompleteStamps == null || !this.f92864a.getIsActive()) {
                incompleteStamps = null;
            }
            if (incompleteStamps == null) {
                interfaceC3901q.Y(-1563347772);
            } else {
                interfaceC3901q.Y(-1563347771);
                u.n(null, incompleteStamps.intValue(), this.f92864a.getRequiredStamps(), this.f92865b, interfaceC3901q, 0, 1);
            }
            interfaceC3901q.R();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }

        @Override // z30.q
        public /* bridge */ /* synthetic */ l30.j0 invoke(t2.p1 p1Var, InterfaceC3901q interfaceC3901q, Integer num) {
            a(p1Var, interfaceC3901q, num.intValue());
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: DigitalSavingBannerComposable.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class c implements z30.l<C2489e, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f92866a = new c();

        c() {
        }

        public final void a(C2489e constrainAs) {
            kotlin.jvm.internal.s.i(constrainAs, "$this$constrainAs");
            InterfaceC2509w.b(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
            InterfaceC2490e0.a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
            InterfaceC2509w.b(constrainAs.getBottom(), constrainAs.getParent().getBottom(), 0.0f, 0.0f, 6, null);
            constrainAs.r(InterfaceC2506t.INSTANCE.f(l6.i.j(77)));
            constrainAs.p(0.0f);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(C2489e c2489e) {
            a(c2489e);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ConstraintLayout.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Ll5/x0;", "", "Ll5/u0;", "measurables", "Ll6/c;", "constraints", "Ll5/w0;", "f", "(Ll5/x0;Ljava/util/List;J)Ll5/w0;"}, k = 3, mv = {2, 2, 0})
    public static final class d implements InterfaceC2455v0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2 f92867a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C2512z f92868b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C2502p f92869c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f92870d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2 f92871e;

        /* JADX INFO: compiled from: ConstraintLayout.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ll5/s1$a;", "Ll30/j0;", "a", "(Ll5/s1$a;)V"}, k = 3, mv = {2, 2, 0})
        static final class a extends kotlin.jvm.internal.u implements z30.l<AbstractC2444s1.a, l30.j0> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ C2512z f92872b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ List f92873c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ Map f92874d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C2512z c2512z, List list, Map map) {
                super(1);
                this.f92872b = c2512z;
                this.f92873c = list;
                this.f92874d = map;
            }

            public final void a(AbstractC2444s1.a aVar) {
                this.f92872b.h(aVar, this.f92873c, this.f92874d);
            }

            @Override // z30.l
            public /* bridge */ /* synthetic */ l30.j0 invoke(AbstractC2444s1.a aVar) {
                a(aVar);
                return l30.j0.f45804a;
            }
        }

        public d(InterfaceC3848i2 interfaceC3848i2, C2512z c2512z, C2502p c2502p, int i11, InterfaceC3848i2 interfaceC3848i22) {
            this.f92867a = interfaceC3848i2;
            this.f92868b = c2512z;
            this.f92869c = c2502p;
            this.f92870d = i11;
            this.f92871e = interfaceC3848i22;
        }

        @Override // kotlin.InterfaceC2455v0
        public final InterfaceC2458w0 f(InterfaceC2461x0 interfaceC2461x0, List<? extends InterfaceC2451u0> list, long j11) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            this.f92867a.getValue();
            long jI = this.f92868b.i(j11, interfaceC2461x0.getLayoutDirection(), this.f92869c, list, linkedHashMap, this.f92870d);
            this.f92871e.getValue();
            return InterfaceC2461x0.U1(interfaceC2461x0, l6.s.g(jI), l6.s.f(jI), null, new a(this.f92868b, list, linkedHashMap), 4, null);
        }
    }

    /* JADX INFO: compiled from: ConstraintLayout.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "a", "()V"}, k = 3, mv = {2, 2, 0})
    static final class e extends kotlin.jvm.internal.u implements z30.a<l30.j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2 f92875b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C2502p f92876c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(InterfaceC3848i2 interfaceC3848i2, C2502p c2502p) {
            super(0);
            this.f92875b = interfaceC3848i2;
            this.f92876c = c2502p;
        }

        public final void a() {
            this.f92875b.setValue(Boolean.valueOf(!((Boolean) r0.getValue()).booleanValue()));
            this.f92876c.j(true);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ l30.j0 invoke() {
            a();
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ConstraintLayout.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lu5/i0;", "Ll30/j0;", "a", "(Lu5/i0;)V"}, k = 3, mv = {2, 2, 0})
    static final class f extends kotlin.jvm.internal.u implements z30.l<u5.i0, l30.j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C2512z f92877b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(C2512z c2512z) {
            super(1);
            this.f92877b = c2512z;
        }

        public final void a(u5.i0 i0Var) {
            C2488d0.a(i0Var, this.f92877b);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(u5.i0 i0Var) {
            a(i0Var);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ConstraintLayout.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "a", "(Lz3/q;I)V"}, k = 3, mv = {2, 2, 0})
    public static final class g extends kotlin.jvm.internal.u implements z30.p<InterfaceC3901q, Integer, l30.j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2 f92878b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C2498l f92879c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ z30.a f92880d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ DigitalSavingBannerUiModel f92881e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ z30.a f92882f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(InterfaceC3848i2 interfaceC3848i2, C2498l c2498l, z30.a aVar, DigitalSavingBannerUiModel digitalSavingBannerUiModel, z30.a aVar2) {
            super(2);
            this.f92878b = interfaceC3848i2;
            this.f92879c = c2498l;
            this.f92880d = aVar;
            this.f92881e = digitalSavingBannerUiModel;
            this.f92882f = aVar2;
        }

        /* JADX WARN: Removed duplicated region for block: B:34:0x0301  */
        /* JADX WARN: Removed duplicated region for block: B:35:0x0307  */
        /* JADX WARN: Removed duplicated region for block: B:38:0x031a  */
        /* JADX WARN: Removed duplicated region for block: B:41:0x034c  */
        /* JADX WARN: Removed duplicated region for block: B:44:0x0358  */
        /* JADX WARN: Removed duplicated region for block: B:46:? A[RETURN, SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void a(kotlin.InterfaceC3901q r90, int r91) {
            /*
                Method dump skipped, instruction units count: 860
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: zb0.u.g.a(z3.q, int):void");
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ l30.j0 invoke(InterfaceC3901q interfaceC3901q, Integer num) {
            a(interfaceC3901q, num.intValue());
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 A(DigitalSavingBannerUiModel digitalSavingBannerUiModel, z30.l lVar) {
        String gandalfPageLink = digitalSavingBannerUiModel.getGandalfPageLink();
        if (gandalfPageLink != null) {
            lVar.invoke(gandalfPageLink);
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 B(DigitalSavingBannerUiModel digitalSavingBannerUiModel, InterfaceC3848i2 interfaceC3848i2, boolean z11) {
        if (y(interfaceC3848i2) && z11) {
            z(interfaceC3848i2, false);
            e90.a.f25306a.a(new w80.e(digitalSavingBannerUiModel.getId(), digitalSavingBannerUiModel.getTitle(), digitalSavingBannerUiModel.getCreativeName(), "digital_saving"));
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 C(DigitalSavingBannerUiModel digitalSavingBannerUiModel, z30.l lVar) {
        String gandalfPageLink = digitalSavingBannerUiModel.getGandalfPageLink();
        if (gandalfPageLink != null) {
            lVar.invoke(gandalfPageLink);
        }
        return l30.j0.f45804a;
    }

    private static final void D(final x5.e eVar, InterfaceC3901q interfaceC3901q, final int i11) {
        int i12;
        InterfaceC3901q interfaceC3901q2;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-1910625795);
        if ((i11 & 6) == 0) {
            i12 = i11 | (interfaceC3901qJ.X(eVar) ? 4 : 2);
        } else {
            i12 = i11;
        }
        if (interfaceC3901qJ.q((i12 & 3) != 2, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1910625795, i12, -1, "nl.kruidvat.customer.app.ui.digital_saving.DigitalSavingsCountdownText (DigitalSavingBannerComposable.kt:409)");
            }
            long jG = l6.x.g(13);
            long jG2 = l6.x.g(19);
            interfaceC3901q2 = interfaceC3901qJ;
            C3423nc.p(eVar, e3.o(n2.j.d(x3.h(o4.m.INSTANCE, 0.0f, 1, null), ce0.a.q(), null, 2, null), l6.i.j(16), l6.i.j(8)), 0L, null, 0L, null, null, null, 0L, null, null, 0L, i6.v.INSTANCE.b(), false, 1, 0, null, null, new TextStyle(v4.r1.INSTANCE.i(), jG, new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, ce0.c.b(), null, l6.x.e(0.39d), null, null, null, 0L, null, null, null, i6.j.INSTANCE.a(), 0, jG2, null, null, null, 0, 0, null, 16613208, null), interfaceC3901q2, (i12 & 14) | 48, 24960, 241660);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: zb0.l
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return u.E(eVar, i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 E(x5.e eVar, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        D(eVar, interfaceC3901q, C3905q3.a(i11 | 1));
        return l30.j0.f45804a;
    }

    private static final void F(o4.m mVar, final DigitalSavingBannerUiModel digitalSavingBannerUiModel, final z30.a<l30.j0> aVar, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        o4.m mVar2;
        int i13;
        final o4.m mVar3;
        C2502p c2502p;
        InterfaceC3848i2 interfaceC3848i2;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-185581559);
        int i14 = i12 & 1;
        if (i14 != 0) {
            i13 = i11 | 6;
            mVar2 = mVar;
        } else if ((i11 & 6) == 0) {
            mVar2 = mVar;
            i13 = (interfaceC3901qJ.X(mVar2) ? 4 : 2) | i11;
        } else {
            mVar2 = mVar;
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= interfaceC3901qJ.X(digitalSavingBannerUiModel) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i13 |= interfaceC3901qJ.G(aVar) ? 256 : 128;
        }
        if (interfaceC3901qJ.q((i13 & 147) != 146, i13 & 1)) {
            mVar3 = i14 != 0 ? o4.m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(-185581559, i13, -1, "nl.kruidvat.customer.app.ui.digital_saving.DigitalSavingsHorizontalBannerComposable (DigitalSavingBannerComposable.kt:210)");
            }
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(t2.j.f70622a.k(), o4.e.INSTANCE.k(), interfaceC3901qJ, 0);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            o4.m mVarE = o4.k.e(interfaceC3901qJ, mVar3);
            g.Companion companion = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion.b();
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion.c());
            C3970z5.g(interfaceC3901qC, companion.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion.e());
            t2.j0 j0Var = t2.j0.f70646a;
            x5.e countdown = digitalSavingBannerUiModel.getCountdown();
            if (countdown == null || !digitalSavingBannerUiModel.getIsEarningInProgress()) {
                countdown = null;
            }
            if (countdown == null) {
                interfaceC3901qJ.Y(756962111);
            } else {
                interfaceC3901qJ.Y(756962112);
                D(countdown, interfaceC3901qJ, 0);
                l30.j0 j0Var2 = l30.j0.f45804a;
            }
            interfaceC3901qJ.R();
            o4.m mVarD = n2.j.d(x3.k(x3.h(o4.m.INSTANCE, 0.0f, 1, null), l6.i.j(R.styleable.AppCompatTheme_viewInflaterClass), 0.0f, 2, null), ce0.a.c(), null, 2, null);
            interfaceC3901qJ.Y(-1003410150);
            interfaceC3901qJ.Y(212064437);
            interfaceC3901qJ.R();
            l6.e eVar = (l6.e) interfaceC3901qJ.Q(androidx.compose.ui.platform.c1.h());
            Object objE = interfaceC3901qJ.E();
            InterfaceC3901q.Companion companion2 = InterfaceC3901q.INSTANCE;
            if (objE == companion2.a()) {
                objE = new C2512z(eVar);
                interfaceC3901qJ.w(objE);
            }
            C2512z c2512z = (C2512z) objE;
            Object objE2 = interfaceC3901qJ.E();
            if (objE2 == companion2.a()) {
                objE2 = new C2498l();
                interfaceC3901qJ.w(objE2);
            }
            C2498l c2498l = (C2498l) objE2;
            Object objE3 = interfaceC3901qJ.E();
            if (objE3 == companion2.a()) {
                objE3 = C3886n5.e(Boolean.FALSE, null, 2, null);
                interfaceC3901qJ.w(objE3);
            }
            InterfaceC3848i2 interfaceC3848i22 = (InterfaceC3848i2) objE3;
            Object objE4 = interfaceC3901qJ.E();
            if (objE4 == companion2.a()) {
                objE4 = new C2502p(c2498l);
                interfaceC3901qJ.w(objE4);
            }
            C2502p c2502p2 = (C2502p) objE4;
            Object objE5 = interfaceC3901qJ.E();
            if (objE5 == companion2.a()) {
                objE5 = C3837g5.i(l30.j0.f45804a, C3837g5.k());
                interfaceC3901qJ.w(objE5);
            }
            InterfaceC3848i2 interfaceC3848i23 = (InterfaceC3848i2) objE5;
            boolean zG = interfaceC3901qJ.G(c2512z) | interfaceC3901qJ.d(257);
            Object objE6 = interfaceC3901qJ.E();
            if (zG || objE6 == companion2.a()) {
                objE6 = new d(interfaceC3848i23, c2512z, c2502p2, 257, interfaceC3848i22);
                c2502p = c2502p2;
                interfaceC3848i2 = interfaceC3848i22;
                interfaceC3901qJ.w(objE6);
            } else {
                c2502p = c2502p2;
                interfaceC3848i2 = interfaceC3848i22;
            }
            InterfaceC2455v0 interfaceC2455v0 = (InterfaceC2455v0) objE6;
            Object objE7 = interfaceC3901qJ.E();
            if (objE7 == companion2.a()) {
                objE7 = new e(interfaceC3848i2, c2502p);
                interfaceC3901qJ.w(objE7);
            }
            z30.a aVar2 = (z30.a) objE7;
            boolean zG2 = interfaceC3901qJ.G(c2512z);
            Object objE8 = interfaceC3901qJ.E();
            if (zG2 || objE8 == companion2.a()) {
                objE8 = new f(c2512z);
                interfaceC3901qJ.w(objE8);
            }
            C2403i0.a(u5.w.d(mVarD, false, (z30.l) objE8, 1, null), h4.m.e(1200550679, true, new g(interfaceC3848i23, c2498l, aVar2, digitalSavingBannerUiModel, aVar), interfaceC3901qJ, 54), interfaceC2455v0, interfaceC3901qJ, 48, 0);
            interfaceC3901qJ.R();
            interfaceC3901qJ.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901qJ.N();
            mVar3 = mVar2;
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: zb0.k
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return u.G(mVar3, digitalSavingBannerUiModel, aVar, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 G(o4.m mVar, DigitalSavingBannerUiModel digitalSavingBannerUiModel, z30.a aVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        F(mVar, digitalSavingBannerUiModel, aVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:89:0x03f4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final void H(o4.m r70, final zb0.DigitalSavingBannerUiModel r71, final z30.a<l30.j0> r72, kotlin.InterfaceC3901q r73, final int r74, final int r75) {
        /*
            Method dump skipped, instruction units count: 1043
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: zb0.u.H(o4.m, zb0.v, z30.a, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 I(o4.m mVar, DigitalSavingBannerUiModel digitalSavingBannerUiModel, z30.a aVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        H(mVar, digitalSavingBannerUiModel, aVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    public static final DigitalSavingBannerUiModel L(GandalfDigitalSavingsComponent gandalfDigitalSavingsComponent, DigitalSavingsBalanceState balance) {
        kotlin.jvm.internal.s.i(gandalfDigitalSavingsComponent, "<this>");
        kotlin.jvm.internal.s.i(balance, "balance");
        GandalfDigitalSavings gandalfPageEntity = gandalfDigitalSavingsComponent.getGandalfPageEntity();
        if (gandalfPageEntity == null) {
            return null;
        }
        k2 k2VarA = k2.INSTANCE.a(gandalfDigitalSavingsComponent.getGandalfPageEntity());
        String accountId = gandalfPageEntity.getAccountId();
        if (accountId == null) {
            return null;
        }
        x5.e eVarA = k2VarA.a(gandalfDigitalSavingsComponent.getGandalfPageEntity());
        String title = gandalfPageEntity.getTitle();
        String str = title == null ? "" : title;
        String name = gandalfDigitalSavingsComponent.getName();
        String str2 = name == null ? "" : name;
        DigitalSavingsImage digitalSavingsImage = new DigitalSavingsImage(gandalfPageEntity.getImageTall(), gandalfPageEntity.getImageWide());
        String button = gandalfPageEntity.getButton();
        String strR1 = button != null ? x60.r.r1(button, 22) : null;
        return new DigitalSavingBannerUiModel(accountId, str, str2, strR1 == null ? "" : strR1, eVarA, digitalSavingsImage, balance.getAvailableCards(), balance.getStampsForCard(), k2VarA instanceof k2.Active ? Integer.valueOf(balance.getIncompleteStamps()) : null, gandalfDigitalSavingsComponent.getGandalfPageLink(), k2VarA);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n(o4.m mVar, final int i11, final int i12, final float f11, InterfaceC3901q interfaceC3901q, final int i13, final int i14) {
        o4.m mVar2;
        int i15;
        int i16;
        int i17;
        float f12;
        InterfaceC3901q interfaceC3901q2;
        final o4.m mVar3;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-59949384);
        int i18 = i14 & 1;
        if (i18 != 0) {
            i15 = i13 | 6;
            mVar2 = mVar;
        } else if ((i13 & 6) == 0) {
            mVar2 = mVar;
            i15 = (interfaceC3901qJ.X(mVar2) ? 4 : 2) | i13;
        } else {
            mVar2 = mVar;
            i15 = i13;
        }
        if ((i13 & 48) == 0) {
            i16 = i11;
            i15 |= interfaceC3901qJ.d(i16) ? 32 : 16;
        } else {
            i16 = i11;
        }
        if ((i13 & 384) == 0) {
            i17 = i12;
            i15 |= interfaceC3901qJ.d(i17) ? 256 : 128;
        } else {
            i17 = i12;
        }
        if ((i13 & 3072) == 0) {
            f12 = f11;
            i15 |= interfaceC3901qJ.c(f12) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        } else {
            f12 = f11;
        }
        if (interfaceC3901qJ.q((i15 & 1171) != 1170, i15 & 1)) {
            o4.m mVar4 = i18 != 0 ? o4.m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(-59949384, i15, -1, "nl.kruidvat.customer.app.ui.digital_saving.CollectedStampsComposable (DigitalSavingBannerComposable.kt:436)");
            }
            InterfaceC2455v0 interfaceC2455v0B = q3.b(t2.j.f70622a.r(l6.i.j(8)), o4.e.INSTANCE.i(), interfaceC3901qJ, 54);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            o4.m mVarE = o4.k.e(interfaceC3901qJ, mVar4);
            g.Companion companion = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion.b();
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
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion.c());
            C3970z5.g(interfaceC3901qC, companion.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion.e());
            u3 u3Var = u3.f70811a;
            int i19 = i15 >> 3;
            f0.c(i16, i17, f12, true, false, ce0.a.B0(), 0L, 0L, interfaceC3901qJ, (i19 & 14) | 224256 | (i19 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) | (i19 & 896), 192);
            interfaceC3901q2 = interfaceC3901qJ;
            C3423nc.o(s5.f.c(nl.kruidvat.voordeelkaart.R.string.digital_savings_banner_stamps_label, new Object[]{Integer.valueOf(i11), Integer.valueOf(i12)}, interfaceC3901qJ, 6), null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.B0(), l6.x.g(13), new FontWeight(700), null, null, ce0.c.b(), null, l6.x.e(0.39d), null, null, null, 0L, null, null, null, 0, 0, l6.x.g(19), null, null, null, 0, 0, null, 16645976, null), interfaceC3901q2, 0, 0, 131070);
            interfaceC3901q2.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
            mVar3 = mVar4;
        } else {
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.N();
            mVar3 = mVar2;
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: zb0.h
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return u.o(mVar3, i11, i12, f11, i13, i14, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 o(o4.m mVar, int i11, int i12, float f11, int i13, int i14, InterfaceC3901q interfaceC3901q, int i15) {
        n(mVar, i11, i12, f11, interfaceC3901q, C3905q3.a(i13 | 1), i14);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void p(o4.m mVar, final int i11, final float f11, InterfaceC3901q interfaceC3901q, final int i12, final int i13) {
        o4.m mVar2;
        int i14;
        float f12;
        InterfaceC3901q interfaceC3901q2;
        final o4.m mVar3;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-1422538698);
        int i15 = i13 & 1;
        if (i15 != 0) {
            i14 = i12 | 6;
            mVar2 = mVar;
        } else if ((i12 & 6) == 0) {
            mVar2 = mVar;
            i14 = (interfaceC3901qJ.X(mVar2) ? 4 : 2) | i12;
        } else {
            mVar2 = mVar;
            i14 = i12;
        }
        if ((i12 & 48) == 0) {
            i14 |= interfaceC3901qJ.d(i11) ? 32 : 16;
        }
        if ((i12 & 384) == 0) {
            f12 = f11;
            i14 |= interfaceC3901qJ.c(f12) ? 256 : 128;
        } else {
            f12 = f11;
        }
        if (interfaceC3901qJ.q((i14 & 147) != 146, i14 & 1)) {
            o4.m mVar4 = i15 != 0 ? o4.m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(-1422538698, i14, -1, "nl.kruidvat.customer.app.ui.digital_saving.CompletedCardsComposable (DigitalSavingBannerComposable.kt:475)");
            }
            InterfaceC2455v0 interfaceC2455v0B = q3.b(t2.j.f70622a.r(l6.i.j(8)), o4.e.INSTANCE.i(), interfaceC3901qJ, 54);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            o4.m mVarE = o4.k.e(interfaceC3901qJ, mVar4);
            g.Companion companion = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion.b();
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
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion.c());
            C3970z5.g(interfaceC3901qC, companion.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion.e());
            u3 u3Var = u3.f70811a;
            f0.c(i11, i11, f12, true, false, ce0.a.q(), 0L, 0L, interfaceC3901qJ, ((i14 >> 3) & 14) | 224256 | (i14 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) | (i14 & 896), 192);
            interfaceC3901q2 = interfaceC3901qJ;
            C3423nc.o(s5.f.b(nl.kruidvat.voordeelkaart.R.string.digital_savings_banner_completed_cards, interfaceC3901qJ, 6), null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.p(), l6.x.g(13), new FontWeight(700), null, null, ce0.c.b(), null, l6.x.e(0.39d), null, null, null, 0L, null, null, null, 0, 0, l6.x.g(19), null, null, null, 0, 0, null, 16645976, null), interfaceC3901q2, 0, 0, 131070);
            interfaceC3901q2.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
            mVar3 = mVar4;
        } else {
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.N();
            mVar3 = mVar2;
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: zb0.m
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return u.q(mVar3, i11, f11, i12, i13, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 q(o4.m mVar, int i11, float f11, int i12, int i13, InterfaceC3901q interfaceC3901q, int i14) {
        p(mVar, i11, f11, interfaceC3901q, C3905q3.a(i12 | 1), i13);
        return l30.j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:82:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void r(final com.ovolab.aswgandalf.model.GandalfDigitalSavingsComponent r14, final ie0.DigitalSavingsBalanceState r15, final boolean r16, final z30.l<? super java.lang.String, l30.j0> r17, o4.m r18, kotlin.InterfaceC3901q r19, final int r20, final int r21) {
        /*
            Method dump skipped, instruction units count: 289
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: zb0.u.r(com.ovolab.aswgandalf.model.GandalfDigitalSavingsComponent, ie0.o, boolean, z30.l, o4.m, z3.q, int, int):void");
    }

    public static final void s(o4.m mVar, final DigitalSavingBannerUiModel uiState, final boolean z11, final z30.l<? super String, l30.j0> onOpen, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        o4.m mVar2;
        int i13;
        InterfaceC3901q interfaceC3901q2;
        final o4.m mVar3;
        o4.m mVar4;
        kotlin.jvm.internal.s.i(uiState, "uiState");
        kotlin.jvm.internal.s.i(onOpen, "onOpen");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(1603157303);
        int i14 = i12 & 1;
        if (i14 != 0) {
            i13 = i11 | 6;
            mVar2 = mVar;
        } else if ((i11 & 6) == 0) {
            mVar2 = mVar;
            i13 = (interfaceC3901qJ.X(mVar2) ? 4 : 2) | i11;
        } else {
            mVar2 = mVar;
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= interfaceC3901qJ.X(uiState) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i13 |= interfaceC3901qJ.b(z11) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i13 |= interfaceC3901qJ.G(onOpen) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if (interfaceC3901qJ.q((i13 & 1171) != 1170, i13 & 1)) {
            o4.m mVar5 = i14 != 0 ? o4.m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(1603157303, i13, -1, "nl.kruidvat.customer.app.ui.digital_saving.DigitalSavingBannerComposable (DigitalSavingBannerComposable.kt:143)");
            }
            int i15 = i13 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle;
            boolean z12 = (i15 == 32) | ((i13 & 7168) == 2048);
            Object objE = interfaceC3901qJ.E();
            if (z12 || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.l() { // from class: zb0.p
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return u.x(uiState, onOpen, (String) obj);
                    }
                };
                interfaceC3901qJ.w(objE);
            }
            final z30.l lVar = (z30.l) objE;
            Object objE2 = interfaceC3901qJ.E();
            InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
            if (objE2 == companion.a()) {
                objE2 = C3886n5.e(Boolean.TRUE, null, 2, null);
                interfaceC3901qJ.w(objE2);
            }
            final InterfaceC3848i2 interfaceC3848i2 = (InterfaceC3848i2) objE2;
            RoundedCornerShape roundedCornerShapeC = b3.g.c(l6.i.j(8));
            interfaceC3901q2 = interfaceC3901qJ;
            o4.m mVarH = n2.p.h(s4.f.a(n2.j.c(mVar5, ce0.a.c(), roundedCornerShapeC), roundedCornerShapeC), k00.a.d(1, 0.0f, null, interfaceC3901q2, 6, 3), ce0.a.j(), roundedCornerShapeC);
            boolean zX = (i15 == 32) | interfaceC3901q2.X(lVar);
            Object objE3 = interfaceC3901q2.E();
            if (zX || objE3 == companion.a()) {
                objE3 = new z30.a() { // from class: zb0.q
                    @Override // z30.a
                    public final Object invoke() {
                        return u.A(uiState, lVar);
                    }
                };
                interfaceC3901q2.w(objE3);
            }
            o4.m mVarL = ee0.l0.l(mVarH, (z30.a) objE3);
            boolean z13 = i15 == 32;
            Object objE4 = interfaceC3901q2.E();
            if (z13 || objE4 == companion.a()) {
                objE4 = new z30.l() { // from class: zb0.r
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return u.B(uiState, interfaceC3848i2, ((Boolean) obj).booleanValue());
                    }
                };
                interfaceC3901q2.w(objE4);
            }
            o4.m mVarV = ee0.l0.v(mVarL, 50, null, (z30.l) objE4, 2, null);
            if (z11) {
                interfaceC3901q2.Y(-375614810);
                boolean zX2 = (i15 == 32) | interfaceC3901q2.X(lVar);
                Object objE5 = interfaceC3901q2.E();
                if (zX2 || objE5 == companion.a()) {
                    objE5 = new z30.a() { // from class: zb0.s
                        @Override // z30.a
                        public final Object invoke() {
                            return u.C(uiState, lVar);
                        }
                    };
                    interfaceC3901q2.w(objE5);
                }
                z30.a aVar = (z30.a) objE5;
                mVar4 = mVar5;
                F(mVarV, uiState, aVar, interfaceC3901q2, i15, 0);
                interfaceC3901q2.R();
            } else {
                mVar4 = mVar5;
                interfaceC3901q2.Y(-375381752);
                boolean zX3 = (i15 == 32) | interfaceC3901q2.X(lVar);
                Object objE6 = interfaceC3901q2.E();
                if (zX3 || objE6 == companion.a()) {
                    objE6 = new z30.a() { // from class: zb0.t
                        @Override // z30.a
                        public final Object invoke() {
                            return u.u(uiState, lVar);
                        }
                    };
                    interfaceC3901q2.w(objE6);
                }
                H(mVarV, uiState, (z30.a) objE6, interfaceC3901q2, i15, 0);
                interfaceC3901q2.R();
            }
            if (C3804c0.m()) {
                C3804c0.p();
            }
            mVar3 = mVar4;
        } else {
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.N();
            mVar3 = mVar2;
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: zb0.i
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return u.v(mVar3, uiState, z11, onOpen, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 t(GandalfDigitalSavingsComponent gandalfDigitalSavingsComponent, DigitalSavingsBalanceState digitalSavingsBalanceState, boolean z11, z30.l lVar, o4.m mVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        r(gandalfDigitalSavingsComponent, digitalSavingsBalanceState, z11, lVar, mVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 u(DigitalSavingBannerUiModel digitalSavingBannerUiModel, z30.l lVar) {
        String gandalfPageLink = digitalSavingBannerUiModel.getGandalfPageLink();
        if (gandalfPageLink != null) {
            lVar.invoke(gandalfPageLink);
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 v(o4.m mVar, DigitalSavingBannerUiModel digitalSavingBannerUiModel, boolean z11, z30.l lVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        s(mVar, digitalSavingBannerUiModel, z11, lVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 w(GandalfDigitalSavingsComponent gandalfDigitalSavingsComponent, DigitalSavingsBalanceState digitalSavingsBalanceState, boolean z11, z30.l lVar, o4.m mVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        r(gandalfDigitalSavingsComponent, digitalSavingsBalanceState, z11, lVar, mVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 x(DigitalSavingBannerUiModel digitalSavingBannerUiModel, z30.l lVar, String it) {
        kotlin.jvm.internal.s.i(it, "it");
        e90.a.f25306a.a(new w80.d(digitalSavingBannerUiModel.getId(), digitalSavingBannerUiModel.getTitle(), digitalSavingBannerUiModel.getCreativeName(), "digital_saving"));
        lVar.invoke(it);
        return l30.j0.f45804a;
    }

    private static final boolean y(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    private static final void z(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }
}
