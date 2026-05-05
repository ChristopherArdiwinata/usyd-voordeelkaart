package n5;

import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.C3886n5;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3848i2;
import kotlin.Metadata;

/* JADX INFO: compiled from: IntrinsicsPolicy.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0015\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000e\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\f¢\u0006\u0004\b\u0011\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0012\u0010\u000fJ\u0015\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\f¢\u0006\u0004\b\u0013\u0010\u000fJ\u0015\u0010\u0014\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0014\u0010\u000fJ\u0015\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\f¢\u0006\u0004\b\u0015\u0010\u000fJ\u0015\u0010\u0016\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0016\u0010\u000fJ\u0015\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\f¢\u0006\u0004\b\u0017\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR+\u0010 \u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u00048B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u0013\u0010\u001d\u001a\u0004\b\u0018\u0010\u001e\"\u0004\b\u001f\u0010\u000b¨\u0006!"}, d2 = {"Ln5/a0;", "", "Ln5/j0;", "layoutNode", "Ll5/v0;", "policy", "<init>", "(Ln5/j0;Ll5/v0;)V", "measurePolicy", "Ll30/j0;", "k", "(Ll5/v0;)V", "", OTUXParamsKeys.OT_UX_HEIGHT, "g", "(I)I", OTUXParamsKeys.OT_UX_WIDTH, "f", "c", "b", "i", "h", "e", "d", "a", "Ln5/j0;", "getLayoutNode", "()Ln5/j0;", "<set-?>", "Lz3/i2;", "()Ll5/v0;", "j", "measurePolicyState", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final j0 layoutNode;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 measurePolicyState;

    public a0(j0 j0Var, InterfaceC2455v0 interfaceC2455v0) {
        this.layoutNode = j0Var;
        this.measurePolicyState = C3886n5.e(interfaceC2455v0, null, 2, null);
    }

    private final InterfaceC2455v0 a() {
        return (InterfaceC2455v0) this.measurePolicyState.getValue();
    }

    private final void j(InterfaceC2455v0 interfaceC2455v0) {
        this.measurePolicyState.setValue(interfaceC2455v0);
    }

    public final int b(int width) {
        return a().j(this.layoutNode.y0(), this.layoutNode.Q(), width);
    }

    public final int c(int height) {
        return a().d(this.layoutNode.y0(), this.layoutNode.Q(), height);
    }

    public final int d(int width) {
        return a().j(this.layoutNode.y0(), this.layoutNode.P(), width);
    }

    public final int e(int height) {
        return a().d(this.layoutNode.y0(), this.layoutNode.P(), height);
    }

    public final int f(int width) {
        return a().i(this.layoutNode.y0(), this.layoutNode.Q(), width);
    }

    public final int g(int height) {
        return a().a(this.layoutNode.y0(), this.layoutNode.Q(), height);
    }

    public final int h(int width) {
        return a().i(this.layoutNode.y0(), this.layoutNode.P(), width);
    }

    public final int i(int height) {
        return a().a(this.layoutNode.y0(), this.layoutNode.P(), height);
    }

    public final void k(InterfaceC2455v0 measurePolicy) {
        j(measurePolicy);
    }
}
