package o5;

import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.adyen.threeds2.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.u;
import u4.e;
import u5.CollectionInfo;
import u5.d0;
import u5.q;
import u5.r;
import u5.x;

/* JADX INFO: compiled from: CollectionInfo.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001f\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0007\u0010\u0006\u001a\u0013\u0010\t\u001a\u00020\b*\u00020\u0000H\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u001d\u0010\r\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00000\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000e\u001a\u001b\u0010\u0012\u001a\n \u0011*\u0004\u0018\u00010\u00100\u0010*\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001a#\u0010\u0017\u001a\n \u0011*\u0004\u0018\u00010\u00160\u0016*\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0017\u0010\u0018\"\u0018\u0010\u001b\u001a\u00020\b*\u00020\u000f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lu5/x;", "node", "Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat;", "info", "Ll30/j0;", "d", "(Lu5/x;Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat;)V", "e", "", "b", "(Lu5/x;)Z", "", "items", "a", "(Ljava/util/List;)Z", "Lu5/d;", "Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat$e;", "kotlin.jvm.PlatformType", "f", "(Lu5/d;)Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat$e;", "Lu5/e;", "itemNode", "Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat$f;", "g", "(Lu5/e;Lu5/x;)Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat$f;", "c", "(Lu5/d;)Z", "isLazyCollection", "ui"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a {

    /* JADX INFO: renamed from: o5.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CollectionInfo.android.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/Boolean;"}, k = 3, mv = {2, 0, 0})
    static final class C0872a extends u implements z30.a<Boolean> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final C0872a f56228b = new C0872a();

        C0872a() {
            super(0);
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke() {
            return Boolean.FALSE;
        }
    }

    /* JADX INFO: compiled from: CollectionInfo.android.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/Boolean;"}, k = 3, mv = {2, 0, 0})
    static final class b extends u implements z30.a<Boolean> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f56229b = new b();

        b() {
            super(0);
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke() {
            return Boolean.FALSE;
        }
    }

    private static final boolean a(List<x> list) {
        List listN;
        long packedValue;
        if (list.size() < 2) {
            return true;
        }
        if (list.size() <= 1) {
            listN = kotlin.collections.u.n();
        } else {
            ArrayList arrayList = new ArrayList();
            x xVar = list.get(0);
            int iP = kotlin.collections.u.p(list);
            int i11 = 0;
            while (i11 < iP) {
                i11++;
                x xVar2 = list.get(i11);
                x xVar3 = xVar2;
                x xVar4 = xVar;
                arrayList.add(e.d(e.e((((long) Float.floatToRawIntBits(Math.abs(Float.intBitsToFloat((int) (xVar4.k().g() >> 32)) - Float.intBitsToFloat((int) (xVar3.k().g() >> 32))))) << 32) | (((long) Float.floatToRawIntBits(Math.abs(Float.intBitsToFloat((int) (xVar4.k().g() & 4294967295L)) - Float.intBitsToFloat((int) (xVar3.k().g() & 4294967295L))))) & 4294967295L))));
                xVar = xVar2;
            }
            listN = arrayList;
        }
        if (listN.size() == 1) {
            packedValue = ((e) kotlin.collections.u.s0(listN)).getPackedValue();
        } else {
            if (listN.isEmpty()) {
                n6.b.g("Empty collection can't be reduced.");
            }
            Object objS0 = kotlin.collections.u.s0(listN);
            int iP2 = kotlin.collections.u.p(listN);
            if (1 <= iP2) {
                int i12 = 1;
                while (true) {
                    objS0 = e.d(e.q(((e) objS0).getPackedValue(), ((e) listN.get(i12)).getPackedValue()));
                    if (i12 == iP2) {
                        break;
                    }
                    i12++;
                }
            }
            packedValue = ((e) objS0).getPackedValue();
        }
        return Float.intBitsToFloat((int) (4294967295L & packedValue)) < Float.intBitsToFloat((int) (packedValue >> 32));
    }

    public static final boolean b(x xVar) {
        q qVarP = xVar.p();
        d0 d0Var = d0.f75112a;
        return (r.a(qVarP, d0Var.a()) == null && r.a(xVar.p(), d0Var.F()) == null) ? false : true;
    }

    private static final boolean c(CollectionInfo collectionInfo) {
        return collectionInfo.getRowCount() < 0 || collectionInfo.getColumnCount() < 0;
    }

    public static final void d(x xVar, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        q qVarP = xVar.p();
        d0 d0Var = d0.f75112a;
        CollectionInfo collectionInfo = (CollectionInfo) r.a(qVarP, d0Var.a());
        if (collectionInfo != null) {
            accessibilityNodeInfoCompat.v0(f(collectionInfo));
            return;
        }
        ArrayList arrayList = new ArrayList();
        if (r.a(xVar.p(), d0Var.F()) != null) {
            List<x> listV = xVar.v();
            int size = listV.size();
            for (int i11 = 0; i11 < size; i11++) {
                x xVar2 = listV.get(i11);
                if (xVar2.p().d(d0.f75112a.G())) {
                    arrayList.add(xVar2);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        boolean zA = a(arrayList);
        accessibilityNodeInfoCompat.v0(AccessibilityNodeInfoCompat.e.a(zA ? 1 : arrayList.size(), zA ? arrayList.size() : 1, false, 0));
    }

    public static final void e(x xVar, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        q qVarP = xVar.p();
        d0 d0Var = d0.f75112a;
        u5.e eVar = (u5.e) r.a(qVarP, d0Var.b());
        if (eVar != null) {
            accessibilityNodeInfoCompat.w0(g(eVar, xVar));
        }
        x xVarT = xVar.t();
        if (xVarT == null || r.a(xVarT.p(), d0Var.F()) == null) {
            return;
        }
        CollectionInfo collectionInfo = (CollectionInfo) r.a(xVarT.p(), d0Var.a());
        if ((collectionInfo == null || !c(collectionInfo)) && xVar.p().d(d0Var.G())) {
            ArrayList arrayList = new ArrayList();
            List<x> listV = xVarT.v();
            int size = listV.size();
            int i11 = 0;
            for (int i12 = 0; i12 < size; i12++) {
                x xVar2 = listV.get(i12);
                if (xVar2.p().d(d0.f75112a.G())) {
                    arrayList.add(xVar2);
                    if (xVar2.getLayoutNode().D0() < xVar.getLayoutNode().D0()) {
                        i11++;
                    }
                }
            }
            if (arrayList.isEmpty()) {
                return;
            }
            boolean zA = a(arrayList);
            AccessibilityNodeInfoCompat.f fVarA = AccessibilityNodeInfoCompat.f.a(zA ? 0 : i11, 1, zA ? i11 : 0, 1, false, ((Boolean) xVar.p().l(d0.f75112a.G(), C0872a.f56228b)).booleanValue());
            if (fVarA != null) {
                accessibilityNodeInfoCompat.w0(fVarA);
            }
        }
    }

    private static final AccessibilityNodeInfoCompat.e f(CollectionInfo collectionInfo) {
        return AccessibilityNodeInfoCompat.e.a(collectionInfo.getRowCount(), collectionInfo.getColumnCount(), false, 0);
    }

    private static final AccessibilityNodeInfoCompat.f g(u5.e eVar, x xVar) {
        return AccessibilityNodeInfoCompat.f.a(eVar.getRowIndex(), eVar.getRowSpan(), eVar.getColumnIndex(), eVar.getColumnSpan(), false, ((Boolean) xVar.p().l(d0.f75112a.G(), b.f56229b)).booleanValue());
    }
}
