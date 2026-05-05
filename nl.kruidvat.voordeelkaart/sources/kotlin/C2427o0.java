package kotlin;

import com.adyen.threeds2.R;
import kotlin.AbstractC2444s1;
import kotlin.Metadata;
import l6.u;
import m20.a;
import n5.s0;

/* JADX INFO: renamed from: l5.o0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Placeable.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\t\u001a\u00020\u0007*\u00020\u00062\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u0010\u001a\u00020\r8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0014\u001a\u00020\u00118TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0018\u001a\u0004\u0018\u00010\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001b\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001d\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001a¨\u0006\u001e"}, d2 = {"Ll5/o0;", "Ll5/s1$a;", "Ln5/s0;", "within", "<init>", "(Ln5/s0;)V", "Ll5/a2;", "", "defaultValue", "l", "(Ll5/a2;F)F", "b", "Ln5/s0;", "", "s", "()I", "parentWidth", "Ll6/u;", "o", "()Ll6/u;", "parentLayoutDirection", "Ll5/a0;", a.f49006c, "()Ll5/a0;", "coordinates", "getDensity", "()F", "density", "N1", "fontScale", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class C2427o0 extends AbstractC2444s1.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final s0 within;

    public C2427o0(s0 s0Var) {
        this.within = s0Var;
    }

    @Override // kotlin.AbstractC2444s1.a
    public InterfaceC2371a0 D() {
        InterfaceC2371a0 interfaceC2371a0D = this.within.getIsPlacingForAlignment() ? null : this.within.D();
        if (interfaceC2371a0D == null) {
            this.within.getLayoutNode().getLayoutDelegate().H();
        }
        return interfaceC2371a0D;
    }

    @Override // kotlin.AbstractC2444s1.a, l6.m
    /* JADX INFO: renamed from: N1 */
    public float getFontScale() {
        return this.within.getFontScale();
    }

    @Override // kotlin.AbstractC2444s1.a, l6.e
    public float getDensity() {
        return this.within.getDensity();
    }

    @Override // kotlin.AbstractC2444s1.a
    public float l(AbstractC2373a2 abstractC2373a2, float f11) {
        return abstractC2373a2.b() != null ? abstractC2373a2.b().invoke(this, Float.valueOf(f11)).floatValue() : this.within.u1(abstractC2373a2, f11);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlin.AbstractC2444s1.a
    /* JADX INFO: renamed from: o */
    public u getParentLayoutDirection() {
        return this.within.getLayoutDirection();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlin.AbstractC2444s1.a
    /* JADX INFO: renamed from: s */
    public int getParentWidth() {
        return this.within.M0();
    }
}
