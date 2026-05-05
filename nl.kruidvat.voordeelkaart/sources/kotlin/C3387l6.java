package kotlin;

import com.adyen.threeds2.R;
import kotlin.C2207g1;
import kotlin.C3804c0;
import kotlin.C3837g5;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import v4.r1;
import y3.u;

/* JADX INFO: renamed from: v3.l6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: RadioButton.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ5\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ%\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\u000b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0017\u001a\u0004\b\u001a\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u001c\u0010\u0019R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0017\u001a\u0004\b\u001e\u0010\u0019¨\u0006\u001f"}, d2 = {"Lv3/l6;", "", "Lv4/r1;", "selectedColor", "unselectedColor", "disabledSelectedColor", "disabledUnselectedColor", "<init>", "(JJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "a", "(JJJJ)Lv3/l6;", "", "enabled", "selected", "Lz3/t5;", "b", "(ZZLz3/q;I)Lz3/t5;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "J", "getSelectedColor-0d7_KjU", "()J", "getUnselectedColor-0d7_KjU", "c", "getDisabledSelectedColor-0d7_KjU", "d", "getDisabledUnselectedColor-0d7_KjU", "material3"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3387l6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final long selectedColor;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final long unselectedColor;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final long disabledSelectedColor;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final long disabledUnselectedColor;

    public /* synthetic */ C3387l6(long j11, long j12, long j13, long j14, DefaultConstructorMarker defaultConstructorMarker) {
        this(j11, j12, j13, j14);
    }

    public final C3387l6 a(long selectedColor, long unselectedColor, long disabledSelectedColor, long disabledUnselectedColor) {
        return new C3387l6(selectedColor != 16 ? selectedColor : this.selectedColor, unselectedColor != 16 ? unselectedColor : this.unselectedColor, disabledSelectedColor != 16 ? disabledSelectedColor : this.disabledSelectedColor, disabledUnselectedColor != 16 ? disabledUnselectedColor : this.disabledUnselectedColor, null);
    }

    public final InterfaceC3928t5<r1> b(boolean z11, boolean z12, InterfaceC3901q interfaceC3901q, int i11) {
        InterfaceC3928t5<r1> interfaceC3928t5P;
        if (C3804c0.m()) {
            C3804c0.q(-1840145292, i11, -1, "androidx.compose.material3.RadioButtonColors.radioColor (RadioButton.kt:223)");
        }
        long j11 = (z11 && z12) ? this.selectedColor : (!z11 || z12) ? (z11 || !z12) ? this.disabledUnselectedColor : this.disabledSelectedColor : this.unselectedColor;
        if (z11) {
            interfaceC3901q.Y(1194696477);
            interfaceC3928t5P = C2207g1.a(j11, C3296f5.b(u.DefaultEffects, interfaceC3901q, 6), null, null, interfaceC3901q, 0, 12);
            interfaceC3901q.R();
        } else {
            interfaceC3901q.Y(1194874138);
            interfaceC3928t5P = C3837g5.p(r1.j(j11), interfaceC3901q, 0);
            interfaceC3901q.R();
        }
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return interfaceC3928t5P;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || !(other instanceof C3387l6)) {
            return false;
        }
        C3387l6 c3387l6 = (C3387l6) other;
        return r1.p(this.selectedColor, c3387l6.selectedColor) && r1.p(this.unselectedColor, c3387l6.unselectedColor) && r1.p(this.disabledSelectedColor, c3387l6.disabledSelectedColor) && r1.p(this.disabledUnselectedColor, c3387l6.disabledUnselectedColor);
    }

    public int hashCode() {
        return (((((r1.v(this.selectedColor) * 31) + r1.v(this.unselectedColor)) * 31) + r1.v(this.disabledSelectedColor)) * 31) + r1.v(this.disabledUnselectedColor);
    }

    private C3387l6(long j11, long j12, long j13, long j14) {
        this.selectedColor = j11;
        this.unselectedColor = j12;
        this.disabledSelectedColor = j13;
        this.disabledUnselectedColor = j14;
    }
}
