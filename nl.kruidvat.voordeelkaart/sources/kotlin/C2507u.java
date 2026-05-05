package kotlin;

import androidx.constraintlayout.core.parser.b;
import androidx.constraintlayout.core.parser.d;
import com.adyen.threeds2.R;
import kotlin.InterfaceC2506t;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import l6.i;

/* JADX INFO: renamed from: o6.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ConstraintLayout.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u001d\b\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nB\u0011\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\u000bB\u0011\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0000¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\b\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0016\u001a\u00020\u00108\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0018\u001a\u00020\u00108\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0012\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0019"}, d2 = {"Lo6/u;", "Lo6/t$a;", "Lo6/t$c;", "", "Lo6/t;", "Ll6/i;", "value", "", "valueSymbol", "<init>", "(Ll6/i;Ljava/lang/String;)V", "(Ljava/lang/String;)V", "(FLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/constraintlayout/core/parser/b;", "a", "()Landroidx/constraintlayout/core/parser/b;", "Lo6/v;", "b", "Lo6/v;", "c", "getMin$constraintlayout_compose_release", "()Lo6/v;", "min", "d", "max", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2507u implements InterfaceC2506t.a, InterfaceC2506t.c, InterfaceC2506t {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final C2508v valueSymbol;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final C2508v min;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final C2508v max;

    public /* synthetic */ C2507u(float f11, DefaultConstructorMarker defaultConstructorMarker) {
        this(f11);
    }

    public final b a() {
        if (this.min.b() && this.max.b()) {
            return this.valueSymbol.a();
        }
        d dVar = new d(new char[0]);
        if (!this.min.b()) {
            dVar.O("min", this.min.a());
        }
        if (!this.max.b()) {
            dVar.O("max", this.max.a());
        }
        dVar.O("value", this.valueSymbol.a());
        return dVar;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final C2508v getMax() {
        return this.max;
    }

    private C2507u(i iVar, String str) {
        this.valueSymbol = new C2508v(iVar, str, "base", null);
        this.min = new C2508v(null, null, "min", null);
        this.max = new C2508v(null, null, "max", null);
    }

    private C2507u(float f11) {
        this(i.d(f11), (String) null);
    }

    public C2507u(String str) {
        this((i) null, str);
    }
}
