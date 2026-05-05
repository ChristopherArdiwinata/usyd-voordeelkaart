package kotlin;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: renamed from: z3.h4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Composer.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\b\u0011\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000e\u001a\u0004\b\b\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lz3/h4;", "", "Lz3/g4;", "wrapped", "", "afterGroupIndex", "<init>", "(Lz3/g4;I)V", "a", "Lz3/g4;", "b", "()Lz3/g4;", "setWrapped", "(Lz3/g4;)V", "I", "()I", "setAfterGroupIndex", "(I)V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public class C3843h4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private InterfaceC3836g4 wrapped;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private int afterGroupIndex;

    public C3843h4(InterfaceC3836g4 interfaceC3836g4, int i11) {
        this.wrapped = interfaceC3836g4;
        this.afterGroupIndex = i11;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getAfterGroupIndex() {
        return this.afterGroupIndex;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final InterfaceC3836g4 getWrapped() {
        return this.wrapped;
    }
}
