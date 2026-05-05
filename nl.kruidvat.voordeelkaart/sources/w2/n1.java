package w2;

import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.List;
import java.util.Map;
import kotlin.AbstractC2370a;
import kotlin.C3804c0;
import kotlin.EnumC2622y1;
import kotlin.InterfaceC2458w0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;

/* JADX INFO: compiled from: LazyGridState.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a#\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\"\u0014\u0010\t\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"", "initialFirstVisibleItemIndex", "initialFirstVisibleItemScrollOffset", "Lw2/i1;", "g", "(IILz3/q;II)Lw2/i1;", "Lw2/o0;", "a", "Lw2/o0;", "EmptyLazyGridLayoutInfo", "foundation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class n1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final o0 f82355a;

    static {
        a aVar = new a();
        List listN = kotlin.collections.u.n();
        EnumC2622y1 enumC2622y1 = EnumC2622y1.Vertical;
        f82355a = new o0(null, 0, false, 0.0f, aVar, 0.0f, false, f70.p0.a(p30.i.f60821a), l6.g.b(1.0f, 0.0f, 2, null), 0, new z30.l() { // from class: w2.l1
            @Override // z30.l
            public final Object invoke(Object obj) {
                return n1.d(((Integer) obj).intValue());
            }
        }, new z30.l() { // from class: w2.m1
            @Override // z30.l
            public final Object invoke(Object obj) {
                return Integer.valueOf(n1.e(((Integer) obj).intValue()));
            }
        }, listN, 0, 0, 0, false, enumC2622y1, 0, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List d(int i11) {
        return kotlin.collections.u.n();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int e(int i11) {
        return -1;
    }

    public static final i1 g(final int i11, final int i12, InterfaceC3901q interfaceC3901q, int i13, int i14) {
        if ((i14 & 1) != 0) {
            i11 = 0;
        }
        if ((i14 & 2) != 0) {
            i12 = 0;
        }
        if (C3804c0.m()) {
            C3804c0.q(29186956, i13, -1, "androidx.compose.foundation.lazy.grid.rememberLazyGridState (LazyGridState.kt:79)");
        }
        Object[] objArr = new Object[0];
        k4.v<i1, ?> vVarA = i1.INSTANCE.a();
        boolean z11 = true;
        boolean z12 = (((i13 & 14) ^ 6) > 4 && interfaceC3901q.d(i11)) || (i13 & 6) == 4;
        if ((((i13 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) ^ 48) <= 32 || !interfaceC3901q.d(i12)) && (i13 & 48) != 32) {
            z11 = false;
        }
        boolean z13 = z12 | z11;
        Object objE = interfaceC3901q.E();
        if (z13 || objE == InterfaceC3901q.INSTANCE.a()) {
            objE = new z30.a() { // from class: w2.k1
                @Override // z30.a
                public final Object invoke() {
                    return n1.h(i11, i12);
                }
            };
            interfaceC3901q.w(objE);
        }
        i1 i1Var = (i1) k4.d.e(objArr, vVarA, (z30.a) objE, interfaceC3901q, 0);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return i1Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i1 h(int i11, int i12) {
        return new i1(i11, i12);
    }

    /* JADX INFO: compiled from: LazyGridState.kt */
    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\u001a\u0010\n\u001a\u00020\u00058\u0016X\u0096D¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001a\u0010\f\u001a\u00020\u00058\u0016X\u0096D¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\u000b\u0010\tR,\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00050\r8\u0016X\u0096\u0004¢\u0006\u0012\n\u0004\b\b\u0010\u000f\u0012\u0004\b\u0012\u0010\u0004\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, d2 = {"w2/n1$a", "Ll5/w0;", "Ll30/j0;", "m", "()V", "", "a", "I", "c", "()I", OTUXParamsKeys.OT_UX_WIDTH, "b", OTUXParamsKeys.OT_UX_HEIGHT, "", "Ll5/a;", "Ljava/util/Map;", "l", "()Ljava/util/Map;", "getAlignmentLines$annotations", "alignmentLines", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements InterfaceC2458w0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final int width;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final int height;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final Map<AbstractC2370a, Integer> alignmentLines = kotlin.collections.r0.i();

        a() {
        }

        @Override // kotlin.InterfaceC2458w0
        /* JADX INFO: renamed from: b, reason: from getter */
        public int getF46043b() {
            return this.height;
        }

        @Override // kotlin.InterfaceC2458w0
        /* JADX INFO: renamed from: c, reason: from getter */
        public int getF46042a() {
            return this.width;
        }

        @Override // kotlin.InterfaceC2458w0
        public Map<AbstractC2370a, Integer> l() {
            return this.alignmentLines;
        }

        @Override // kotlin.InterfaceC2458w0
        public void m() {
        }
    }
}
