package kotlin;

import com.adyen.threeds2.R;
import kotlin.C3835g3;
import kotlin.C3886n5;
import kotlin.C3962y4;
import kotlin.InterfaceC3827f2;
import kotlin.InterfaceC3841h2;
import kotlin.InterfaceC3848i2;
import kotlin.Metadata;

/* JADX INFO: renamed from: l5.u2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: WindowInsetsRulers.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R+\u0010\n\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00068V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR+\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00068V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\u000e\u0010\t\u001a\u0004\b\u000f\u0010\u000b\"\u0004\b\u0010\u0010\rR+\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u00128V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R+\u0010!\u001a\u00020\u001a2\u0006\u0010\u0007\u001a\u00020\u001a8V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R+\u0010%\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u00128V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\"\u0010\u0014\u001a\u0004\b#\u0010\u0016\"\u0004\b$\u0010\u0018R\u001a\u0010*\u001a\u00020&8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b\u0013\u0010)R\u001a\u0010+\u001a\u00020&8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010(\u001a\u0004\b\"\u0010)R\"\u0010/\u001a\u00020,8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010-\u001a\u0004\b\b\u0010\u001e\"\u0004\b.\u0010 R\"\u00101\u001a\u00020,8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010-\u001a\u0004\b\u000e\u0010\u001e\"\u0004\b0\u0010 R\"\u00103\u001a\u00020,8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010-\u001a\u0004\b\u001b\u0010\u001e\"\u0004\b2\u0010 R\"\u00105\u001a\u00020,8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010-\u001a\u0004\b'\u0010\u001e\"\u0004\b4\u0010 ¨\u00066"}, d2 = {"Ll5/u2;", "", "", "name", "<init>", "(Ljava/lang/String;)V", "", "<set-?>", "a", "Lz3/i2;", "isVisible", "()Z", "p", "(Z)V", "b", "g", "i", "isAnimating", "", "c", "Lz3/f2;", "getFraction", "()F", "l", "(F)V", "fraction", "", "d", "Lz3/h2;", "getDurationMillis", "()J", "k", "(J)V", "durationMillis", "e", "getAlpha", "h", "alpha", "Ll5/u1;", "f", "Ll5/u1;", "()Ll5/u1;", "source", "target", "Ll5/m2;", "J", "j", "current", "m", "maximum", "n", "sourceValueInsets", "o", "targetValueInsets", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2453u2 {

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC2452u1 source;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC2452u1 target;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 isVisible = C3886n5.e(Boolean.TRUE, null, 2, null);

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 isAnimating = C3886n5.e(Boolean.FALSE, null, 2, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3827f2 fraction = C3835g3.a(0.0f);

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3841h2 durationMillis = C3962y4.a(0);

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3827f2 alpha = C3835g3.a(1.0f);

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private long current = C2425n2.a();

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private long maximum = C2425n2.a();

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private long sourceValueInsets = C2425n2.a();

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private long targetValueInsets = C2425n2.a();

    public C2453u2(String str) {
        this.source = C2459w1.a(str + " source");
        this.target = C2459w1.a(str + " target");
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final long getCurrent() {
        return this.current;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getMaximum() {
        return this.maximum;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public InterfaceC2452u1 getSource() {
        return this.source;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final long getSourceValueInsets() {
        return this.sourceValueInsets;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public InterfaceC2452u1 getTarget() {
        return this.target;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final long getTargetValueInsets() {
        return this.targetValueInsets;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean g() {
        return ((Boolean) this.isAnimating.getValue()).booleanValue();
    }

    public void h(float f11) {
        this.alpha.J(f11);
    }

    public void i(boolean z11) {
        this.isAnimating.setValue(Boolean.valueOf(z11));
    }

    public final void j(long j11) {
        this.current = j11;
    }

    public void k(long j11) {
        this.durationMillis.Y(j11);
    }

    public void l(float f11) {
        this.fraction.J(f11);
    }

    public final void m(long j11) {
        this.maximum = j11;
    }

    public final void n(long j11) {
        this.sourceValueInsets = j11;
    }

    public final void o(long j11) {
        this.targetValueInsets = j11;
    }

    public void p(boolean z11) {
        this.isVisible.setValue(Boolean.valueOf(z11));
    }
}
