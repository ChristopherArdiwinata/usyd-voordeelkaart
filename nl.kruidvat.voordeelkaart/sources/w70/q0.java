package w70;

import com.adyen.threeds2.R;
import java.util.Arrays;
import kotlin.Metadata;

/* JADX INFO: compiled from: InlineClassDescriptor.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0014\u001a\u00020\r8\u0016X\u0096D¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lw70/q0;", "Lw70/f2;", "", "name", "Lw70/l0;", "generatedSerializer", "<init>", "(Ljava/lang/String;Lw70/l0;)V", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "m", "Z", "h", "()Z", "isInline", "kotlinx-serialization-core"}, k = 1, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class q0 extends f2 {

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final boolean isInline;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(String name, l0<?> generatedSerializer) {
        super(name, generatedSerializer, 1);
        kotlin.jvm.internal.s.i(name, "name");
        kotlin.jvm.internal.s.i(generatedSerializer, "generatedSerializer");
        this.isInline = true;
    }

    @Override // w70.f2
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof q0)) {
            return false;
        }
        u70.f fVar = (u70.f) other;
        if (!kotlin.jvm.internal.s.e(getSerialName(), fVar.getSerialName())) {
            return false;
        }
        q0 q0Var = (q0) other;
        if (!q0Var.getIsInline() || !Arrays.equals(t(), q0Var.t()) || getElementsCount() != fVar.getElementsCount()) {
            return false;
        }
        int elementsCount = getElementsCount();
        for (int i11 = 0; i11 < elementsCount; i11++) {
            if (!kotlin.jvm.internal.s.e(g(i11).getSerialName(), fVar.g(i11).getSerialName()) || !kotlin.jvm.internal.s.e(g(i11).getKind(), fVar.g(i11).getKind())) {
                return false;
            }
        }
        return true;
    }

    @Override // w70.f2, u70.f
    /* JADX INFO: renamed from: h, reason: from getter */
    public boolean getIsInline() {
        return this.isInline;
    }

    @Override // w70.f2
    public int hashCode() {
        return super.hashCode() * 31;
    }
}
