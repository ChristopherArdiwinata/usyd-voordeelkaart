package n5;

import com.adyen.threeds2.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.InterfaceC2451u0;
import kotlin.InterfaceC2457w;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import n5.j0;

/* JADX INFO: compiled from: MeasureScopeWithLayoutNode.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a#\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0013\u0010\b\u001a\u00020\u0007*\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Ll5/w;", "scope", "", "Ll5/u0;", "a", "(Ll5/w;)Ljava/util/List;", "Ln5/j0;", "", "b", "(Ln5/j0;)Z", "ui"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class y0 {

    /* JADX INFO: compiled from: MeasureScopeWithLayoutNode.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f51458a;

        static {
            int[] iArr = new int[j0.e.values().length];
            try {
                iArr[j0.e.LookaheadMeasuring.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[j0.e.LookaheadLayingOut.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[j0.e.Measuring.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[j0.e.LayingOut.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[j0.e.Idle.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f51458a = iArr;
        }
    }

    public static final List<List<InterfaceC2451u0>> a(InterfaceC2457w interfaceC2457w) {
        kotlin.jvm.internal.s.g(interfaceC2457w, "null cannot be cast to non-null type androidx.compose.ui.node.MeasureScopeWithLayoutNode");
        j0 layoutNode = ((x0) interfaceC2457w).getLayoutNode();
        boolean zB = b(layoutNode);
        List<j0> listV = layoutNode.V();
        ArrayList arrayList = new ArrayList(listV.size());
        int size = listV.size();
        for (int i11 = 0; i11 < size; i11++) {
            j0 j0Var = listV.get(i11);
            arrayList.add(zB ? j0Var.P() : j0Var.Q());
        }
        return arrayList;
    }

    private static final boolean b(j0 j0Var) {
        int i11 = a.f51458a[j0Var.j0().ordinal()];
        if (i11 == 1 || i11 == 2) {
            return true;
        }
        if (i11 == 3 || i11 == 4) {
            return false;
        }
        if (i11 != 5) {
            throw new NoWhenBranchMatchedException();
        }
        j0 j0VarC0 = j0Var.C0();
        if (j0VarC0 != null) {
            return b(j0VarC0);
        }
        throw new IllegalArgumentException("no parent for idle node");
    }
}
