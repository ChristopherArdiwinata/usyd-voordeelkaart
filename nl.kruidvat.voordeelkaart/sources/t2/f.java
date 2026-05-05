package t2;

import androidx.core.view.WindowInsetsCompat;
import com.adyen.threeds2.R;
import kotlin.C3886n5;
import kotlin.InterfaceC3848i2;
import kotlin.Metadata;

/* JADX INFO: compiled from: WindowInsets.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0010\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0010\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\u000fJ\u001f\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0096\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001f\u0010 R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0011\u0010!\u001a\u0004\b\"\u0010\u001eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010#R0\u0010,\u001a\u00020$2\u000b\u0010&\u001a\u00070$¢\u0006\u0002\b%8@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b\u000e\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R+\u0010-\u001a\u00020\u001a2\u0006\u0010&\u001a\u00020\u001a8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b(\u0010'\u001a\u0004\b-\u0010.\"\u0004\b/\u00100¨\u00061"}, d2 = {"Lt2/f;", "Lt2/o4;", "", "type", "", "name", "<init>", "(ILjava/lang/String;)V", "Ll6/e;", "density", "Ll6/u;", "layoutDirection", "a", "(Ll6/e;Ll6/u;)I", "d", "(Ll6/e;)I", "c", "b", "Landroidx/core/view/WindowInsetsCompat;", "windowInsetsCompat", "typeMask", "Ll30/j0;", "h", "(Landroidx/core/view/WindowInsetsCompat;I)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "()Ljava/lang/String;", "I", "getType$foundation_layout", "Ljava/lang/String;", "Le7/d;", "Lkotlin/jvm/internal/EnhancedNullability;", "<set-?>", "Lz3/i2;", "e", "()Le7/d;", "f", "(Le7/d;)V", "insets", "isVisible", "()Z", "g", "(Z)V", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class f implements o4 {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final int type;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final String name;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 insets = C3886n5.e(e7.d.f25005e, null, 2, null);

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 isVisible = C3886n5.e(Boolean.TRUE, null, 2, null);

    public f(int i11, String str) {
        this.type = i11;
        this.name = str;
    }

    @Override // t2.o4
    public int a(l6.e density, l6.u layoutDirection) {
        return e().f25006a;
    }

    @Override // t2.o4
    public int b(l6.e density) {
        return e().f25009d;
    }

    @Override // t2.o4
    public int c(l6.e density, l6.u layoutDirection) {
        return e().f25008c;
    }

    @Override // t2.o4
    public int d(l6.e density) {
        return e().f25007b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final e7.d e() {
        return (e7.d) this.insets.getValue();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof f) && this.type == ((f) other).type;
    }

    public final void f(e7.d dVar) {
        this.insets.setValue(dVar);
    }

    public final void g(boolean z11) {
        this.isVisible.setValue(Boolean.valueOf(z11));
    }

    public final void h(WindowInsetsCompat windowInsetsCompat, int typeMask) {
        if (typeMask == 0 || (typeMask & this.type) != 0) {
            f(windowInsetsCompat.f(this.type));
            g(windowInsetsCompat.q(this.type));
        }
    }

    /* JADX INFO: renamed from: hashCode, reason: from getter */
    public int getType() {
        return this.type;
    }

    public String toString() {
        return this.name + '(' + e().f25006a + ", " + e().f25007b + ", " + e().f25008c + ", " + e().f25009d + ')';
    }
}
