package kotlin;

import com.adyen.threeds2.R;
import f70.k;
import f70.o0;
import i2.h0;
import i2.o;
import i2.o3;
import java.util.List;
import kotlin.AbstractC2444s1;
import kotlin.InterfaceC2451u0;
import kotlin.InterfaceC2458w0;
import kotlin.InterfaceC2461x0;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.v;
import l6.c;
import l6.i;
import l6.u;
import n5.e0;
import o4.m;
import z30.l;
import z30.p;

/* JADX INFO: renamed from: v3.oa, reason: case insensitive filesystem */
/* JADX INFO: compiled from: TabRow.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B9\u0012\u0012\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0016\u001a\u00020\u0015*\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R.\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R(\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R$\u00104\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u000201\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R$\u00106\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u000201\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00103R\u0018\u00109\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0018\u0010;\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u00108¨\u0006<"}, d2 = {"Lv3/oa;", "Lo4/m$c;", "Ln5/e0;", "Lz3/t5;", "", "Lv3/wa;", "tabPositionsState", "", "selectedTabIndex", "", "followContentSize", "Li2/h0;", "Ll6/i;", "animationSpec", "<init>", "(Lz3/t5;IZLi2/h0;)V", "Ll5/x0;", "Ll5/u0;", "measurable", "Ll6/c;", "constraints", "Ll5/w0;", "d", "(Ll5/x0;Ll5/u0;J)Ll5/w0;", "p", "Lz3/t5;", "getTabPositionsState", "()Lz3/t5;", "h3", "(Lz3/t5;)V", "q", "I", "getSelectedTabIndex", "()I", "g3", "(I)V", "r", "Z", "getFollowContentSize", "()Z", "f3", "(Z)V", "x", "Li2/h0;", "b3", "()Li2/h0;", "e3", "(Li2/h0;)V", "Li2/b;", "Li2/o;", "y", "Li2/b;", "offsetAnimatable", "A", "widthAnimatable", "B", "Ll6/i;", "initialOffset", "C", "initialWidth", "material3"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3436oa extends m.c implements e0 {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private i2.b<i, o> widthAnimatable;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private i initialOffset;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private i initialWidth;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private InterfaceC3928t5<? extends List<TabPosition>> tabPositionsState;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private int selectedTabIndex;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private boolean followContentSize;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private h0<i> animationSpec;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private i2.b<i, o> offsetAnimatable;

    /* JADX INFO: renamed from: v3.oa$a */
    /* JADX INFO: compiled from: TabRow.kt */
    @f(c = "androidx.compose.material3.TabIndicatorOffsetNode$measure$2", f = "TabRow.kt", l = {715}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f78925a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ i2.b<i, o> f78926b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ float f78927c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ C3436oa f78928d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(i2.b<i, o> bVar, float f11, C3436oa c3436oa, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f78926b = bVar;
            this.f78927c = f11;
            this.f78928d = c3436oa;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new a(this.f78926b, this.f78927c, this.f78928d, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f78925a;
            if (i11 == 0) {
                v.b(obj);
                i2.b<i, o> bVar = this.f78926b;
                i iVarD = i.d(this.f78927c);
                h0<i> h0VarB3 = this.f78928d.b3();
                this.f78925a = 1;
                if (i2.b.h(bVar, iVarD, h0VarB3, null, null, this, 12, null) == objF) {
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

    /* JADX INFO: renamed from: v3.oa$b */
    /* JADX INFO: compiled from: TabRow.kt */
    @f(c = "androidx.compose.material3.TabIndicatorOffsetNode$measure$3", f = "TabRow.kt", l = {731}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class b extends kotlin.coroutines.jvm.internal.m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f78929a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ i2.b<i, o> f78930b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ float f78931c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ C3436oa f78932d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(i2.b<i, o> bVar, float f11, C3436oa c3436oa, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f78930b = bVar;
            this.f78931c = f11;
            this.f78932d = c3436oa;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new b(this.f78930b, this.f78931c, this.f78932d, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f78929a;
            if (i11 == 0) {
                v.b(obj);
                i2.b<i, o> bVar = this.f78930b;
                i iVarD = i.d(this.f78931c);
                h0<i> h0VarB3 = this.f78932d.b3();
                this.f78929a = 1;
                if (i2.b.h(bVar, iVarD, h0VarB3, null, null, this, 12, null) == objF) {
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

    public C3436oa(InterfaceC3928t5<? extends List<TabPosition>> interfaceC3928t5, int i11, boolean z11, h0<i> h0Var) {
        this.tabPositionsState = interfaceC3928t5;
        this.selectedTabIndex = i11;
        this.followContentSize = z11;
        this.animationSpec = h0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 c3(AbstractC2444s1.a aVar) {
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 d3(AbstractC2444s1 abstractC2444s1, InterfaceC2461x0 interfaceC2461x0, float f11, AbstractC2444s1.a aVar) {
        AbstractC2444s1.a.C(aVar, abstractC2444s1, interfaceC2461x0.O0(f11), 0, 0.0f, 4, null);
        return j0.f45804a;
    }

    public final h0<i> b3() {
        return this.animationSpec;
    }

    @Override // n5.e0
    public InterfaceC2458w0 d(final InterfaceC2461x0 interfaceC2461x0, InterfaceC2451u0 interfaceC2451u0, long j11) {
        if (this.tabPositionsState.getValue().isEmpty()) {
            return InterfaceC2461x0.U1(interfaceC2461x0, 0, 0, null, new l() { // from class: v3.ma
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return C3436oa.c3((AbstractC2444s1.a) obj);
                }
            }, 4, null);
        }
        float contentWidth = this.followContentSize ? this.tabPositionsState.getValue().get(this.selectedTabIndex).getContentWidth() : this.tabPositionsState.getValue().get(this.selectedTabIndex).getWidth();
        if (this.initialWidth != null) {
            i2.b<i, o> bVar = this.widthAnimatable;
            if (bVar == null) {
                i iVar = this.initialWidth;
                s.f(iVar);
                i2.b<i, o> bVar2 = new i2.b<>(iVar, o3.N(i.INSTANCE), null, null, 12, null);
                this.widthAnimatable = bVar2;
                bVar = bVar2;
            }
            if (!i.l(contentWidth, bVar.n().getValue())) {
                k.d(y2(), null, null, new a(bVar, contentWidth, this, null), 3, null);
            }
        } else {
            this.initialWidth = i.d(contentWidth);
        }
        float left = this.tabPositionsState.getValue().get(this.selectedTabIndex).getLeft();
        if (this.initialOffset != null) {
            i2.b<i, o> bVar3 = this.offsetAnimatable;
            if (bVar3 == null) {
                i iVar2 = this.initialOffset;
                s.f(iVar2);
                i2.b<i, o> bVar4 = new i2.b<>(iVar2, o3.N(i.INSTANCE), null, null, 12, null);
                this.offsetAnimatable = bVar4;
                bVar3 = bVar4;
            }
            if (!i.l(left, bVar3.n().getValue())) {
                k.d(y2(), null, null, new b(bVar3, left, this, null), 3, null);
            }
        } else {
            this.initialOffset = i.d(left);
        }
        if (interfaceC2461x0.getLayoutDirection() == u.Ltr) {
            i2.b<i, o> bVar5 = this.offsetAnimatable;
            if (bVar5 != null) {
                left = bVar5.q().getValue();
            }
        } else {
            i2.b<i, o> bVar6 = this.offsetAnimatable;
            if (bVar6 != null) {
                left = bVar6.q().getValue();
            }
            left = i.j(-left);
        }
        i2.b<i, o> bVar7 = this.widthAnimatable;
        if (bVar7 != null) {
            contentWidth = bVar7.q().getValue();
        }
        final AbstractC2444s1 abstractC2444s1N0 = interfaceC2451u0.n0(c.d(j11, interfaceC2461x0.O0(contentWidth), interfaceC2461x0.O0(contentWidth), 0, 0, 12, null));
        final float f11 = left;
        return InterfaceC2461x0.U1(interfaceC2461x0, abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), null, new l() { // from class: v3.na
            @Override // z30.l
            public final Object invoke(Object obj) {
                return C3436oa.d3(abstractC2444s1N0, interfaceC2461x0, f11, (AbstractC2444s1.a) obj);
            }
        }, 4, null);
    }

    public final void e3(h0<i> h0Var) {
        this.animationSpec = h0Var;
    }

    public final void f3(boolean z11) {
        this.followContentSize = z11;
    }

    public final void g3(int i11) {
        this.selectedTabIndex = i11;
    }

    public final void h3(InterfaceC3928t5<? extends List<TabPosition>> interfaceC3928t5) {
        this.tabPositionsState = interfaceC3928t5;
    }
}
