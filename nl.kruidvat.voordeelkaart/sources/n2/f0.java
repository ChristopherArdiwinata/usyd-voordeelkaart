package n2;

import android.view.KeyEvent;
import com.adyen.threeds2.R;
import e5.IndirectPointerInputChange;
import f5.a;
import kotlin.C2546g2;
import kotlin.C3804c0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;

/* JADX INFO: compiled from: Clickable.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\u001aC\u0010\n\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001aM\u0010\u000e\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001aU\u0010\u0012\u001a\u00020\u0000*\u00020\u00002\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u0002\u001a\u00020\u00012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0087\u0001\u0010\u0018\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\b\b\u0002\u0010\u0017\u001a\u00020\u00012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u008f\u0001\u0010\u001a\u001a\u00020\u0000*\u00020\u00002\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u0002\u001a\u00020\u00012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\b\b\u0002\u0010\u0017\u001a\u00020\u00012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u0013\u0010\u001d\u001a\u00020\u0001*\u00020\u001cH\u0000¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u0017\u0010\u001f\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001f\u0010 \u001a\u0013\u0010\"\u001a\u00020\u0001*\u00020!H\u0002¢\u0006\u0004\b\"\u0010#\u001a\u0013\u0010$\u001a\u00020\u0001*\u00020!H\u0002¢\u0006\u0004\b$\u0010#\u001a\u0013\u0010%\u001a\u00020\u0001*\u00020!H\u0002¢\u0006\u0004\b%\u0010#\"\u0018\u0010)\u001a\u00020\u0001*\u00020&8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b'\u0010(\"\u0018\u0010+\u001a\u00020\u0001*\u00020&8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b*\u0010(\"\u0018\u0010-\u001a\u00020\u0001*\u00020&8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b,\u0010(¨\u0006."}, d2 = {"Lo4/m;", "", "enabled", "", "onClickLabel", "Lu5/l;", "role", "Lkotlin/Function0;", "Ll30/j0;", "onClick", "m", "(Lo4/m;ZLjava/lang/String;Lu5/l;Lz30/a;)Lo4/m;", "Lr2/m;", "interactionSource", "o", "(Lo4/m;ZLjava/lang/String;Lu5/l;Lr2/m;Lz30/a;)Lo4/m;", "Ln2/l1;", "indication", "k", "(Lo4/m;Lr2/m;Ln2/l1;ZLjava/lang/String;Lu5/l;Lz30/a;)Lo4/m;", "onLongClickLabel", "onLongClick", "onDoubleClick", "hapticFeedbackEnabled", "t", "(Lo4/m;ZLjava/lang/String;Lu5/l;Ljava/lang/String;Lz30/a;Lz30/a;ZLr2/m;Lz30/a;)Lo4/m;", "r", "(Lo4/m;Lr2/m;Ln2/l1;ZLjava/lang/String;Lu5/l;Ljava/lang/String;Lz30/a;Lz30/a;ZLz30/a;)Lo4/m;", "Ln5/i2;", "v", "(Ln5/i2;)Z", "B", "(Ln2/l1;)Ljava/lang/String;", "Le5/f;", "j", "(Le5/f;)Z", "i", "z", "Lf5/b;", "A", "(Landroid/view/KeyEvent;)Z", "isPress", "x", "isClick", "y", "isEnter", "foundation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class f0 {

    /* JADX INFO: compiled from: Clickable.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements z30.q<o4.m, InterfaceC3901q, Integer, o4.m> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ l1 f50585a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f50586b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f50587c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ u5.l f50588d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ z30.a f50589e;

        public a(l1 l1Var, boolean z11, String str, u5.l lVar, z30.a aVar) {
            this.f50585a = l1Var;
            this.f50586b = z11;
            this.f50587c = str;
            this.f50588d = lVar;
            this.f50589e = aVar;
        }

        public final o4.m a(o4.m mVar, InterfaceC3901q interfaceC3901q, int i11) {
            interfaceC3901q.Y(-1525724089);
            if (C3804c0.m()) {
                C3804c0.q(-1525724089, i11, -1, "androidx.compose.foundation.clickableWithIndicationIfNeeded.<anonymous> (Clickable.kt:634)");
            }
            Object objE = interfaceC3901q.E();
            if (objE == InterfaceC3901q.INSTANCE.a()) {
                objE = r2.l.a();
                interfaceC3901q.w(objE);
            }
            r2.m mVar2 = (r2.m) objE;
            o4.m mVarX = p1.e(o4.m.INSTANCE, mVar2, this.f50585a).x(new c0(mVar2, null, false, this.f50586b, this.f50587c, this.f50588d, this.f50589e, null));
            if (C3804c0.m()) {
                C3804c0.p();
            }
            interfaceC3901q.R();
            return mVarX;
        }

        @Override // z30.q
        public /* bridge */ /* synthetic */ o4.m invoke(o4.m mVar, InterfaceC3901q interfaceC3901q, Integer num) {
            return a(mVar, interfaceC3901q, num.intValue());
        }
    }

    /* JADX INFO: compiled from: InspectableValue.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/platform/a2;", "Ll30/j0;", "a", "(Landroidx/compose/ui/platform/a2;)V"}, k = 3, mv = {2, 0, 0})
    public static final class b extends kotlin.jvm.internal.u implements z30.l<androidx.compose.ui.platform.a2, l30.j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f50590b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f50591c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ u5.l f50592d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ z30.a f50593e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(boolean z11, String str, u5.l lVar, z30.a aVar) {
            super(1);
            this.f50590b = z11;
            this.f50591c = str;
            this.f50592d = lVar;
            this.f50593e = aVar;
        }

        public final void a(androidx.compose.ui.platform.a2 a2Var) {
            a2Var.b("clickable");
            a2Var.getProperties().b("enabled", Boolean.valueOf(this.f50590b));
            a2Var.getProperties().b("onClickLabel", this.f50591c);
            a2Var.getProperties().b("role", this.f50592d);
            a2Var.getProperties().b("onClick", this.f50593e);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(androidx.compose.ui.platform.a2 a2Var) {
            a(a2Var);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: Clickable.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class c implements z30.q<o4.m, InterfaceC3901q, Integer, o4.m> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ l1 f50594a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f50595b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f50596c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ u5.l f50597d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ z30.a f50598e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ String f50599f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ z30.a f50600g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ z30.a f50601h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ boolean f50602i;

        public c(l1 l1Var, boolean z11, String str, u5.l lVar, z30.a aVar, String str2, z30.a aVar2, z30.a aVar3, boolean z12) {
            this.f50594a = l1Var;
            this.f50595b = z11;
            this.f50596c = str;
            this.f50597d = lVar;
            this.f50598e = aVar;
            this.f50599f = str2;
            this.f50600g = aVar2;
            this.f50601h = aVar3;
            this.f50602i = z12;
        }

        public final o4.m a(o4.m mVar, InterfaceC3901q interfaceC3901q, int i11) {
            interfaceC3901q.Y(-1525724089);
            if (C3804c0.m()) {
                C3804c0.q(-1525724089, i11, -1, "androidx.compose.foundation.clickableWithIndicationIfNeeded.<anonymous> (Clickable.kt:634)");
            }
            Object objE = interfaceC3901q.E();
            if (objE == InterfaceC3901q.INSTANCE.a()) {
                objE = r2.l.a();
                interfaceC3901q.w(objE);
            }
            r2.m mVar2 = (r2.m) objE;
            o4.m mVarX = p1.e(o4.m.INSTANCE, mVar2, this.f50594a).x(new k0(mVar2, null, false, this.f50595b, this.f50596c, this.f50597d, this.f50598e, this.f50599f, this.f50600g, this.f50601h, this.f50602i, null));
            if (C3804c0.m()) {
                C3804c0.p();
            }
            interfaceC3901q.R();
            return mVarX;
        }

        @Override // z30.q
        public /* bridge */ /* synthetic */ o4.m invoke(o4.m mVar, InterfaceC3901q interfaceC3901q, Integer num) {
            return a(mVar, interfaceC3901q, num.intValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean A(KeyEvent keyEvent) {
        return f5.c.e(f5.d.b(keyEvent), f5.c.INSTANCE.a()) && y(keyEvent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String B(l1 l1Var) {
        return "clickable only supports IndicationNodeFactory instances provided to LocalIndication, but Indication was provided instead. Either migrate the Indication implementation to implement IndicationNodeFactory, or use the other clickable overload that takes an Indication parameter, and explicitly pass LocalIndication.current there. The Indication instance provided here was: " + l1Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean i(IndirectPointerInputChange indirectPointerInputChange) {
        return !indirectPointerInputChange.getPreviousPressed() && indirectPointerInputChange.getPressed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean j(IndirectPointerInputChange indirectPointerInputChange) {
        return (indirectPointerInputChange.getIsConsumed() || !indirectPointerInputChange.getPreviousPressed() || indirectPointerInputChange.getPressed()) ? false : true;
    }

    public static final o4.m k(o4.m mVar, r2.m mVar2, l1 l1Var, boolean z11, String str, u5.l lVar, z30.a<l30.j0> aVar) {
        o4.m mVarC;
        if (l1Var instanceof t1) {
            mVarC = new c0(mVar2, (t1) l1Var, false, z11, str, lVar, aVar, null);
        } else if (l1Var == null) {
            mVarC = new c0(mVar2, null, false, z11, str, lVar, aVar, null);
        } else if (mVar2 != null) {
            mVarC = p1.e(o4.m.INSTANCE, mVar2, l1Var).x(new c0(mVar2, null, false, z11, str, lVar, aVar, null));
        } else {
            mVarC = o4.k.c(o4.m.INSTANCE, null, new a(l1Var, z11, str, lVar, aVar), 1, null);
        }
        return mVar.x(mVarC);
    }

    public static /* synthetic */ o4.m l(o4.m mVar, r2.m mVar2, l1 l1Var, boolean z11, String str, u5.l lVar, z30.a aVar, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z11 = true;
        }
        return k(mVar, mVar2, l1Var, z11, (i11 & 8) != 0 ? null : str, (i11 & 16) != 0 ? null : lVar, aVar);
    }

    @l30.e
    public static final /* synthetic */ o4.m m(o4.m mVar, final boolean z11, final String str, final u5.l lVar, final z30.a aVar) {
        return o4.k.b(mVar, androidx.compose.ui.platform.y1.b() ? new b(z11, str, lVar, aVar) : androidx.compose.ui.platform.y1.a(), new z30.q() { // from class: n2.e0
            @Override // z30.q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return f0.q(z11, str, lVar, aVar, (o4.m) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
            }
        });
    }

    public static /* synthetic */ o4.m n(o4.m mVar, boolean z11, String str, u5.l lVar, z30.a aVar, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = true;
        }
        if ((i11 & 2) != 0) {
            str = null;
        }
        if ((i11 & 4) != 0) {
            lVar = null;
        }
        return m(mVar, z11, str, lVar, aVar);
    }

    public static final o4.m o(o4.m mVar, boolean z11, String str, u5.l lVar, r2.m mVar2, z30.a<l30.j0> aVar) {
        return mVar.x(new c0(mVar2, null, true, z11, str, lVar, aVar, null));
    }

    public static /* synthetic */ o4.m p(o4.m mVar, boolean z11, String str, u5.l lVar, r2.m mVar2, z30.a aVar, int i11, Object obj) {
        r2.m mVar3;
        z30.a aVar2;
        String str2;
        u5.l lVar2;
        o4.m mVar4;
        if ((i11 & 1) != 0) {
            z11 = true;
        }
        if ((i11 & 2) != 0) {
            str = null;
        }
        if ((i11 & 4) != 0) {
            lVar = null;
        }
        if ((i11 & 8) != 0) {
            mVar3 = null;
            str2 = str;
            aVar2 = aVar;
            mVar4 = mVar;
            lVar2 = lVar;
        } else {
            mVar3 = mVar2;
            aVar2 = aVar;
            str2 = str;
            lVar2 = lVar;
            mVar4 = mVar;
        }
        return o(mVar4, z11, str2, lVar2, mVar3, aVar2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final o4.m q(boolean z11, String str, u5.l lVar, z30.a aVar, o4.m mVar, InterfaceC3901q interfaceC3901q, int i11) {
        r2.m mVar2;
        interfaceC3901q.Y(-756081143);
        if (C3804c0.m()) {
            C3804c0.q(-756081143, i11, -1, "androidx.compose.foundation.clickable.<anonymous> (Clickable.kt:141)");
        }
        l1 l1Var = (l1) interfaceC3901q.Q(p1.d());
        if (l1Var instanceof t1) {
            interfaceC3901q.Y(-1604682242);
            interfaceC3901q.R();
            mVar2 = null;
        } else {
            interfaceC3901q.Y(-1604549624);
            Object objE = interfaceC3901q.E();
            if (objE == InterfaceC3901q.INSTANCE.a()) {
                objE = r2.l.a();
                interfaceC3901q.w(objE);
            }
            mVar2 = (r2.m) objE;
            interfaceC3901q.R();
        }
        o4.m mVarK = k(o4.m.INSTANCE, mVar2, l1Var, z11, str, lVar, aVar);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        interfaceC3901q.R();
        return mVarK;
    }

    public static final o4.m r(o4.m mVar, r2.m mVar2, l1 l1Var, boolean z11, String str, u5.l lVar, String str2, z30.a<l30.j0> aVar, z30.a<l30.j0> aVar2, boolean z12, z30.a<l30.j0> aVar3) {
        o4.m mVarC;
        if (l1Var instanceof t1) {
            mVarC = new k0(mVar2, (t1) l1Var, false, z11, str, lVar, aVar3, str2, aVar, aVar2, z12, null);
        } else if (l1Var == null) {
            mVarC = new k0(mVar2, null, false, z11, str, lVar, aVar3, str2, aVar, aVar2, z12, null);
        } else if (mVar2 != null) {
            mVarC = p1.e(o4.m.INSTANCE, mVar2, l1Var).x(new k0(mVar2, null, false, z11, str, lVar, aVar3, str2, aVar, aVar2, z12, null));
        } else {
            mVarC = o4.k.c(o4.m.INSTANCE, null, new c(l1Var, z11, str, lVar, aVar3, str2, aVar, aVar2, z12), 1, null);
        }
        return mVar.x(mVarC);
    }

    public static /* synthetic */ o4.m s(o4.m mVar, r2.m mVar2, l1 l1Var, boolean z11, String str, u5.l lVar, String str2, z30.a aVar, z30.a aVar2, boolean z12, z30.a aVar3, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z11 = true;
        }
        if ((i11 & 8) != 0) {
            str = null;
        }
        if ((i11 & 16) != 0) {
            lVar = null;
        }
        if ((i11 & 32) != 0) {
            str2 = null;
        }
        if ((i11 & 64) != 0) {
            aVar = null;
        }
        if ((i11 & 128) != 0) {
            aVar2 = null;
        }
        if ((i11 & 256) != 0) {
            z12 = true;
        }
        return r(mVar, mVar2, l1Var, z11, str, lVar, str2, aVar, aVar2, z12, aVar3);
    }

    public static final o4.m t(o4.m mVar, boolean z11, String str, u5.l lVar, String str2, z30.a<l30.j0> aVar, z30.a<l30.j0> aVar2, boolean z12, r2.m mVar2, z30.a<l30.j0> aVar3) {
        return mVar.x(new k0(mVar2, null, true, z11, str, lVar, aVar3, str2, aVar, aVar2, z12, null));
    }

    public static /* synthetic */ o4.m u(o4.m mVar, boolean z11, String str, u5.l lVar, String str2, z30.a aVar, z30.a aVar2, boolean z12, r2.m mVar2, z30.a aVar3, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = true;
        }
        if ((i11 & 2) != 0) {
            str = null;
        }
        if ((i11 & 4) != 0) {
            lVar = null;
        }
        if ((i11 & 8) != 0) {
            str2 = null;
        }
        if ((i11 & 16) != 0) {
            aVar = null;
        }
        if ((i11 & 32) != 0) {
            aVar2 = null;
        }
        if ((i11 & 64) != 0) {
            z12 = true;
        }
        if ((i11 & 128) != 0) {
            mVar2 = null;
        }
        return t(mVar, z11, str, lVar, str2, aVar, aVar2, z12, mVar2, aVar3);
    }

    public static final boolean v(n5.i2 i2Var) {
        final kotlin.jvm.internal.j0 j0Var = new kotlin.jvm.internal.j0();
        n5.j2.c(i2Var, C2546g2.INSTANCE, new z30.l() { // from class: n2.d0
            @Override // z30.l
            public final Object invoke(Object obj) {
                return Boolean.valueOf(f0.w(j0Var, (n5.i2) obj));
            }
        });
        return j0Var.f45117a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean w(kotlin.jvm.internal.j0 r2, n5.i2 r3) {
        /*
            boolean r0 = r2.f45117a
            r1 = 1
            if (r0 != 0) goto L15
            java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.foundation.gestures.ScrollableContainerNode"
            kotlin.jvm.internal.s.g(r3, r0)
            p2.g2 r3 = (kotlin.C2546g2) r3
            boolean r3 = r3.getEnabled()
            if (r3 == 0) goto L13
            goto L15
        L13:
            r3 = 0
            goto L16
        L15:
            r3 = r1
        L16:
            r2.f45117a = r3
            r2 = r3 ^ 1
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: n2.f0.w(kotlin.jvm.internal.j0, n5.i2):boolean");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean x(KeyEvent keyEvent) {
        return f5.c.e(f5.d.b(keyEvent), f5.c.INSTANCE.b()) && y(keyEvent);
    }

    private static final boolean y(KeyEvent keyEvent) {
        long jA = f5.d.a(keyEvent);
        a.Companion companion = f5.a.INSTANCE;
        return f5.a.G(jA, companion.i()) || f5.a.G(jA, companion.n()) || f5.a.G(jA, companion.v()) || f5.a.G(jA, companion.z());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean z(IndirectPointerInputChange indirectPointerInputChange) {
        return indirectPointerInputChange.getPreviousPressed() && indirectPointerInputChange.getPressed();
    }
}
