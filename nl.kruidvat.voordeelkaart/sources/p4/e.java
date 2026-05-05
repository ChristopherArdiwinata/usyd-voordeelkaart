package p4;

import android.graphics.Rect;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewStructure;
import android.view.autofill.AutofillId;
import android.view.autofill.AutofillValue;
import com.adyen.threeds2.R;
import f2.b1;
import f2.k0;
import f2.q0;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import l30.j0;
import t4.m0;
import u5.AccessibilityAction;

/* JADX INFO: compiled from: AndroidAutofillManager.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B/\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0016\u001a\u00020\u00102\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010 \u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!J\u001b\u0010%\u001a\u00020\u00102\f\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\"¢\u0006\u0004\b%\u0010&J\u0017\u0010'\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u0018H\u0000¢\u0006\u0004\b'\u0010(J\u0017\u0010)\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u0018H\u0000¢\u0006\u0004\b)\u0010(J\u001f\u0010,\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010+\u001a\u00020*H\u0000¢\u0006\u0004\b,\u0010-J\u0017\u0010.\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u0018H\u0000¢\u0006\u0004\b.\u0010(J\u0017\u0010/\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u0018H\u0000¢\u0006\u0004\b/\u0010(J\u000f\u00100\u001a\u00020\u0010H\u0000¢\u0006\u0004\b0\u0010\u0012R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u00106R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u0010;R\u0016\u0010>\u001a\u00020<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010=R\u0016\u0010A\u001a\u00020?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010@R\u0016\u0010D\u001a\u00020B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010CR\u0016\u0010G\u001a\u00020E8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010F¨\u0006H"}, d2 = {"Lp4/e;", "Lp4/q;", "Lu5/u;", "Lt4/n;", "Lp4/b0;", "platformAutofillManager", "Lu5/b0;", "semanticsOwner", "Landroid/view/View;", "view", "Lv5/c;", "rectManager", "", "packageName", "<init>", "(Lp4/b0;Lu5/b0;Landroid/view/View;Lv5/c;Ljava/lang/String;)V", "Ll30/j0;", "b", "()V", "Lt4/m0;", "previous", "current", "m", "(Lt4/m0;Lt4/m0;)V", "Lu5/s;", "semanticsInfo", "Lu5/q;", "previousSemanticsConfiguration", "a", "(Lu5/s;Lu5/q;)V", "Landroid/view/ViewStructure;", "rootViewStructure", "l", "(Landroid/view/ViewStructure;)V", "Landroid/util/SparseArray;", "Landroid/view/autofill/AutofillValue;", "values", "k", "(Landroid/util/SparseArray;)V", "n", "(Lu5/s;)V", "i", "", "previousSemanticsId", "j", "(Lu5/s;I)V", "h", "f", "g", "Lp4/b0;", "e", "()Lp4/b0;", "setPlatformAutofillManager", "(Lp4/b0;)V", "Lu5/b0;", "c", "Landroid/view/View;", "d", "Lv5/c;", "Ljava/lang/String;", "Landroid/graphics/Rect;", "Landroid/graphics/Rect;", "reusableRect", "Landroid/view/autofill/AutofillId;", "Landroid/view/autofill/AutofillId;", "rootAutofillId", "Lf2/k0;", "Lf2/k0;", "currentlyDisplayedIDs", "", "Z", "pendingAutofillCommit", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class e extends q implements u5.u, t4.n {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private b0 platformAutofillManager;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final u5.b0 semanticsOwner;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final View view;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final v5.c rectManager;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final String packageName;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private Rect reusableRect = new Rect();

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private AutofillId rootAutofillId;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private k0 currentlyDisplayedIDs;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private boolean pendingAutofillCommit;

    /* JADX INFO: compiled from: AndroidAutofillManager.android.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f60841a;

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
            f60841a = iArr;
        }
    }

    /* JADX INFO: compiled from: AndroidAutofillManager.android.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "l", "t", "r", "b", "Ll30/j0;", "a", "(IIII)V"}, k = 3, mv = {2, 0, 0})
    static final class b extends kotlin.jvm.internal.u implements z30.r<Integer, Integer, Integer, Integer, j0> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f60843c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(int i11) {
            super(4);
            this.f60843c = i11;
        }

        public final void a(int i11, int i12, int i13, int i14) {
            e.this.getPlatformAutofillManager().e(e.this.view, this.f60843c, new Rect(i11, i12, i13, i14));
        }

        @Override // z30.r
        public /* bridge */ /* synthetic */ j0 f(Integer num, Integer num2, Integer num3, Integer num4) {
            a(num.intValue(), num2.intValue(), num3.intValue(), num4.intValue());
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: AndroidAutofillManager.android.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "left", "top", "right", "bottom", "Ll30/j0;", "a", "(IIII)V"}, k = 3, mv = {2, 0, 0})
    static final class c extends kotlin.jvm.internal.u implements z30.r<Integer, Integer, Integer, Integer, j0> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ u5.s f60845c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(u5.s sVar) {
            super(4);
            this.f60845c = sVar;
        }

        public final void a(int i11, int i12, int i13, int i14) {
            e.this.reusableRect.set(i11, i12, i13, i14);
            e.this.getPlatformAutofillManager().c(e.this.view, this.f60845c.getSemanticsId(), e.this.reusableRect);
        }

        @Override // z30.r
        public /* bridge */ /* synthetic */ j0 f(Integer num, Integer num2, Integer num3, Integer num4) {
            a(num.intValue(), num2.intValue(), num3.intValue(), num4.intValue());
            return j0.f45804a;
        }
    }

    public e(b0 b0Var, u5.b0 b0Var2, View view, v5.c cVar, String str) {
        this.platformAutofillManager = b0Var;
        this.semanticsOwner = b0Var2;
        this.view = view;
        this.rectManager = cVar;
        this.packageName = str;
        view.setImportantForAutofill(1);
        q5.b bVarA = q5.e.a(view);
        AutofillId autofillIdA = bVarA != null ? bVarA.a() : null;
        if (autofillIdA == null) {
            k5.a.d("Required value was null.");
            throw new KotlinNothingValueException();
        }
        this.rootAutofillId = autofillIdA;
        this.currentlyDisplayedIDs = new k0(0, 1, null);
    }

    @Override // u5.u
    public void a(u5.s semanticsInfo, u5.q previousSemanticsConfiguration) {
        x5.e eVar;
        x5.e eVar2;
        u5.q qVarI = semanticsInfo.i();
        int semanticsId = semanticsInfo.getSemanticsId();
        String text = (previousSemanticsConfiguration == null || (eVar2 = (x5.e) u5.r.a(previousSemanticsConfiguration, u5.d0.f75112a.p())) == null) ? null : eVar2.getText();
        String text2 = (qVarI == null || (eVar = (x5.e) u5.r.a(qVarI, u5.d0.f75112a.p())) == null) ? null : eVar.getText();
        boolean z11 = false;
        if (text != text2) {
            if (text == null) {
                this.platformAutofillManager.d(this.view, semanticsId, true);
            } else if (text2 == null) {
                this.platformAutofillManager.d(this.view, semanticsId, false);
            } else if (kotlin.jvm.internal.s.e((v) u5.r.a(qVarI, u5.d0.f75112a.c()), v.INSTANCE.a())) {
                this.platformAutofillManager.a(this.view, semanticsId, m.f60850a.b(text2));
            }
        }
        w5.a aVar = previousSemanticsConfiguration != null ? (w5.a) u5.r.a(previousSemanticsConfiguration, u5.d0.f75112a.N()) : null;
        w5.a aVar2 = qVarI != null ? (w5.a) u5.r.a(qVarI, u5.d0.f75112a.N()) : null;
        if (aVar != aVar2) {
            if (aVar == null) {
                this.platformAutofillManager.d(this.view, semanticsId, true);
            } else if (aVar2 == null) {
                this.platformAutofillManager.d(this.view, semanticsId, false);
            } else if (kotlin.jvm.internal.s.e((v) u5.r.a(qVarI, u5.d0.f75112a.c()), v.INSTANCE.b())) {
                int i11 = a.f60841a[aVar2.ordinal()];
                Boolean bool = i11 != 1 ? i11 != 2 ? null : Boolean.FALSE : Boolean.TRUE;
                if (bool != null) {
                    this.platformAutofillManager.a(this.view, semanticsId, m.f60850a.c(bool.booleanValue()));
                }
            }
        }
        z zVar = previousSemanticsConfiguration != null ? (z) u5.r.a(previousSemanticsConfiguration, u5.d0.f75112a.i()) : null;
        z zVar2 = qVarI != null ? (z) u5.r.a(qVarI, u5.d0.f75112a.i()) : null;
        if (!kotlin.jvm.internal.s.e(zVar, zVar2)) {
            if (zVar == null) {
                this.platformAutofillManager.d(this.view, semanticsId, true);
            } else if (zVar2 == null) {
                this.platformAutofillManager.d(this.view, semanticsId, false);
            } else {
                this.platformAutofillManager.a(this.view, semanticsId, ((k) zVar2).getAutofillValue());
            }
        }
        boolean z12 = previousSemanticsConfiguration != null && f.e(previousSemanticsConfiguration);
        if (qVarI != null && f.e(qVarI)) {
            z11 = true;
        }
        if (z12 != z11) {
            if (z11) {
                this.currentlyDisplayedIDs.g(semanticsId);
            } else {
                this.currentlyDisplayedIDs.s(semanticsId);
            }
        }
    }

    @Override // p4.q
    public void b() {
        this.platformAutofillManager.commit();
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final b0 getPlatformAutofillManager() {
        return this.platformAutofillManager;
    }

    public final void f(u5.s semanticsInfo) {
        if (this.currentlyDisplayedIDs.s(semanticsInfo.getSemanticsId())) {
            this.platformAutofillManager.d(this.view, semanticsInfo.getSemanticsId(), false);
        }
    }

    public final void g() {
        if (this.currentlyDisplayedIDs.c() && this.pendingAutofillCommit) {
            this.platformAutofillManager.commit();
            this.pendingAutofillCommit = false;
        }
        if (this.currentlyDisplayedIDs.d()) {
            this.pendingAutofillCommit = true;
        }
    }

    public final void h(u5.s semanticsInfo) {
        if (this.currentlyDisplayedIDs.s(semanticsInfo.getSemanticsId())) {
            this.platformAutofillManager.d(this.view, semanticsInfo.getSemanticsId(), false);
        }
    }

    public final void i(u5.s semanticsInfo) {
        u5.q qVarI = semanticsInfo.i();
        if (qVarI == null || !f.e(qVarI)) {
            return;
        }
        this.currentlyDisplayedIDs.g(semanticsInfo.getSemanticsId());
        this.platformAutofillManager.d(this.view, semanticsInfo.getSemanticsId(), true);
    }

    public final void j(u5.s semanticsInfo, int previousSemanticsId) {
        if (this.currentlyDisplayedIDs.s(previousSemanticsId)) {
            this.platformAutofillManager.d(this.view, previousSemanticsId, false);
        }
        u5.q qVarI = semanticsInfo.i();
        if (qVarI == null || !f.e(qVarI)) {
            return;
        }
        this.currentlyDisplayedIDs.g(semanticsInfo.getSemanticsId());
        this.platformAutofillManager.d(this.view, semanticsInfo.getSemanticsId(), true);
    }

    public final void k(SparseArray<AutofillValue> values) {
        u5.q qVarI;
        z30.l lVar;
        z30.l lVar2;
        int size = values.size();
        for (int i11 = 0; i11 < size; i11++) {
            int iKeyAt = values.keyAt(i11);
            AutofillValue autofillValueA = d.a(values.get(iKeyAt));
            u5.s sVarA = this.semanticsOwner.a(iKeyAt);
            if (sVarA != null && (qVarI = sVarA.i()) != null) {
                u5.p pVar = u5.p.f75213a;
                AccessibilityAction accessibilityAction = (AccessibilityAction) u5.r.a(qVarI, pVar.k());
                if (accessibilityAction != null && (lVar2 = (z30.l) accessibilityAction.a()) != null) {
                }
                AccessibilityAction accessibilityAction2 = (AccessibilityAction) u5.r.a(qVarI, pVar.m());
                if (accessibilityAction2 != null && (lVar = (z30.l) accessibilityAction2.a()) != null) {
                }
            }
        }
    }

    public final void l(ViewStructure rootViewStructure) {
        m mVar = m.f60850a;
        u5.s sVarC = this.semanticsOwner.c();
        d0.a(rootViewStructure, sVarC, this.rootAutofillId, this.packageName, this.rectManager);
        q0 q0VarH = b1.h(sVarC, rootViewStructure);
        while (q0VarH.h()) {
            Object objB = q0VarH.B(q0VarH._size - 1);
            kotlin.jvm.internal.s.g(objB, "null cannot be cast to non-null type android.view.ViewStructure");
            ViewStructure viewStructure = (ViewStructure) objB;
            Object objB2 = q0VarH.B(q0VarH._size - 1);
            kotlin.jvm.internal.s.g(objB2, "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsInfo");
            List<u5.s> listO = ((u5.s) objB2).o();
            int size = listO.size();
            for (int i11 = 0; i11 < size; i11++) {
                u5.s sVar = listO.get(i11);
                if (!sVar.getIsDeactivated() && sVar.d() && sVar.F()) {
                    u5.q qVarI = sVar.i();
                    if (qVarI == null || !f.f(qVarI)) {
                        q0VarH.n(sVar);
                        q0VarH.n(viewStructure);
                    } else {
                        ViewStructure viewStructureH = mVar.h(viewStructure, mVar.a(viewStructure, 1));
                        d0.a(viewStructureH, sVar, this.rootAutofillId, this.packageName, this.rectManager);
                        q0VarH.n(sVar);
                        q0VarH.n(viewStructureH);
                    }
                }
            }
        }
    }

    @Override // t4.n
    public void m(m0 previous, m0 current) {
        u5.s sVarS;
        u5.q qVarI;
        u5.s sVarS2;
        u5.q qVarI2;
        if (previous != null && (sVarS2 = n5.k.s(previous)) != null && (qVarI2 = sVarS2.i()) != null && f.d(qVarI2)) {
            this.platformAutofillManager.b(this.view, sVarS2.getSemanticsId());
        }
        if (current == null || (sVarS = n5.k.s(current)) == null || (qVarI = sVarS.i()) == null || !f.d(qVarI)) {
            return;
        }
        int semanticsId = sVarS.getSemanticsId();
        this.rectManager.getRects().q(semanticsId, new b(semanticsId));
    }

    public final void n(u5.s semanticsInfo) {
        this.rectManager.getRects().q(semanticsInfo.getSemanticsId(), new c(semanticsInfo));
    }
}
