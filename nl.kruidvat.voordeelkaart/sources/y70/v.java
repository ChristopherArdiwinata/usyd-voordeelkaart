package y70;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: JsonElementMarker.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R$\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\b8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0019"}, d2 = {"Ly70/v;", "", "Lu70/f;", "descriptor", "<init>", "(Lu70/f;)V", "", "index", "", "e", "(Lu70/f;I)Z", "Ll30/j0;", "c", "(I)V", "d", "()I", "Lw70/d0;", "a", "Lw70/d0;", "origin", "value", "b", "Z", "()Z", "isUnmarkedNull", "kotlinx-serialization-json"}, k = 1, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final w70.d0 origin;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private boolean isUnmarkedNull;

    /* JADX INFO: compiled from: JsonElementMarker.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class a extends kotlin.jvm.internal.p implements z30.p<u70.f, Integer, Boolean> {
        a(Object obj) {
            super(2, obj, v.class, "readIfAbsent", "readIfAbsent(Lkotlinx/serialization/descriptors/SerialDescriptor;I)Z", 0);
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ Boolean invoke(u70.f fVar, Integer num) {
            return m(fVar, num.intValue());
        }

        public final Boolean m(u70.f p02, int i11) {
            kotlin.jvm.internal.s.i(p02, "p0");
            return Boolean.valueOf(((v) this.receiver).e(p02, i11));
        }
    }

    public v(u70.f descriptor) {
        kotlin.jvm.internal.s.i(descriptor, "descriptor");
        this.origin = new w70.d0(descriptor, new a(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean e(u70.f descriptor, int index) {
        boolean z11 = !descriptor.j(index) && descriptor.g(index).b();
        this.isUnmarkedNull = z11;
        return z11;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getIsUnmarkedNull() {
        return this.isUnmarkedNull;
    }

    public final void c(int index) {
        this.origin.a(index);
    }

    public final int d() {
        return this.origin.d();
    }
}
