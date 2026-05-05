package cb0;

import ab0.BabyClubJoinState;
import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kc0.a1;
import kotlin.C3804c0;
import kotlin.C3905q3;
import kotlin.EnumC3523u7;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Tooltip;
import kotlin.yg;
import l30.j0;
import nl.kruidvat.customer.app.core.KVApp;
import t2.e3;
import t2.x3;

/* JADX INFO: compiled from: BabyClubJoinSheet.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a«\u0001\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00002\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\u0016\b\u0002\u0010\f\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u000b0\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\r2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000b0\r2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000b0\r2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000b0\r2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000b0\rH\u0007¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0017²\u0006\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u00158\n@\nX\u008a\u008e\u0002"}, d2 = {"", "show", "", OTUXParamsKeys.OT_UX_TITLE, "subtitle", "Lkc0/a1;", "formStepUseCase", "shouldGoToMyKvAfterJoin", "Lab0/i;", "babyClubJoinState", "Lkotlin/Function1;", "Ll30/j0;", "onCheckBirthDate", "Lkotlin/Function0;", "onSelectBirthDate", "onSubmitted", "onError", "onDismiss", "onNavigateToMyKVPage", "n", "(ZLjava/lang/String;Ljava/lang/String;Lkc0/a1;ZLab0/i;Lz30/l;Lz30/a;Lz30/a;Lz30/a;Lz30/a;Lz30/a;Lz3/q;III)V", "Ltb0/kh;", "tooltip", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class i0 {

    /* JADX INFO: compiled from: BabyClubJoinSheet.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f12664a;

        static {
            int[] iArr = new int[ab0.j.values().length];
            try {
                iArr[ab0.j.ACTIVATED_GIFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ab0.j.ACTIVATED_NO_GIFT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ab0.j.BIRTH_DATE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ab0.j.BABY_NO_GIFT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ab0.j.BABY_WITH_GIFT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[ab0.j.BABY_PREGNANCY.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f12664a = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 A(InterfaceC3848i2 interfaceC3848i2) {
        interfaceC3848i2.setValue(Boolean.FALSE);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 B(Tooltip tooltip, o4.m modifier, final z30.a aVar, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        kotlin.jvm.internal.s.i(modifier, "modifier");
        if ((i11 & 6) == 0) {
            i12 = i11 | (interfaceC3901q.X(modifier) ? 4 : 2);
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901q.G(aVar) ? 32 : 16;
        }
        int i13 = i12;
        if (interfaceC3901q.q((i13 & 147) != 146, i13 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1628226288, i13, -1, "nl.kruidvat.customer.app.ui.babyclub.join.BabyClubJoinSheet.<anonymous>.<anonymous> (BabyClubJoinSheet.kt:173)");
            }
            o4.m mVarR = e3.r(n2.j.d(modifier, ce0.a.c(), null, 2, null), 0.0f, 0.0f, 0.0f, l6.i.j(16), 7, null);
            boolean z11 = (i13 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) == 32;
            Object objE = interfaceC3901q.E();
            if (z11 || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: cb0.h0
                    @Override // z30.a
                    public final Object invoke() {
                        return i0.C(aVar);
                    }
                };
                interfaceC3901q.w(objE);
            }
            yg.d(tooltip, mVarR, (z30.a) objE, interfaceC3901q, 0, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 C(z30.a aVar) {
        if (aVar != null) {
        }
        return j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0459  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0469  */
    /* JADX WARN: Removed duplicated region for block: B:232:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0128  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void n(final boolean r49, java.lang.String r50, java.lang.String r51, kc0.a1 r52, boolean r53, ab0.BabyClubJoinState r54, z30.l<? super java.lang.String, l30.j0> r55, final z30.a<l30.j0> r56, final z30.a<l30.j0> r57, final z30.a<l30.j0> r58, final z30.a<l30.j0> r59, final z30.a<l30.j0> r60, kotlin.InterfaceC3901q r61, final int r62, final int r63, final int r64) {
        /*
            Method dump skipped, instruction units count: 1161
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cb0.i0.n(boolean, java.lang.String, java.lang.String, kc0.a1, boolean, ab0.i, z30.l, z30.a, z30.a, z30.a, z30.a, z30.a, z3.q, int, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 o(String str) {
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 p(InterfaceC3848i2 interfaceC3848i2, InterfaceC3848i2 interfaceC3848i22) {
        interfaceC3848i2.setValue(Boolean.FALSE);
        interfaceC3848i22.setValue("");
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 q(boolean z11, String str, String str2, a1 a1Var, boolean z12, BabyClubJoinState babyClubJoinState, z30.l lVar, z30.a aVar, z30.a aVar2, z30.a aVar3, z30.a aVar4, z30.a aVar5, int i11, int i12, int i13, InterfaceC3901q interfaceC3901q, int i14) {
        n(z11, str, str2, a1Var, z12, babyClubJoinState, lVar, aVar, aVar2, aVar3, aVar4, aVar5, interfaceC3901q, C3905q3.a(i11 | 1), C3905q3.a(i12), i13);
        return j0.f45804a;
    }

    private static final Tooltip r(InterfaceC3848i2<Tooltip> interfaceC3848i2) {
        return interfaceC3848i2.getValue();
    }

    private static final void s(InterfaceC3848i2<Tooltip> interfaceC3848i2, Tooltip tooltip) {
        interfaceC3848i2.setValue(tooltip);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 t(z30.a aVar) {
        aVar.invoke();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 u(BabyClubJoinState babyClubJoinState, boolean z11, z30.a aVar, z30.a aVar2) {
        int i11 = a.f12664a[babyClubJoinState.getStep().ordinal()];
        if ((i11 == 1 || i11 == 2) && z11) {
            aVar.invoke();
        } else {
            aVar2.invoke();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 v(BabyClubJoinState babyClubJoinState, String str, String str2, z30.l lVar, z30.a aVar, final a1 a1Var, z30.a aVar2, z30.a aVar3, z30.a aVar4, final InterfaceC3848i2 interfaceC3848i2, final InterfaceC3848i2 interfaceC3848i22, final InterfaceC3848i2 interfaceC3848i23, o4.m mVar, z30.a aVar5, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        o4.m modifier = mVar;
        kotlin.jvm.internal.s.i(modifier, "modifier");
        if ((i11 & 6) == 0) {
            i12 = i11 | (interfaceC3901q.X(modifier) ? 4 : 2);
        } else {
            i12 = i11;
        }
        if (interfaceC3901q.q((i12 & 131) != 130, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(64848001, i12, -1, "nl.kruidvat.customer.app.ui.babyclub.join.BabyClubJoinSheet.<anonymous> (BabyClubJoinSheet.kt:87)");
            }
            switch (a.f12664a[babyClubJoinState.getStep().ordinal()]) {
                case 1:
                    interfaceC3901q.Y(-845983800);
                    d.g(mVar, s5.d.c(2131165483, interfaceC3901q, 6), s5.f.b(nl.kruidvat.voordeelkaart.R.string.baby_club_welcome_title_box, interfaceC3901q, 6), s5.f.b(nl.kruidvat.voordeelkaart.R.string.baby_club_welcome_content_box, interfaceC3901q, 6), true, aVar4, interfaceC3901q, (i12 & 14) | 24576 | (z4.c.f91912g << 3), 0);
                    interfaceC3901q.R();
                    break;
                case 2:
                    interfaceC3901q.Y(-845419104);
                    d.g(modifier, s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.ic_baby_added, interfaceC3901q, 6), s5.f.b(nl.kruidvat.voordeelkaart.R.string.baby_club_welcome_title_no_box, interfaceC3901q, 6), s5.f.b(nl.kruidvat.voordeelkaart.R.string.baby_club_welcome_content_no_box, interfaceC3901q, 6), false, aVar4, interfaceC3901q, (i12 & 14) | 24576 | (z4.c.f91912g << 3), 0);
                    interfaceC3901q.R();
                    break;
                case 3:
                    interfaceC3901q.Y(-848331461);
                    final Context context = (Context) interfaceC3901q.Q(AndroidCompositionLocals_androidKt.d());
                    ab0.a dateError = babyClubJoinState.getDateError();
                    boolean isValidBirthDate = babyClubJoinState.getIsValidBirthDate();
                    boolean hasChildren = babyClubJoinState.getHasChildren();
                    if (nl.kruidvat.customer.utils.g0.a()) {
                        modifier = x3.f(modifier, 0.0f, 1, null);
                    }
                    boolean zG = interfaceC3901q.G(a1Var) | interfaceC3901q.G(context);
                    Object objE = interfaceC3901q.E();
                    if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                        objE = new z30.a() { // from class: cb0.w
                            @Override // z30.a
                            public final Object invoke() {
                                return i0.w(a1Var, context);
                            }
                        };
                        interfaceC3901q.w(objE);
                    }
                    z30.a aVar6 = (z30.a) objE;
                    Object objE2 = interfaceC3901q.E();
                    if (objE2 == InterfaceC3901q.INSTANCE.a()) {
                        objE2 = new z30.a() { // from class: cb0.x
                            @Override // z30.a
                            public final Object invoke() {
                                return i0.x(interfaceC3848i2, interfaceC3848i22);
                            }
                        };
                        interfaceC3901q.w(objE2);
                    }
                    j.f(modifier, str, str2, hasChildren, null, dateError, isValidBirthDate, lVar, aVar, aVar6, (z30.a) objE2, interfaceC3901q, 0, 6, 16);
                    interfaceC3901q.R();
                    break;
                case 4:
                case 5:
                    interfaceC3901q.Y(-846957541);
                    String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.baby_club_pregnancy_screen_title, interfaceC3901q, 6);
                    if (nl.kruidvat.customer.utils.g0.a()) {
                        modifier = x3.f(modifier, 0.0f, 1, null);
                    }
                    Object objE3 = interfaceC3901q.E();
                    if (objE3 == InterfaceC3901q.INSTANCE.a()) {
                        objE3 = new z30.l() { // from class: cb0.y
                            @Override // z30.l
                            public final Object invoke(Object obj) {
                                return i0.y(interfaceC3848i2, interfaceC3848i23, (Tooltip) obj);
                            }
                        };
                        interfaceC3901q.w(objE3);
                    }
                    r.h(modifier, strB, a1Var, (z30.l) objE3, aVar2, interfaceC3901q, 3072, 0);
                    interfaceC3901q.R();
                    break;
                case 6:
                    interfaceC3901q.Y(-846329047);
                    u.b(modifier, a1Var, aVar2, aVar3, interfaceC3901q, i12 & 14, 0);
                    interfaceC3901q.R();
                    break;
                default:
                    interfaceC3901q.Y(-2105575774);
                    interfaceC3901q.R();
                    throw new NoWhenBranchMatchedException();
            }
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 w(a1 a1Var, Context context) {
        String strD = KVApp.INSTANCE.get().D(nl.kruidvat.customer.app.core.b.c(), aa0.a.BabyClubTermsAndConditions);
        if (strD != null) {
            nl.kruidvat.customer.app.core.c.y(a1Var.p(), context, strD, null, false, 12, null);
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 x(InterfaceC3848i2 interfaceC3848i2, InterfaceC3848i2 interfaceC3848i22) {
        interfaceC3848i2.setValue(Boolean.TRUE);
        interfaceC3848i22.setValue("birthDate");
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 y(InterfaceC3848i2 interfaceC3848i2, InterfaceC3848i2 interfaceC3848i22, Tooltip it) {
        kotlin.jvm.internal.s.i(it, "it");
        s(interfaceC3848i22, it);
        interfaceC3848i2.setValue(Boolean.TRUE);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean z(EnumC3523u7 it) {
        kotlin.jvm.internal.s.i(it, "it");
        return it != EnumC3523u7.PartiallyExpanded;
    }
}
