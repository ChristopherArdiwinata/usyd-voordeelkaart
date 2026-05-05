package kotlin;

import com.adyen.threeds2.R;
import kotlin.AbstractC2444s1;
import kotlin.Metadata;
import l6.u;
import m20.a;
import n5.q1;

/* JADX INFO: renamed from: l5.o1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Placeable.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u0014\u0010\r\u001a\u00020\n8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0011\u001a\u00020\u000e8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0015\u001a\u00020\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0019\u001a\u00020\u00168VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001b\u001a\u00020\u00168VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0018¨\u0006\u001c"}, d2 = {"Ll5/o1;", "Ll5/s1$a;", "Ln5/q1;", "owner", "<init>", "(Ln5/q1;)V", "b", "Ln5/q1;", "getOwner", "()Ln5/q1;", "", "s", "()I", "parentWidth", "Ll6/u;", "o", "()Ll6/u;", "parentLayoutDirection", "Ll5/a0;", a.f49006c, "()Ll5/a0;", "coordinates", "", "getDensity", "()F", "density", "N1", "fontScale", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class C2428o1 extends AbstractC2444s1.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final q1 owner;

    public C2428o1(q1 q1Var) {
        this.owner = q1Var;
    }

    @Override // kotlin.AbstractC2444s1.a
    public InterfaceC2371a0 D() {
        return this.owner.getRoot().y0();
    }

    @Override // kotlin.AbstractC2444s1.a, l6.m
    /* JADX INFO: renamed from: N1 */
    public float getFontScale() {
        return this.owner.getDensity().getFontScale();
    }

    @Override // kotlin.AbstractC2444s1.a, l6.e
    public float getDensity() {
        return this.owner.getDensity().getDensity();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlin.AbstractC2444s1.a
    /* JADX INFO: renamed from: o */
    public u getParentLayoutDirection() {
        return this.owner.getLayoutDirection();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlin.AbstractC2444s1.a
    /* JADX INFO: renamed from: s */
    public int getParentWidth() {
        return this.owner.getRoot().H0();
    }
}
