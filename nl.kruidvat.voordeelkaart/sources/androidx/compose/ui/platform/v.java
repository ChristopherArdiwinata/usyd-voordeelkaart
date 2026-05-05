package androidx.compose.ui.platform;

import android.content.res.Resources;
import com.adyen.threeds2.R;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import u5.AccessibilityAction;
import u5.ProgressBarRangeInfo;

/* JADX INFO: compiled from: AndroidComposeViewAccessibilityDelegateCompat.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\u001a)\u0010\u0004\u001a\u0004\u0018\u00010\u0000*\u00020\u00002\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001H\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a5\u0010\u000f\u001a\u00020\u000e2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001f\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0016\u0010\u0017\u001a!\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0019\u0010\u001a\u001a!\u0010\u001b\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001b\u0010\u001a\u001a\u0017\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u0013\u0010\u001e\u001a\u00020\u0002*\u00020\u0011H\u0002¢\u0006\u0004\b\u001e\u0010\u001d\u001a\u001b\u0010!\u001a\u00020\u0002*\u00020\u00112\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"\u001a\u0013\u0010#\u001a\u00020\u0002*\u00020\u0011H\u0002¢\u0006\u0004\b#\u0010\u001d\u001a!\u0010'\u001a\u00020\u0002*\u0006\u0012\u0002\b\u00030$2\b\u0010&\u001a\u0004\u0018\u00010%H\u0002¢\u0006\u0004\b'\u0010(\"\u0018\u0010*\u001a\u00020\u0002*\u00020\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b)\u0010\u001d¨\u0006+"}, d2 = {"Ln5/j0;", "Lkotlin/Function1;", "", "selector", "p", "(Ln5/j0;Lz30/l;)Ln5/j0;", "Lf2/q;", "Lu5/z;", "currentSemanticsNodes", "Lf2/h0;", "outputBeforeMap", "outputAfterMap", "Landroid/content/res/Resources;", "resources", "Ll30/j0;", "w", "(Lf2/q;Lf2/h0;Lf2/h0;Landroid/content/res/Resources;)V", "Lu5/x;", "node", "u", "(Lu5/x;Landroid/content/res/Resources;)Z", "Lx5/e;", "s", "(Lu5/x;)Lx5/e;", "", "r", "(Lu5/x;Landroid/content/res/Resources;)Ljava/lang/String;", "m", "q", "(Lu5/x;)Z", "n", "Lu5/q;", "oldConfig", "v", "(Lu5/x;Lu5/q;)Z", "o", "Lu5/a;", "", "other", "l", "(Lu5/a;Ljava/lang/Object;)Z", "t", "isRtl", "ui"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class v {

    /* JADX INFO: compiled from: AndroidComposeViewAccessibilityDelegateCompat.android.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f4957a;

        static {
            int[] iArr = new int[w5.a.values().length];
            try {
                iArr[w5.a.On.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[w5.a.Off.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[w5.a.Indeterminate.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f4957a = iArr;
        }
    }

    /* JADX INFO: compiled from: AndroidComposeViewAccessibilityDelegateCompat.android.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ln5/j0;", "it", "", "a", "(Ln5/j0;)Ljava/lang/Boolean;"}, k = 3, mv = {2, 0, 0})
    static final class b extends kotlin.jvm.internal.u implements z30.l<n5.j0, Boolean> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f4958b = new b();

        b() {
            super(1);
        }

        /* JADX WARN: Removed duplicated region for block: B:9:0x001a  */
        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Boolean invoke(n5.j0 r3) {
            /*
                r2 = this;
                u5.q r3 = r3.i()
                if (r3 == 0) goto L1a
                boolean r0 = r3.getIsMergingSemanticsOfDescendants()
                r1 = 1
                if (r0 != r1) goto L1a
                u5.d0 r0 = u5.d0.f75112a
                u5.h0 r0 = r0.g()
                boolean r3 = r3.d(r0)
                if (r3 == 0) goto L1a
                goto L1b
            L1a:
                r1 = 0
            L1b:
                java.lang.Boolean r3 = java.lang.Boolean.valueOf(r1)
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.v.b.invoke(n5.j0):java.lang.Boolean");
        }
    }

    /* JADX INFO: compiled from: AndroidComposeViewAccessibilityDelegateCompat.android.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lu5/x;", "it", "", "a", "(Lu5/x;)Ljava/lang/Boolean;"}, k = 3, mv = {2, 0, 0})
    static final class c extends kotlin.jvm.internal.u implements z30.l<u5.x, Boolean> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ f2.q<u5.z> f4959b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(f2.q<u5.z> qVar) {
            super(1);
            this.f4959b = qVar;
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(u5.x xVar) {
            return Boolean.valueOf(this.f4959b.a(xVar.getId()));
        }
    }

    /* JADX INFO: compiled from: AndroidComposeViewAccessibilityDelegateCompat.android.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lu5/x;", "it", "", "a", "(Lu5/x;)Ljava/lang/Boolean;"}, k = 3, mv = {2, 0, 0})
    static final class d extends kotlin.jvm.internal.u implements z30.l<u5.x, Boolean> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Resources f4960b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(Resources resources) {
            super(1);
            this.f4960b = resources;
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(u5.x xVar) {
            return Boolean.valueOf(v.u(xVar, this.f4960b));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean l(AccessibilityAction<?> accessibilityAction, Object obj) {
        if (accessibilityAction == obj) {
            return true;
        }
        if (!(obj instanceof AccessibilityAction)) {
            return false;
        }
        AccessibilityAction accessibilityAction2 = (AccessibilityAction) obj;
        if (!kotlin.jvm.internal.s.e(accessibilityAction.getLabel(), accessibilityAction2.getLabel())) {
            return false;
        }
        if (accessibilityAction.a() != null || accessibilityAction2.a() == null) {
            return accessibilityAction.a() == null || accessibilityAction2.a() != null;
        }
        return false;
    }

    private static final String m(u5.x xVar, Resources resources) {
        u5.q qVarP = xVar.b().p();
        u5.d0 d0Var = u5.d0.f75112a;
        Collection collection = (Collection) u5.r.a(qVarP, d0Var.d());
        if (collection != null && !collection.isEmpty()) {
            return null;
        }
        Collection collection2 = (Collection) u5.r.a(qVarP, d0Var.K());
        if (collection2 != null && !collection2.isEmpty()) {
            return null;
        }
        CharSequence charSequence = (CharSequence) u5.r.a(qVarP, d0Var.g());
        if (charSequence == null || charSequence.length() == 0) {
            return resources.getString(o4.p.f56127n);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean n(u5.x xVar) {
        return !xVar.p().d(u5.d0.f75112a.f());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean o(u5.x xVar) {
        u5.q unmergedConfig = xVar.getUnmergedConfig();
        u5.d0 d0Var = u5.d0.f75112a;
        if (unmergedConfig.d(d0Var.g()) && !kotlin.jvm.internal.s.e(u5.r.a(xVar.getUnmergedConfig(), d0Var.j()), Boolean.TRUE)) {
            return true;
        }
        n5.j0 j0VarP = p(xVar.getLayoutNode(), b.f4958b);
        if (j0VarP != null) {
            u5.q qVarI = j0VarP.i();
            if (!(qVarI != null ? kotlin.jvm.internal.s.e(u5.r.a(qVarI, d0Var.j()), Boolean.TRUE) : false)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n5.j0 p(n5.j0 j0Var, z30.l<? super n5.j0, Boolean> lVar) {
        for (n5.j0 j0VarC0 = j0Var.C0(); j0VarC0 != null; j0VarC0 = j0VarC0.C0()) {
            if (lVar.invoke(j0VarC0).booleanValue()) {
                return j0VarC0;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean q(u5.x xVar) {
        u5.q unmergedConfig = xVar.getUnmergedConfig();
        u5.d0 d0Var = u5.d0.f75112a;
        w5.a aVar = (w5.a) u5.r.a(unmergedConfig, d0Var.N());
        u5.l lVar = (u5.l) u5.r.a(xVar.getUnmergedConfig(), d0Var.E());
        boolean z11 = aVar != null;
        if (((Boolean) u5.r.a(xVar.getUnmergedConfig(), d0Var.G())) != null) {
            if (!(lVar != null ? u5.l.m(lVar.getValue(), u5.l.INSTANCE.h()) : false)) {
                return true;
            }
        }
        return z11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String r(u5.x xVar, Resources resources) {
        u5.q unmergedConfig = xVar.getUnmergedConfig();
        u5.d0 d0Var = u5.d0.f75112a;
        Object objA = u5.r.a(unmergedConfig, d0Var.I());
        w5.a aVar = (w5.a) u5.r.a(xVar.getUnmergedConfig(), d0Var.N());
        u5.l lVar = (u5.l) u5.r.a(xVar.getUnmergedConfig(), d0Var.E());
        if (aVar != null) {
            int i11 = a.f4957a[aVar.ordinal()];
            if (i11 == 1) {
                if ((lVar == null ? false : u5.l.m(lVar.getValue(), u5.l.INSTANCE.g())) && objA == null) {
                    objA = resources.getString(o4.p.f56129p);
                }
            } else if (i11 == 2) {
                if ((lVar == null ? false : u5.l.m(lVar.getValue(), u5.l.INSTANCE.g())) && objA == null) {
                    objA = resources.getString(o4.p.f56128o);
                }
            } else {
                if (i11 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                if (objA == null) {
                    objA = resources.getString(o4.p.f56121h);
                }
            }
        }
        Boolean bool = (Boolean) u5.r.a(xVar.getUnmergedConfig(), d0Var.G());
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            if (!(lVar == null ? false : u5.l.m(lVar.getValue(), u5.l.INSTANCE.h())) && objA == null) {
                objA = zBooleanValue ? resources.getString(o4.p.f56126m) : resources.getString(o4.p.f56123j);
            }
        }
        ProgressBarRangeInfo progressBarRangeInfo = (ProgressBarRangeInfo) u5.r.a(xVar.getUnmergedConfig(), d0Var.D());
        if (progressBarRangeInfo != null) {
            if (progressBarRangeInfo != ProgressBarRangeInfo.INSTANCE.a()) {
                if (objA == null) {
                    f40.c<Float> cVarC = progressBarRangeInfo.c();
                    float current = ((cVarC.d().floatValue() - cVarC.getStart().floatValue()) > 0.0f ? 1 : ((cVarC.d().floatValue() - cVarC.getStart().floatValue()) == 0.0f ? 0 : -1)) == 0 ? 0.0f : (progressBarRangeInfo.getCurrent() - cVarC.getStart().floatValue()) / (cVarC.d().floatValue() - cVarC.getStart().floatValue());
                    if (current < 0.0f) {
                        current = 0.0f;
                    }
                    if (current > 1.0f) {
                        current = 1.0f;
                    }
                    if (!(current == 0.0f)) {
                        iN = (current == 1.0f ? 1 : 0) != 0 ? 100 : f40.k.n(Math.round(current * 100), 1, 99);
                    }
                    objA = resources.getString(o4.p.f56132s, Integer.valueOf(iN));
                }
            } else if (objA == null) {
                objA = resources.getString(o4.p.f56120g);
            }
        }
        if (xVar.getUnmergedConfig().d(d0Var.g())) {
            objA = m(xVar, resources);
        }
        return (String) objA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final x5.e s(u5.x xVar) {
        u5.q unmergedConfig = xVar.getUnmergedConfig();
        u5.d0 d0Var = u5.d0.f75112a;
        x5.e eVar = (x5.e) u5.r.a(unmergedConfig, d0Var.g());
        List list = (List) u5.r.a(xVar.getUnmergedConfig(), d0Var.K());
        return eVar == null ? list != null ? (x5.e) kotlin.collections.u.u0(list) : null : eVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean t(u5.x xVar) {
        return xVar.r().getLayoutDirection() == l6.u.Rtl;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean u(u5.x xVar, Resources resources) {
        List list = (List) u5.r.a(xVar.getUnmergedConfig(), u5.d0.f75112a.d());
        return !u5.c0.c(xVar) && (xVar.getUnmergedConfig().getIsMergingSemanticsOfDescendants() || (xVar.C() && ((list != null ? (String) kotlin.collections.u.u0(list) : null) != null || s(xVar) != null || r(xVar, resources) != null || q(xVar))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean v(u5.x xVar, u5.q qVar) {
        Iterator<Map.Entry<? extends u5.h0<?>, ? extends Object>> it = qVar.iterator();
        while (it.hasNext()) {
            if (!xVar.p().d(it.next().getKey())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void w(f2.q<u5.z> qVar, f2.h0 h0Var, f2.h0 h0Var2, Resources resources) {
        h0Var.i();
        h0Var2.i();
        u5.z zVarB = qVar.b(-1);
        u5.x semanticsNode = zVarB != null ? zVarB.getSemanticsNode() : null;
        kotlin.jvm.internal.s.f(semanticsNode);
        List<u5.x> listF = u5.m0.f(semanticsNode, new c(qVar), new d(resources), kotlin.collections.u.e(semanticsNode));
        int iP = kotlin.collections.u.p(listF);
        int i11 = 1;
        if (1 > iP) {
            return;
        }
        while (true) {
            int id2 = listF.get(i11 - 1).getId();
            int id3 = listF.get(i11).getId();
            h0Var.r(id2, id3);
            h0Var2.r(id3, id2);
            if (i11 == iP) {
                return;
            } else {
                i11++;
            }
        }
    }
}
