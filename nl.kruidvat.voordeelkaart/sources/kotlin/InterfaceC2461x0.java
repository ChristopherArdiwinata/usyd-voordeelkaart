package kotlin;

import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.Map;
import kotlin.AbstractC2444s1;
import kotlin.Metadata;
import kotlin.collections.r0;
import l30.j0;
import n5.s0;
import z30.l;

/* JADX INFO: renamed from: l5.x0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MeasureScope.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001JI\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00020\u00052\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0016¢\u0006\u0004\b\r\u0010\u000eJa\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00020\u00052\u0016\b\u0002\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\n\u0018\u00010\b2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0013À\u0006\u0003"}, d2 = {"Ll5/x0;", "Ll5/w;", "", OTUXParamsKeys.OT_UX_WIDTH, OTUXParamsKeys.OT_UX_HEIGHT, "", "Ll5/a;", "alignmentLines", "Lkotlin/Function1;", "Ll5/s1$a;", "Ll30/j0;", "placementBlock", "Ll5/w0;", "R0", "(IILjava/util/Map;Lz30/l;)Ll5/w0;", "Ll5/c2;", "rulers", "y0", "(IILjava/util/Map;Lz30/l;Lz30/l;)Ll5/w0;", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface InterfaceC2461x0 extends InterfaceC2457w {

    /* JADX INFO: renamed from: l5.x0$a */
    /* JADX INFO: compiled from: MeasureScope.kt */
    @Metadata(d1 = {"\u00001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\u001a\u0010\n\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001a\u0010\f\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\u000b\u0010\tR&\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00050\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R(\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00138\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"l5/x0$a", "Ll5/w0;", "Ll30/j0;", "m", "()V", "", "a", "I", "c", "()I", OTUXParamsKeys.OT_UX_WIDTH, "b", OTUXParamsKeys.OT_UX_HEIGHT, "", "Ll5/a;", "Ljava/util/Map;", "l", "()Ljava/util/Map;", "alignmentLines", "Lkotlin/Function1;", "Ll5/c2;", "d", "Lz30/l;", "n", "()Lz30/l;", "rulers", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements InterfaceC2458w0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final int width;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final int height;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final Map<AbstractC2370a, Integer> alignmentLines;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private final l<InterfaceC2381c2, j0> rulers;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f46164e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ InterfaceC2461x0 f46165f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ l<AbstractC2444s1.a, j0> f46166g;

        /* JADX WARN: Multi-variable type inference failed */
        a(int i11, int i12, Map<AbstractC2370a, Integer> map, l<? super InterfaceC2381c2, j0> lVar, InterfaceC2461x0 interfaceC2461x0, l<? super AbstractC2444s1.a, j0> lVar2) {
            this.f46164e = i11;
            this.f46165f = interfaceC2461x0;
            this.f46166g = lVar2;
            this.width = i11;
            this.height = i12;
            this.alignmentLines = map;
            this.rulers = lVar;
        }

        @Override // kotlin.InterfaceC2458w0
        /* JADX INFO: renamed from: b, reason: from getter */
        public int getF51352b() {
            return this.height;
        }

        @Override // kotlin.InterfaceC2458w0
        /* JADX INFO: renamed from: c, reason: from getter */
        public int getF51351a() {
            return this.width;
        }

        @Override // kotlin.InterfaceC2458w0
        public Map<AbstractC2370a, Integer> l() {
            return this.alignmentLines;
        }

        @Override // kotlin.InterfaceC2458w0
        public void m() {
            InterfaceC2461x0 interfaceC2461x0 = this.f46165f;
            if (interfaceC2461x0 instanceof s0) {
                this.f46166g.invoke(((s0) interfaceC2461x0).getPlacementScope());
            } else {
                this.f46166g.invoke(new C2397g2(this.f46164e, this.f46165f.getLayoutDirection(), this.f46165f.getDensity(), this.f46165f.getFontScale()));
            }
        }

        @Override // kotlin.InterfaceC2458w0
        public l<InterfaceC2381c2, j0> n() {
            return this.rulers;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ InterfaceC2458w0 U1(InterfaceC2461x0 interfaceC2461x0, int i11, int i12, Map map, l lVar, int i13, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: layout");
        }
        if ((i13 & 4) != 0) {
            map = r0.i();
        }
        return interfaceC2461x0.R0(i11, i12, map, lVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ InterfaceC2458w0 b1(InterfaceC2461x0 interfaceC2461x0, int i11, int i12, Map map, l lVar, l lVar2, int i13, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: layout");
        }
        if ((i13 & 4) != 0) {
            map = r0.i();
        }
        Map map2 = map;
        if ((i13 & 8) != 0) {
            lVar = null;
        }
        return interfaceC2461x0.y0(i11, i12, map2, lVar, lVar2);
    }

    default InterfaceC2458w0 R0(int width, int height, Map<AbstractC2370a, Integer> alignmentLines, l<? super AbstractC2444s1.a, j0> placementBlock) {
        return y0(width, height, alignmentLines, null, placementBlock);
    }

    default InterfaceC2458w0 y0(int width, int height, Map<AbstractC2370a, Integer> alignmentLines, l<? super InterfaceC2381c2, j0> rulers, l<? super AbstractC2444s1.a, j0> placementBlock) {
        if (!((width & (-16777216)) == 0 && ((-16777216) & height) == 0)) {
            k5.a.c("Size(" + width + " x " + height + ") is out of range. Each dimension must be between 0 and 16777215.");
        }
        return new a(width, height, alignmentLines, rulers, this, placementBlock);
    }
}
