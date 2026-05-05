package kotlin;

import com.adyen.threeds2.R;
import kotlin.AbstractC2444s1;
import kotlin.Metadata;
import l6.u;

/* JADX INFO: renamed from: l5.g2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MeasureScope.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0013\b\u0002\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0003\u001a\u00020\u00028\u0014X\u0094\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u00048\u0014X\u0094\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\b\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016¨\u0006\u0019"}, d2 = {"Ll5/g2;", "Ll5/s1$a;", "", "parentWidth", "Ll6/u;", "parentLayoutDirection", "", "density", "fontScale", "<init>", "(ILl6/u;FF)V", "b", "I", "s", "()I", "c", "Ll6/u;", "o", "()Ll6/u;", "d", "F", "getDensity", "()F", "e", "N1", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class C2397g2 extends AbstractC2444s1.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final int parentWidth;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final u parentLayoutDirection;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final float density;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final float fontScale;

    public C2397g2(int i11, u uVar, float f11, float f12) {
        this.parentWidth = i11;
        this.parentLayoutDirection = uVar;
        this.density = f11;
        this.fontScale = f12;
    }

    @Override // kotlin.AbstractC2444s1.a, l6.m
    /* JADX INFO: renamed from: N1, reason: from getter */
    public float getFontScale() {
        return this.fontScale;
    }

    @Override // kotlin.AbstractC2444s1.a, l6.e
    public float getDensity() {
        return this.density;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlin.AbstractC2444s1.a
    /* JADX INFO: renamed from: o, reason: from getter */
    public u getParentLayoutDirection() {
        return this.parentLayoutDirection;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlin.AbstractC2444s1.a
    /* JADX INFO: renamed from: s, reason: from getter */
    public int getParentWidth() {
        return this.parentWidth;
    }
}
