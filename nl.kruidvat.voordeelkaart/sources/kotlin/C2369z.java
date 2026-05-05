package kotlin;

import com.adyen.threeds2.R;
import h70.a;
import i70.g0;
import i70.p0;
import kotlin.Metadata;

/* JADX INFO: renamed from: j70.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AbstractSharedFlow.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\r\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Lj70/z;", "Li70/p0;", "", "Li70/g0;", "initialValue", "<init>", "(I)V", "delta", "", "a0", "(I)Z", "Z", "()Ljava/lang/Integer;", "value", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class C2369z extends g0<Integer> implements p0<Integer> {
    public C2369z(int i11) {
        super(1, Integer.MAX_VALUE, a.DROP_OLDEST);
        a(Integer.valueOf(i11));
    }

    @Override // i70.p0
    /* JADX INFO: renamed from: Z, reason: merged with bridge method [inline-methods] */
    public Integer getValue() {
        Integer numValueOf;
        synchronized (this) {
            numValueOf = Integer.valueOf(M().intValue());
        }
        return numValueOf;
    }

    public final boolean a0(int delta) {
        boolean zA;
        synchronized (this) {
            zA = a(Integer.valueOf(M().intValue() + delta));
        }
        return zA;
    }
}
