package kotlin;

import com.adyen.threeds2.R;
import kotlin.C3886n5;
import kotlin.InterfaceC3848i2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import l6.e;
import l6.u;
import t2.o4;
import t2.r4;

/* JADX INFO: renamed from: p3.x2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MutableWindowInsets.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\b\u0001\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000f\u0010\rR+\u0010\u0015\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u00018F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u000f\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0004¨\u0006\u0016"}, d2 = {"Lp3/x2;", "Lt2/o4;", "initialInsets", "<init>", "(Lt2/o4;)V", "Ll6/e;", "density", "Ll6/u;", "layoutDirection", "", "a", "(Ll6/e;Ll6/u;)I", "d", "(Ll6/e;)I", "c", "b", "<set-?>", "Lz3/i2;", "e", "()Lt2/o4;", "f", "insets", "material"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2786x2 implements o4 {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 insets;

    /* JADX WARN: Multi-variable type inference failed */
    public C2786x2() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Override // t2.o4
    public int a(e density, u layoutDirection) {
        return e().a(density, layoutDirection);
    }

    @Override // t2.o4
    public int b(e density) {
        return e().b(density);
    }

    @Override // t2.o4
    public int c(e density, u layoutDirection) {
        return e().c(density, layoutDirection);
    }

    @Override // t2.o4
    public int d(e density) {
        return e().d(density);
    }

    public final o4 e() {
        return (o4) this.insets.getValue();
    }

    public final void f(o4 o4Var) {
        this.insets.setValue(o4Var);
    }

    public C2786x2(o4 o4Var) {
        this.insets = C3886n5.e(o4Var, null, 2, null);
    }

    public /* synthetic */ C2786x2(o4 o4Var, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? r4.b(0, 0, 0, 0) : o4Var);
    }
}
