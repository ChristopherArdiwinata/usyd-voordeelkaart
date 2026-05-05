package kotlin;

import com.adyen.threeds2.R;
import kotlin.C3886n5;
import kotlin.InterfaceC3848i2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import u4.e;
import u4.k;

/* JADX INFO: renamed from: h2.q1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SharedTransitionStateMachine.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0001\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR+\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u00028F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR+\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00048F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u0010\u0010\r\"\u0004\b\u0011\u0010\u000fR+\u0010\u0006\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00048F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\f\u0010\u000b\u001a\u0004\b\u0012\u0010\r\"\u0004\b\u0013\u0010\u000fR+\u0010\u0015\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00048F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0012\u0010\u000b\u001a\u0004\b\n\u0010\r\"\u0004\b\u0014\u0010\u000f¨\u0006\u0016"}, d2 = {"Lh2/q1;", "", "Lu4/k;", "size", "Lu4/e;", "initialMfrOffset", "targetStructuralOffset", "<init>", "(JJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "<set-?>", "a", "Lz3/i2;", "c", "()J", "g", "(J)V", "b", "f", "d", "h", "e", "currentMfrOffset", "animation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2237q1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 size;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 initialMfrOffset;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 targetStructuralOffset;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 currentMfrOffset;

    public /* synthetic */ C2237q1(long j11, long j12, long j13, DefaultConstructorMarker defaultConstructorMarker) {
        this(j11, j12, j13);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long a() {
        return ((e) this.currentMfrOffset.getValue()).getPackedValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long b() {
        return ((e) this.initialMfrOffset.getValue()).getPackedValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long c() {
        return ((k) this.size.getValue()).getPackedValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long d() {
        return ((e) this.targetStructuralOffset.getValue()).getPackedValue();
    }

    public final void e(long j11) {
        this.currentMfrOffset.setValue(e.d(j11));
    }

    public final void f(long j11) {
        this.initialMfrOffset.setValue(e.d(j11));
    }

    public final void g(long j11) {
        this.size.setValue(k.c(j11));
    }

    public final void h(long j11) {
        this.targetStructuralOffset.setValue(e.d(j11));
    }

    private C2237q1(long j11, long j12, long j13) {
        this.size = C3886n5.e(k.c(j11), null, 2, null);
        this.initialMfrOffset = C3886n5.e(e.d(j12), null, 2, null);
        this.targetStructuralOffset = C3886n5.e(e.d(j13), null, 2, null);
        this.currentMfrOffset = C3886n5.e(e.d(j12), null, 2, null);
    }
}
