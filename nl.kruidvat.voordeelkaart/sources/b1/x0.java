package b1;

import com.adyen.threeds2.R;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: SessionConfig.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B1\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0002¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0010\u001a\u00020\u000b8\u0016X\u0096D¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lb1/x0;", "Lb1/m1;", "", "Lb1/a2;", "useCases", "Lb1/b2;", "viewPort", "Lb1/j;", "effects", "<init>", "(Ljava/util/List;Lb1/b2;Ljava/util/List;)V", "", "j", "Z", "m", "()Z", "isLegacy", "camera-core_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class x0 extends m1 {

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final boolean isLegacy;

    public /* synthetic */ x0(List list, b2 b2Var, List list2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i11 & 2) != 0 ? null : b2Var, (i11 & 4) != 0 ? kotlin.collections.u.n() : list2);
    }

    @Override // b1.m1
    /* JADX INFO: renamed from: m, reason: from getter */
    public boolean getIsLegacy() {
        return this.isLegacy;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(List<? extends a2> useCases, b2 b2Var, List<? extends j> effects) {
        super(useCases, b2Var, effects, null, null, null, 56, null);
        kotlin.jvm.internal.s.i(useCases, "useCases");
        kotlin.jvm.internal.s.i(effects, "effects");
        this.isLegacy = true;
    }
}
